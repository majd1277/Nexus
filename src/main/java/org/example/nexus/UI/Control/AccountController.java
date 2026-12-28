package Control;

import java.util.Objects;
import nexus.model.ActionResult;
import nexus.model.ErrorCode;
import nexus.model.User;
import nexus.model.UserRole;

public class ْAccountController {

    public record CreateAccountInput(
            String fullName,
            String username,
            String email,
            String phoneNumber,
            UserRole role,
            String password,
            String confirmPassword,
            String profilePicPath
    ) {}

    public record EditAccountInput(
            String username,
            String email,
            String phoneNumber,
            String profilePicPath
    ) {}

    private final AuthController authController;

    public AccountController(AuthController authController) {
        this.authController = Objects.requireNonNull(authController, "authController cannot be null");
    }

    public ActionResult<User> createAccount(CreateAccountInput input) {
        if (input == null) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Account data is required.");
        }
        AuthController.RegisterCommand command = new AuthController.RegisterCommand(
                input.fullName(),
                input.username(),
                input.email(),
                input.phoneNumber(),
                input.role(),
                input.password(),
                input.confirmPassword(),
                input.profilePicPath()
        );
        return authController.register(command);
    }

    public ActionResult<User> editAccount(EditAccountInput input) {
        if (input == null) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Profile update data is required.");
        }
        return authController.updateProfile(
                input.username(),
                input.email(),
                input.phoneNumber(),
                input.profilePicPath()
        );
    }

    public ActionResult<User> currentAccount() {
        User current = authController.getCurrentUser();
        if (current == null) {
            return ActionResult.fail(ErrorCode.UNAUTHENTICATED, "Please log in first.");
        }
        return ActionResult.ok("Current user loaded.", current);
    }
}