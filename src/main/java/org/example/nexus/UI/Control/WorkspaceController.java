package control;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import nexus.model.ActionResult;
import nexus.model.ErrorCode;
import nexus.model.Session;
import nexus.model.Workspace;

public class WorkspaceController {

    public interface WorkspaceHandler {
        ActionResult<Workspace> createWorkspace(Long ownerId, String name, String description);
        List<Workspace> listWorkspacesForUser(Long userId);
    }

    private final AuthController authController;
    private final WorkspaceHandler workspaceHandler;
    private final AtomicReference<Long> activeWorkspaceId = new AtomicReference<>();

    public WorkspaceController(AuthController authController, WorkspaceHandler workspaceHandler) {
        this.authController = Objects.requireNonNull(authController, "authController cannot be null");
        this.workspaceHandler = workspaceHandler;
    }

    public ActionResult<Workspace> createWorkspace(String name, String description) {
        Session session = authController.getCurrentSession();
        if (session == null) {
            return ActionResult.fail(ErrorCode.UNAUTHENTICATED, "Please log in first.");
        }
        if (name == null || name.trim().length() < 2) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Workspace name must be at least 2 characters.");
        }
        if (workspaceHandler == null) {
            return ActionResult.fail(ErrorCode.HANDLER_UNAVAILABLE, "WorkspaceHandler is not configured.");
        }

        ActionResult<Workspace> result = workspaceHandler.createWorkspace(
                session.userId(),
                name.trim(),
                description == null || description.trim().isEmpty() ? null : description.trim()
        );
        if (result.success() && result.data() != null) {
            activeWorkspaceId.set(result.data().id());
        }
        return result;
    }

    public ActionResult<Long> selectWorkspace(Long workspaceId) {
        if (!authController.isAuthenticated()) {
            return ActionResult.fail(ErrorCode.UNAUTHENTICATED, "Please log in first.");
        }
        if (workspaceId == null) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Workspace ID is required.");
        }
        activeWorkspaceId.set(workspaceId);
        return ActionResult.ok("Workspace selected.", workspaceId);
    }

    public ActionResult<List<Workspace>> loadMyWorkspaces() {
        Session session = authController.getCurrentSession();
        if (session == null) {
            return ActionResult.fail(ErrorCode.UNAUTHENTICATED, "Please log in first.");
        }
        if (workspaceHandler == null) {
            return ActionResult.ok("WorkspaceHandler not attached yet.", List.of());
        }
        List<Workspace> workspaces = workspaceHandler.listWorkspacesForUser(session.userId());
        return ActionResult.ok("Workspaces loaded.", workspaces == null ? List.of() : workspaces);
    }

    public Long getActiveWorkspaceId() {
        return activeWorkspaceId.get();
    }
}