package org.example.nexus.UI.View;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;
import javafx.scene.shape.SVGPath;
import javafx.stage.Stage;

/** تصميم فقط - لا يوجد أي أحداث أو وظائف. */
public class NexusApp extends Application {

    // غيّر هاي القيمة لتشوف كل شاشة:
    // "tasks" أو "calendar" أو "workspaces" أو "files" أو "account"
    private static final String SCREEN = "tasks";

    // ===== الأيقونات =====
    private static final String I_FOLDER = "M3 6h6l2 2h10v11H3z";
    private static final String I_TASKS = "M3 6l2 2 3-4 M11 6h10 M3 12h5 M11 12h10 M3 18h5 M11 18h10";
    private static final String I_FILE = "M6 3h9l4 4v14H6z M9 11h7 M9 15h7";
    private static final String I_CAL = "M4 5h16v16H4z M4 10h16 M8 3v4 M16 3v4 M8 14h2 M14 14h2 M8 17h2 M14 17h2";
    private static final String I_USER = "M12 3a4.5 4.5 0 1 0 0.1 0z M4 21c0-5 4-7 8-7s8 2 8 7";
    private static final String I_SEARCH = "M10 4a6 6 0 1 0 0.1 0z M15 15l5 5";
    private static final String I_BELL = "M6 17v-6a6 6 0 0 1 12 0v6l2 1H4z M10 21h4";
    private static final String I_LINK = "M10 14l4-4 M8 12l-3 3a3 3 0 0 0 4 4l3-3 M12 8l3-3a3 3 0 0 1 4 4l-3 3";
    private static final String I_CHECK = "M12 3a9 9 0 1 0 0.1 0z M8 12l3 3 5-6";
    private static final String I_CLOCK = "M12 5a8 8 0 1 0 0.1 0z M12 9v4l2 2 M9 2h6";
    private static final String I_GEAR = "M12 4a8 8 0 1 0 0.1 0z M12 9a3 3 0 1 0 0.1 0z";
    private static final String I_CLIP = "M8 12l7-7a3 3 0 0 1 4 4l-9 9a5 5 0 0 1-7-7l8-8";
    private static final String I_CHAT = "M4 5h16v11H10l-5 4v-4H4z";
    private static final String I_BOX = "M4 4h16v16H4z M8 12l3 3 5-6";

    @Override
    public void start(Stage stage) {
        VBox center = new VBox(topBar(), page());
        VBox.setVgrow(center.getChildren().get(1), Priority.ALWAYS);

        BorderPane root = new BorderPane();
        root.setLeft(sidebar());
        root.setCenter(center);

        Scene scene = new Scene(root, 1290, 726);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setTitle("Nexus");
        stage.setScene(scene);
        stage.show();
    }

    private Node page() {
        VBox content = switch (SCREEN) {
            case "calendar" -> calendarPage();
            case "workspaces" -> workspacesPage();
            case "files" -> filesPage();
            case "account" -> accountPage();
            default -> tasksPage();
        };
        content.getStyleClass().add("page");
        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        return scroll;
    }

    // ===== الهيكل المشترك =====
    private VBox sidebar() {
        VBox logo = new VBox();
        logo.setAlignment(Pos.CENTER);
        var url = getClass().getResource("logo.png");
        if (url != null) logo.getChildren().add(new ImageView(new Image(url.toExternalForm())));
        else logo.getChildren().add(label("Nexus", "h1"));
        logo.setMaxWidth(100);

        VBox menu = new VBox(8,
                navItem(I_FOLDER, "Workspaces", "workspaces"),
                navItem(I_TASKS, "Tasks", "tasks"),
                navItem(I_FILE, "Files", "files"),
                navItem(I_CAL, "Calendar", "calendar"));
        VBox.setMargin(menu, new Insets(45, 0, 0, 0));

        VBox side = new VBox(logo, menu, vSpace(), navItem(I_USER, "ACCOUNT", "account"));
        side.getStyleClass().add("sidebar");
        return side;
    }

    private HBox navItem(String path, String text, String id) {
        HBox item = row(12, icon(path, 22), label(text, "nav-text"));
        item.getStyleClass().add("nav-item");
        if (id.equals(SCREEN)) item.getStyleClass().add("active");
        return item;
    }

    private HBox topBar() {
        Button join = button("Join Code", "join");
        join.setGraphic(icon(I_LINK, 18));
        HBox search = row(8, icon(I_SEARCH, 18));
        search.getStyleClass().add("search");
        search.setPrefWidth(215);
        HBox bar = row(20, join, hSpace(), search, icon(I_BELL, 24), avatar("A", 18));
        bar.getStyleClass().add("topbar");
        return bar;
    }

    // ===== 1) المهام =====
    private VBox tasksPage() {
        Region track = progress(0.66, 850, "bar-dark");
        HBox people = row(10, track, hSpace(), avatars(4, 10), pill(40, "pill-light"));
        VBox header = card(row(0, label("Workspace title / academic scope indicator", "h3"),
                hSpace(), label("Student progress", "normal")), people);

        HBox board = row(20,
                column(I_CLOCK, "Pending", taskCard(0, 3), taskCard(0, 3), taskCard(0, 3)),
                column(I_GEAR, "In Progress", taskCard(1, 2), taskCard(1, 3), taskCard(1, 3)),
                column(I_CHECK, "Completed", taskCard(2, 1), taskCard(2, 2)));
        board.setAlignment(Pos.TOP_LEFT);

        return new VBox(12, button("Add task", "add-task"), header, board);
    }

    private VBox column(String path, String title, Node... cards) {
        HBox head = row(10, icon(path, 22), label("●  " + title, "h2"));
        head.getStyleClass().add("column-head");
        VBox body = new VBox(12, cards);
        body.setPadding(new Insets(16));
        VBox col = new VBox(head, body);
        col.getStyleClass().add("column");
        return grow(col);
    }

    /** type: 0 = قيد الانتظار، 1 = قيد التنفيذ، 2 = مكتملة */
    private VBox taskCard(int type, int people) {
        Node top = type == 2
                ? row(10, icon(I_CHECK, 15), pill(68, "pill-light"))
                : row(10, pill(50, "pill-light"), pill(50, "pill-dark"), pill(50, "pill-light"));
        HBox bottom = switch (type) {
            case 0 -> row(10, icon(I_BOX, 16), icon(I_CLIP, 16), icon(I_CHAT, 16));
            case 1 -> row(10, icon(I_CLIP, 16), progress(0.7, 68, "bar-dark"));
            default -> row(10, icon(I_CHECK, 15), pill(32, "pill-light"));
        };
        bottom.getChildren().addAll(hSpace(), avatars(people, 10));
        VBox c = card(top, line(230), line(180), new Separator(), bottom);
        c.getStyleClass().add("task");
        return c;
    }

    // ===== 2) التقويم =====
    private VBox calendarPage() {
        HBox views = row(0, label("Month", "tab-on"), label("Week", "tab"),
                label("Day", "tab"), label("List", "tab"));
        views.getStyleClass().add("tabs");
        HBox search = row(8, icon(I_SEARCH, 14), label("Search schedule...", "muted"));
        search.getStyleClass().add("search");
        search.setPrefWidth(215);
        HBox toolbar = row(18, label("October 2026", "h1"), label("‹  Oct 2026  ›", "normal"),
                views, hSpace(), search, button("+ Add Event", "primary"));

        GridPane grid = new GridPane();
        grid.getStyleClass().add("calendar");
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        for (int i = 0; i < 7; i++) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setPercentWidth(100.0 / 7);
            grid.getColumnConstraints().add(cc);
            Label d = label(days[i], "day-head");
            d.setMaxWidth(Double.MAX_VALUE);
            grid.add(d, i, 0);
        }
        // 1 أكتوبر 2026 يصادف يوم الخميس (العمود رقم 3)
        for (int i = 0; i < 35; i++) {
            int day = i - 2;
            VBox cell = new VBox(4);
            cell.getStyleClass().add("day-cell");
            if (day >= 1 && day <= 31) {
                HBox num = new HBox(label(String.valueOf(day), "normal"));
                num.setAlignment(Pos.TOP_RIGHT);
                cell.getChildren().add(num);
                Node ev = eventFor(day);
                if (ev != null) cell.getChildren().add(ev);
            }
            grid.add(cell, i % 7, i / 7 + 1);
        }

        VBox side = card(label("Upcoming Deadlines", "h3"),
                info("Nexus UI Kit Release", "Oct 8, 2026  •  High Priority"),
                info("Beta Launch Milestone", "Oct 22, 2026  •  Launch"),
                info("Final Deliverables", "Oct 28, 2026  •  Client Approval"),
                label("Today's Schedule", "h3"),
                info("10:00 AM", "Team Sync"),
                info("1:30 PM", "Design Review"),
                info("3:00 PM", "Code Freeze Check"));
        side.setMinWidth(270);

        return new VBox(16, toolbar, row(20, grow(grid), side));
    }

    private Node eventFor(int day) {
        return switch (day) {
            case 5 -> event("Brand Strategy Review", false);
            case 8 -> event("Nexus UI Kit Release", true);
            case 12 -> event("Sprint Planning", false);
            case 14 -> event("Client Feedback Session", false);
            case 19 -> event("Backend Integration", false);
            case 22 -> event("Beta Launch Milestone", true);
            case 26 -> event("Design System QA", false);
            case 28 -> event("Final Deliverables", true);
            default -> null;
        };
    }

    private VBox event(String title, boolean deadline) {
        Label t = label(title, "small");
        t.setWrapText(true);
        VBox e = new VBox(3, t);
        e.getStyleClass().add("event");
        if (deadline) {
            e.getStyleClass().add("deadline");
            e.getChildren().add(label("Deadline", "badge"));
        }
        return e;
    }

    private VBox info(String title, String sub) {
        VBox box = new VBox(4, label(title, "normal"), label(sub, "muted"));
        box.getStyleClass().add("inner-card");
        return box;
    }

    // ===== 3) مساحات العمل =====
    private VBox workspacesPage() {
        HBox top = row(16,
                workspace("Product & Engineering", "18 Members • 14 Boards • Primary", 0.78, 5),
                workspace("Marketing & Growth", "8 Members • 6 Boards • Active", 0.62, 4),
                workspace("Client Deliverables", "6 Members • 4 Boards • Active", 0.90, 4),
                workspace("Design Systems & Brand", "5 Members • 3 Boards • Active", 0.85, 4));
        top.getChildren().get(0).getStyleClass().add("selected");

        GridPane stats = table(
                new Node[]{stat("Total Active Boards", "27 Boards"), stat("Total Workspace Members", "37 Users")},
                new Node[]{new VBox(6, stat("Storage Used", "42.8 GB / 100 GB"), progress(0.43, 220, "bar-gold")),
                        stat("Overall Productivity", "86% On Track")});
        VBox overview = card(label("Workspace Overview", "h3"), stats);

        VBox boards = card(label("Active Boards", "h3"), table(
                texts("Sprint 14 Kanban", "42 tasks", "Updated 2h ago"),
                texts("Product Roadmap 2026", "18 milestones", "Updated 4h ago"),
                texts("Component Library v2", "24 items", "Updated 1d ago"),
                texts("Q4 Launch Strategy", "12 deliverables", "Updated 2d ago")));

        VBox members = card(label("Member Permissions & Roles", "h3"), table(
                texts("Name", "Role", "Workspace Access", "Permissions", ""),
                member("Alex Mercer", "Owner", "Full Workspace Access", "Admin", true),
                member("Sarah Jenkins", "Product Lead", "4 Boards", "Admin", true),
                member("David Chen", "Engineer", "3 Boards", "Member", false),
                member("Elena Rostova", "Designer", "2 Boards", "Member", false),
                member("Marcus Vance", "Manager", "3 Boards", "Editor", false)));

        TextField emails = new TextField();
        emails.setPromptText("Enter email addresses (comma separated)");
        Button send = button("Send Invitation", "primary");
        send.setMaxWidth(Double.MAX_VALUE);
        VBox invite = card(label("Invite New Members", "h3"), label("Invite to Workspace", "normal"), emails,
                row(8, grow(label("Role: Member  ⌄", "field")), grow(label("All Boards  ⌄", "field"))),
                send, new Separator(), label("Pending Invites (3)", "normal"),
                pending("alex.mercer@gmail.com"), pending("sarah.jenkins@gmail.com"));
        invite.setMinWidth(320);

        return new VBox(16, top, row(16, grow(overview), grow(boards)), row(16, grow(members), invite));
    }

    private VBox workspace(String name, String sub, double value, int people) {
        VBox c = card(label(name, "h3"), label(sub, "muted"), avatars(people, 10),
                row(8, progress(value, 165, "bar-gold"), label(Math.round(value * 100) + "%", "small")));
        return grow(c);
    }

    private VBox stat(String title, String value) {
        return new VBox(2, label(title, "muted"), label(value, "h1"));
    }

    private Node[] member(String name, String role, String access, String perm, boolean on) {
        return new Node[]{row(8, avatar(name.substring(0, 1), 10), label(name, "normal")),
                label(role, "normal"), label(access, "normal"), label(perm + "  ⌄", "normal"), toggle(on)};
    }

    private HBox pending(String email) {
        return row(10, label(email, "small"), hSpace(), label("Resend", "link"), label("Revoke", "danger"));
    }

    // ===== 4) الملفات =====
    private VBox filesPage() {
        ProgressBar storage = progress(0.428, 100, "bar-gold");
        storage.setMaxWidth(Double.MAX_VALUE);
        VBox usage = card(label("Storage: 42.8 GB of 100 GB used", "h3"), storage,
                row(8, label("● Documents (12.4 GB)", "chip"), label("● Designs & Assets (18.2 GB)", "chip"),
                        label("● Media (8.6 GB)", "chip"), label("● Other (3.6 GB)", "chip")));

        HBox folders = row(14,
                folder("Design Assets", "342 files • 12.4 GB"),
                folder("Client Briefs & Contracts", "48 files • 1.2 GB"),
                folder("Sprint Deliverables", "156 files • 4.8 GB"),
                folder("Marketing & Brand", "89 files • 3.2 GB"),
                folder("User Research & Testing", "112 files • 2.1 GB"));

        TilePane files = new TilePane(14, 14);
        files.setPrefColumns(4);
        files.getChildren().addAll(
                file("FIG", "Nexus_Design_System_v2.fig", "Updated 2 hrs ago • 42 MB • Alex M."),
                file("PDF", "Q4_Project_Milestones.pdf", "Updated yesterday • 4.2 MB • Sarah K."),
                file("Ai", "Brand_Identity_Guidelines.ai", "Updated Oct 24 • 85 MB • Elena R."),
                file("DOC", "User_Interview_Insights.docx", "Updated Oct 22 • 1.1 MB • David T."),
                file("PNG", "Homepage_Mockup_Final.png", "Updated Oct 20 • 12.8 MB • Liam B."),
                file("XLS", "Budget_Forecast_2026.xlsx", "Updated Oct 18 • 850 KB • Michael B."));

        HBox foldersTitle = row(8, label("Folders", "h2"), hSpace(),
                label("Grid", "chip"), label("List", "tab"));
        HBox filesTitle = row(16, label("All Files", "h2"), hSpace(),
                label("All Files", "normal"), label("Starred", "normal"), label("Sort by", "normal"));

        return new VBox(14, usage, foldersTitle, folders, filesTitle, files);
    }

    private VBox folder(String name, String sub) {
        return grow(card(icon(I_FOLDER, 28), label(name, "normal"), label(sub, "muted")));
    }

    private VBox file(String type, String name, String sub) {
        StackPane preview = new StackPane(label(type, "file-type"));
        preview.getStyleClass().add("preview");
        VBox f = new VBox(4, preview, label(name, "normal"), label(sub, "muted"));
        f.getStyleClass().add("card");
        f.setPrefWidth(244);
        return f;
    }

    // ===== 5) الحساب =====
    private VBox accountPage() {
        VBox who = new VBox(4, label("Alex Mercer", "h1"), label("Senior Product Designer", "normal"),
                row(10, label("San Francisco, CA • 12:34 PM Local Time", "muted"), label("Active • Online", "badge")),
                row(12, button("Upload New Photo", "secondary"), label("Remove Photo", "link")));
        VBox complete = new VBox(6, label("Profile Completeness: 92%", "h3"), progress(0.92, 180, "bar-gold"));
        complete.setAlignment(Pos.BOTTOM_RIGHT);
        HBox banner = row(20, avatar("A", 50), who, hSpace(), complete);
        banner.getStyleClass().addAll("card", "banner");

        GridPane form = new GridPane();
        form.setHgap(16);
        form.setVgap(10);
        String[][] fields = {{"First Name", "Alex"}, {"Last Name", "Mercer"},
                {"Email Address", "alex.mercer@nexus.io"}, {"Phone Number", "+1 (555) 234-5678"},
                {"Job Title", "Senior Product Designer"}, {"Department", "Design & UX"}};
        for (int i = 0; i < fields.length; i++) {
            TextField tf = new TextField(fields[i][1]);
            tf.setEditable(false);
            tf.setPrefWidth(230);
            form.add(new VBox(3, label(fields[i][0], "small"), tf), i % 2, i / 2);
        }
        VBox personal = card(label("Personal Information", "h3"), form);

        PasswordField current = new PasswordField();
        current.setText("123456789012");
        current.setEditable(false);
        PasswordField next = new PasswordField();
        next.setEditable(false);
        VBox security = card(label("Password & Security", "h3"),
                row(12, new VBox(3, label("Current Password", "small"), current),
                        new VBox(3, label("New Password", "small"), next),
                        new VBox(3, label(" ", "small"), button("Update Password", "secondary"))),
                row(0, new VBox(label("Two-Factor Authentication", "normal"),
                        label("Enabled • Authenticator App", "muted")), hSpace(), toggle(true)),
                label("Active Sessions", "normal"),
                label("MacBook Pro • San Francisco • Current Session", "muted"));

        VBox log = card(label("Recent Activity Log", "h3"),
                activity(I_CHECK, "Updated task status in Nexus Design System", "24m ago"),
                activity(I_FILE, "Uploaded brand guidelines asset to Files", "2h ago"),
                activity(I_USER, "Logged in from Chrome on macOS", "Today, 9:14 AM"),
                activity(I_CHECK, "Completed 'Refine UI Design System' milestone", "Yesterday, 4:15 PM"),
                label("View activity log", "link"));

        VBox left = new VBox(16, personal, security);
        VBox right = new VBox(vSpace(), log);
        return new VBox(16, banner, row(18, grow(left), grow(right)));
    }

    private HBox activity(String path, String text, String time) {
        return row(8, icon(path, 14), label(text, "small"), hSpace(), label(time, "muted"));
    }

    // ===== عناصر مساعدة =====
    private static Label label(String text, String style) {
        Label l = new Label(text);
        l.getStyleClass().add(style);
        return l;
    }

    private static Button button(String text, String style) {
        Button b = new Button(text);
        b.getStyleClass().add(style);
        b.setFocusTraversable(false);
        return b;
    }

    private static HBox row(double gap, Node... nodes) {
        HBox h = new HBox(gap, nodes);
        h.setAlignment(Pos.CENTER_LEFT);
        return h;
    }

    private static VBox card(Node... nodes) {
        VBox v = new VBox(10, nodes);
        v.getStyleClass().add("card");
        return v;
    }

    private static <T extends Region> T grow(T node) {
        node.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(node, Priority.ALWAYS);
        return node;
    }

    private static Region hSpace() {
        Region r = new Region();
        HBox.setHgrow(r, Priority.ALWAYS);
        return r;
    }

    private static Region vSpace() {
        Region r = new Region();
        VBox.setVgrow(r, Priority.ALWAYS);
        return r;
    }

    /** أيقونة مرسومة على شبكة 24x24 ثم مصغرة للحجم المطلوب */
    private static Node icon(String path, double size) {
        SVGPath p = new SVGPath();
        p.setContent(path);
        p.getStyleClass().add("icon");
        p.setScaleX(size / 24);
        p.setScaleY(size / 24);
        return new javafx.scene.Group(p);
    }

    private static StackPane avatar(String letter, double radius) {
        Circle c = new Circle(radius);
        c.getStyleClass().add("avatar");
        Label l = label(letter, "avatar-text");
        l.setStyle("-fx-font-size: " + radius + "px;");
        return new StackPane(c, l);
    }

    private static HBox avatars(int count, double radius) {
        String[] names = {"A", "S", "D", "E", "M"};
        HBox h = new HBox(-5);
        h.setAlignment(Pos.CENTER_LEFT);
        for (int i = 0; i < count; i++) h.getChildren().add(avatar(names[i % names.length], radius));
        return h;
    }

    private static ProgressBar progress(double value, double width, String style) {
        ProgressBar p = new ProgressBar(value);
        p.setPrefWidth(width);
        p.getStyleClass().add(style);
        return p;
    }

    private static Region pill(double width, String style) {
        Region r = new Region();
        r.setMinSize(width, 14);
        r.setMaxSize(width, 14);
        r.getStyleClass().add(style);
        return r;
    }

    private static Region line(double width) {
        Region r = new Region();
        r.setMinHeight(7);
        r.setMaxSize(width, 7);
        r.getStyleClass().add(width > 200 ? "line" : "line-light");
        return r;
    }

    private static StackPane toggle(boolean on) {
        Region track = new Region();
        track.setMinSize(32, 18);
        track.setMaxSize(32, 18);
        track.getStyleClass().add(on ? "toggle-on" : "toggle-off");
        Circle knob = new Circle(7);
        knob.getStyleClass().add("knob");
        StackPane s = new StackPane(track, knob);
        s.setMaxSize(32, 18);
        knob.setTranslateX(on ? 7 : -7);
        return s;
    }

    private static Node[] texts(String... values) {
        Node[] n = new Node[values.length];
        for (int i = 0; i < values.length; i++) n[i] = label(values[i], "small");
        return n;
    }

    private static GridPane table(Node[]... rows) {
        GridPane g = new GridPane();
        g.setVgap(14);
        g.setHgap(12);
        for (int c = 0; c < rows[0].length; c++) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setHgrow(Priority.ALWAYS);
            g.getColumnConstraints().add(cc);
        }
        for (int r = 0; r < rows.length; r++) g.addRow(r, rows[r]);
        return g;
    }

    public static void main(String[] args) {
        launch(args);
    }
}