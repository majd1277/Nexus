    package org.example.nexus.UI.Control;

    import javafx.application.Application;
    import javafx.geometry.Insets;
    import javafx.geometry.Pos;
    import javafx.scene.Scene;
    import javafx.scene.control.*;
    import javafx.scene.layout.*;
    import javafx.stage.Stage;
    import org.example.nexus.Code.Model.user;

    import java.util.ArrayList;
    import java.util.List;

    public class NexusLoginApp extends Application {

        private List<user> registeredUsers = new ArrayList<>();

        @Override
        public void init() {
            user dummyUser = new user(
                    1234567890L,
                    "Test User",
                    "nexus_admin",
                    "123",
                    "test@nexus.com",
                    null,
                    null,
                    25
            );
            registeredUsers.add(dummyUser);
        }

        @Override
        public void start(Stage primaryStage) {
            primaryStage.setTitle("Nexus - Login (IntelliJ Theme)");

            // 1. الخلفية العامة للنافذة (تطابق لون نافذة IntelliJ الخلفية #1e1f22)
            StackPane root = new StackPane();
            root.setStyle("-fx-background-color: #1e1f22;");

            // 2. بطاقة تسجيل الدخول (تطابق لون الـ Panels والـ Dialogs في IntelliJ #2b2d30)
            VBox card = new VBox(14);
            card.setAlignment(Pos.CENTER_LEFT);
            card.setPadding(new Insets(35));
            card.setMaxWidth(400);
            card.setMaxHeight(480);
            card.setStyle(
                    "-fx-background-color: #2b2d30; " +
                            "-fx-background-radius: 8px; " +
                            "-fx-border-color: #393b40; " +
                            "-fx-border-radius: 8px; " +
                            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.4), 20, 0, 0, 4);"
            );

            // العناوين
            Label titleLabel = new Label("Welcome to Nexus");
            titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #dfe1e5;");

            Label subtitleLabel = new Label("Sign in to your development environment");
            subtitleLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #9aa0a6; -fx-padding: 0 0 10 0;");

            // حقل اسم المستخدم
            Label userLabel = new Label("Username");
            userLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: 600; -fx-text-fill: #ced0d6;");

            TextField txtUsername = new TextField();
            txtUsername.setPromptText("Enter username");
            txtUsername.setStyle(
                    "-fx-background-color: #1e1f22; -fx-text-fill: #dfe1e5; " +
                            "-fx-background-radius: 4px; -fx-border-radius: 4px; " +
                            "-fx-border-color: #393b40; -fx-padding: 8 12; -fx-font-size: 13px;"
            );

            // حقل كلمة المرور
            Label passLabel = new Label("Password");
            passLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: 600; -fx-text-fill: #ced0d6;");

            PasswordField txtPassword = new PasswordField();
            txtPassword.setPromptText("Enter password");
            txtPassword.setStyle(
                    "-fx-background-color: #1e1f22; -fx-text-fill: #dfe1e5; " +
                            "-fx-background-radius: 4px; -fx-border-radius: 4px; " +
                            "-fx-border-color: #393b40; -fx-padding: 8 12; -fx-font-size: 13px;"
            );

            // زر تسجيل الدخول (مطابق لأزرار IntelliJ البنفسجية/الزرقاء للعمليات الرئيسية #3574f0 أو البنفسجي المميز #8ab4f8)
            Button btnLogin = new Button("Log In");
            btnLogin.setMaxWidth(Double.MAX_VALUE);
            btnLogin.setStyle(
                    "-fx-background-color: #3574f0; -fx-text-fill: white; -fx-font-size: 14px; " +
                            "-fx-font-weight: bold; -fx-background-radius: 4px; -fx-padding: 10 20; -fx-cursor: hand;"
            );

            // تأثير عند مرور الماوس على الزر
            btnLogin.setOnMouseEntered(e -> btnLogin.setStyle(
                    "-fx-background-color: #2b5cd9; -fx-text-fill: white; -fx-font-size: 14px; " +
                            "-fx-font-weight: bold; -fx-background-radius: 4px; -fx-padding: 10 20; -fx-cursor: hand;"
            ));
            btnLogin.setOnMouseExited(e -> btnLogin.setStyle(
                    "-fx-background-color: #3574f0; -fx-text-fill: white; -fx-font-size: 14px; " +
                            "-fx-font-weight: bold; -fx-background-radius: 4px; -fx-padding: 10 20; -fx-cursor: hand;"
            ));

            // رابط التسجيل السفلي
            HBox linkBox = new HBox(5);
            linkBox.setAlignment(Pos.CENTER);
            Label noAccLabel = new Label("New to Nexus?");
            noAccLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #9aa0a6;");

            Hyperlink registerLink = new Hyperlink("Create account");
            registerLink.setStyle("-fx-font-size: 12px; -fx-text-fill: #589df6; -fx-underline: true;");
            linkBox.getChildren().addAll(noAccLabel, registerLink);

            // برمجة زر تسجيل الدخول
            btnLogin.setOnAction(e -> {
                String uname = txtUsername.getText();
                String upass = txtPassword.getText();

                if (uname.isEmpty() || upass.isEmpty()) {
                    showAlert(Alert.AlertType.WARNING, "Validation Error", "Please fill in all fields.");
                    return;
                }

                user authenticatedUser = null;
                for (user u : registeredUsers) {
                    if (u.getUsername().equals(uname) && u.getPassWord().equals(upass)) {
                        authenticatedUser = u;
                        break;
                    }
                }

                if (authenticatedUser != null) {
                    showAlert(Alert.AlertType.INFORMATION, "Success", "Welcome back, " + authenticatedUser.getName() + "!");
                    primaryStage.close();
                } else {
                    showAlert(Alert.AlertType.ERROR, "Authentication Failed", "Invalid credentials.");
                    txtPassword.clear();
                }
            });

            card.getChildren().addAll(
                    titleLabel,
                    subtitleLabel,
                    userLabel,
                    txtUsername,
                    passLabel,
                    txtPassword,
                    new Label(),
                    btnLogin,
                    new Label(),
                    linkBox
            );

            root.getChildren().add(card);

            Scene scene = new Scene(root, 800, 600);
            primaryStage.setScene(scene);
            primaryStage.show();
        }

        private void showAlert(Alert.AlertType type, String title, String content) {
            Alert alert = new Alert(type);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(content);
            alert.showAndWait();
        }

        public static void main(String[] args) {
            launch(args);
        }
    }