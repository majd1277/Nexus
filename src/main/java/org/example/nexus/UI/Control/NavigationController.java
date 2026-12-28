package control;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import nexus.model.ActionResult;
import nexus.model.AppTab;
import nexus.model.ErrorCode;

public class NavigationController {

    private final AuthController authController;
    private final AtomicReference<AppTab> activeTab = new AtomicReference<>(AppTab.DASHBOARD);

    public NavigationController(AuthController authController) {
        this.authController = Objects.requireNonNull(authController, "authController cannot be null");
    }

    public AppTab getActiveTab() {
        return activeTab.get();
    }

    public ActionResult<AppTab> goToTab(AppTab tab) {
        if (!authController.isAuthenticated()) {
            return ActionResult.fail(ErrorCode.UNAUTHENTICATED, "Please log in to switch tabs.");
        }
        AppTab target = tab != null ? tab : AppTab.DASHBOARD;
        activeTab.set(target);
        return ActionResult.ok("Switched to " + target.name(), target);
    }

    public ActionResult<AppTab> openDashboard() {
        return goToTab(AppTab.DASHBOARD);
    }

    public ActionResult<AppTab> openWorkspaces() {
        return goToTab(AppTab.WORKSPACES);
    }

    public ActionResult<AppTab> openTasks() {
        return goToTab(AppTab.TASKS);
    }

    public ActionResult<AppTab> openAccount() {
        return goToTab(AppTab.ACCOUNT);
    }
}