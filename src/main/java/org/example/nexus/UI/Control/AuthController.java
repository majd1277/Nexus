package control;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import nexus.model.ActionResult;
import nexus.model.ErrorCode;
import nexus.model.Session;
import nexus.model.User;
import nexus.model.UserRole;

public class AuthController {

    private static final Pattern EMAIL =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern USERNAME =
            Pattern.compile("^[A-Za-z0-9_.-]{3,24}$");
    private static final Pattern PHONE =
            Pattern.compile("^\\+?[0-9\\-\\s]{7,15}$");

    public record RegisterCommand(
            String fullName,
            String username,
            String email,
            String phoneNumber,
            UserRole role,
            String password,
            String confirmPassword,
            String profilePicPath
    ) {}

    public interface AuthHandler {
        ActionResult<User> register(RegisterCommand command);
        ActionResult<User> login(String identifier, String password);
    }

    public interface ProfileHandler {
        ActionResult<User> updateProfile(User updatedUser);
    }

    private final AtomicReference<Session> sessionRef = new AtomicReference<>();
    private final AtomicReference<User> currentUserRef = new AtomicReference<>();
    private final AuthHandler authHandler;
    private final ProfileHandler profileHandler;

    public AuthController(AuthHandler authHandler, ProfileHandler profileHandler) {
        this.authHandler = authHandler;
        this.profileHandler = profileHandler;
    }

    public ActionResult<User> login(String identifier, String password) {
        if (isBlank(identifier) || isBlank(password)) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Identifier and password are required.");
        }
        if (authHandler == null) {
            return ActionResult.fail(ErrorCode.HANDLER_UNAVAILABLE, "AuthHandler is not configured.");
        }
        ActionResult<User> result = authHandler.login(identifier.trim(), password);
        if (result.success() && result.data() != null) {
            User user = result.data();
            currentUserRef.set(user);
            sessionRef.set(new Session(user.id(), user.role()));
        }
        return result;
    }

    public ActionResult<User> register(RegisterCommand cmd) {
        if (cmd == null) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Registration data is missing.");
        }
        if (isBlank(cmd.fullName()) || isBlank(cmd.password()) || cmd.role() == null) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Full name, role, and password are required.");
        }
        if (cmd.password().length() < 8 || !cmd.password().equals(cmd.confirmPassword())) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Password must be 8+ chars and match.");
        }
        ActionResult<String> contactErr = validateContact(cmd.username(), cmd.email(), cmd.phoneNumber());
        if (contactErr != null) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, contactErr.message());
        }
        if (authHandler == null) {
            return ActionResult.fail(ErrorCode.HANDLER_UNAVAILABLE, "AuthHandler is not configured.");
        }

        RegisterCommand clean = new RegisterCommand(
                cmd.fullName().trim(),
                cmd.username().trim(),
                cmd.email().trim().toLowerCase(),
                normalizeNullable(cmd.phoneNumber()),
                cmd.role(),
                cmd.password(),
                cmd.confirmPassword(),
                normalizePath(cmd.profilePicPath())
        );

        ActionResult<User> result = authHandler.register(clean);
        if (result.success() && result.data() != null) {
            User user = result.data();
            currentUserRef.set(user);
            sessionRef.set(new Session(user.id(), user.role()));
        }
        return result;
    }

    public ActionResult<User> updateProfile(String username, String email, String phoneNumber, String profilePicPath) {
        Session session = sessionRef.get();
        User current = currentUserRef.get();
        if (session == null || current == null) {
            return ActionResult.fail(ErrorCode.UNAUTHENTICATED, "Please log in first.");
        }
        ActionResult<String> contactErr = validateContact(username, email, phoneNumber);
        if (contactErr != null) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, contactErr.message());
        }
        String cleanPath = normalizePath(profilePicPath);
        if (hasPathTraversal(cleanPath)) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Invalid profile picture path.");
        }
        if (profileHandler == null) {
            return ActionResult.fail(ErrorCode.HANDLER_UNAVAILABLE, "ProfileHandler is not configured.");
        }

        User candidate = current.withProfile(
                username.trim(),
                email.trim().toLowerCase(),
                normalizeNullable(phoneNumber),
                cleanPath
        );
        ActionResult<User> result = profileHandler.updateProfile(candidate);
        if (result.success() && result.data() != null) {
            currentUserRef.set(result.data());
        }
        return result;
    }

    public void startSession(User user) {
        Objects.requireNonNull(user, "user cannot be null");
        currentUserRef.set(user);
        sessionRef.set(new Session(user.id(), user.role()));
    }

    public void logout() {
        sessionRef.set(null);
        currentUserRef.set(null);
    }

    public Session getCurrentSession() {
        return sessionRef.get();
    }

    public User getCurrentUser() {
        return currentUserRef.get();
    }

    public boolean isAuthenticated() {
        return sessionRef.get() != null;
    }

    private ActionResult<String> validateContact(String username, String email, String phone) {
        if (isBlank(username) || !USERNAME.matcher(username.trim()).matches()) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Invalid username.");
        }
        if (isBlank(email) || !EMAIL.matcher(email.trim()).matches()) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Invalid email.");
        }
        if (!isBlank(phone) && !PHONE.matcher(phone.trim()).matches()) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Invalid phone number.");
        }
        return null;
    }

    private static boolean hasPathTraversal(String path) {
        return path != null && (path.contains("..") || path.indexOf('\0') >= 0);
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private static String normalizeNullable(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private static String normalizePath(String value) {
        String norm = normalizeNullable(value);
        return norm == null ? null : norm.replace('\\', '/');
    }
}