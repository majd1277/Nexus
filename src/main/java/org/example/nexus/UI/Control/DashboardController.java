package control;

import java.util.Objects;
import nexus.model.ActionResult;
import nexus.model.AppTab;
import nexus.model.DashboardSummary;
import nexus.model.ErrorCode;
import nexus.model.Session;
import nexus.model.UserRole;

public class DashboardController {

    public interface SummaryProvider {
        DashboardSummary loadSummary(Long userId, UserRole role);
    }

    private final AuthController authController;
    private final NavigationController navigationController;
    private final SummaryProvider summaryProvider;

    public DashboardController(
            AuthController authController,
            NavigationController navigationController,
            SummaryProvider summaryProvider
    ) {
        this.authController = Objects.requireNonNull(authController, "authController cannot be null");
        this.navigationController = Objects.requireNonNull(navigationController, "navigationController cannot be null");
        this.summaryProvider = summaryProvider;
    }

    public ActionResult<AppTab> openDashboard() {
        return navigationController.openDashboard();
    }

    public ActionResult<AppTab> openWorkspaces() {
        return navigationController.openWorkspaces();
    }

    public ActionResult<AppTab> openTasks() {
        return navigationController.openTasks();
    }

    public ActionResult<AppTab> openAccount() {
        return navigationController.openAccount();
    }

    public ActionResult<DashboardSummary> loadSummary() {
        Session session = authController.getCurrentSession();
        if (session == null) {
            return ActionResult.fail(ErrorCode.UNAUTHENTICATED, "Please log in first.");
        }
        if (summaryProvider == null) {
            return ActionResult.ok("Summary provider not attached yet.", new DashboardSummary(0, 0, 0, 0));
        }
        DashboardSummary summary = summaryProvider.loadSummary(session.userId(), session.role());
        if (summary == null) {
            return ActionResult.fail(ErrorCode.VALIDATION_ERROR, "Summary data is unavailable.");
        }
        return ActionResult.ok("Dashboard summary loaded.", summary);
    }

    public ActionResult<Void> logout() {
        authController.logout();
        return ActionResult.ok("Logged out successfully.");
    }
}