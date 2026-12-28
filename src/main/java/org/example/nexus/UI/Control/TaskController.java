package control;

import java.time.LocalDate;
import java.util.Objects;
import nexus.model.ActionResult;
import nexus.model.ErrorCode;
import nexus.model.Session;
import nexus.model.Task;
import nexus.model.TaskStatus;
import nexus.model.UserRole;

public class TaskController {

    public interface TaskHandler {
        ActionResult<Task> addTask(Task task);
        ActionResult<Task> editTask(Task task, TaskStatus previousStatus);
        ActionResult<Void> removeTask(Long taskId);
    }

    private final AuthController authController;
    private final TaskHandler taskHandler;

    public TaskController(AuthController authController, TaskHandler taskHandler) {
        this.authController = Objects.requireNonNull(authController, "authController cannot be null");
        this.taskHandler = taskHandler;
    }

    public ActionResult<Task> addTask(Long workspaceId, Long assignedToUserId, String title, LocalDate dueDate) {
        Session session = authController.getCurrentSession();
        if (session == null) {
            return ActionResult.fail(ErrorCode.UNAUTHENTICATED, "Please log in first.");
        }
        if (workspaceId == null || title == null || title.trim().isEmpty()) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Workspace and task title are required.");
        }
        if (dueDate != null && dueDate.isBefore(LocalDate.now())) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Due date cannot be in the past.");
        }
        if (taskHandler == null) {
            return ActionResult.fail(ErrorCode.HANDLER_UNAVAILABLE, "TaskHandler is not configured.");
        }

        Task task = new Task(
                null,
                workspaceId,
                assignedToUserId != null ? assignedToUserId : session.userId(),
                title.trim(),
                TaskStatus.PENDING,
                dueDate
        );
        return taskHandler.addTask(task);
    }

    public ActionResult<Task> editTask(Task existing, String title, TaskStatus nextStatus, LocalDate dueDate) {
        Session session = authController.getCurrentSession();
        if (session == null) {
            return ActionResult.fail(ErrorCode.UNAUTHENTICATED, "Please log in first.");
        }
        if (existing == null || existing.id() == null || title == null || title.trim().isEmpty()) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Task ID and title are required.");
        }

        TaskStatus targetStatus = nextStatus != null ? nextStatus : existing.status();
        if (!existing.status().canTransitionTo(targetStatus)) {
            return ActionResult.fail(ErrorCode.INVALID_TRANSITION, "Invalid task status transition.");
        }
        if (taskHandler == null) {
            return ActionResult.fail(ErrorCode.HANDLER_UNAVAILABLE, "TaskHandler is not configured.");
        }

        Task updated = new Task(
                existing.id(),
                existing.workspaceId(),
                existing.assignedToUserId(),
                title.trim(),
                targetStatus,
                dueDate != null ? dueDate : existing.dueDate()
        );
        return taskHandler.editTask(updated, existing.status());
    }

    public ActionResult<Void> removeTask(Long taskId) {
        Session session = authController.getCurrentSession();
        if (session == null) {
            return ActionResult.fail(ErrorCode.UNAUTHENTICATED, "Please log in first.");
        }
        if (taskId == null) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Task ID is required.");
        }
        if (session.role() != UserRole.TEACHER) {
            return ActionResult.fail(ErrorCode.FORBIDDEN, "Only teachers can remove tasks.");
        }
        if (taskHandler == null) {
            return ActionResult.fail(ErrorCode.HANDLER_UNAVAILABLE, "TaskHandler is not configured.");
        }
        return taskHandler.removeTask(taskId);
    }
}