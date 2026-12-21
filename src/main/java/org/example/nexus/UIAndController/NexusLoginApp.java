package org.example.nexus.UIAndController;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class NexusLoginApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Nexus - Login");

        TextField txtUsername = new TextField();
        PasswordField txtPassword = new PasswordField();
        Button btnLogin = new Button("Log In");

        btnLogin.setOnAction(e -> {
            String uname = txtUsername.getText().trim();
            String upass = txtPassword.getText();

            if (uname.isEmpty() || upass.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Please fill in all fields.");
                return;
            }

            // TODO: Delegate authentication to AuthController / AuthService and read UserSession
            showAlert(Alert.AlertType.INFORMATION, "Pending Integration", "AuthController hookup required.");
        });

        VBox card = new VBox(12, txtUsername, txtPassword, btnLogin);
        Scene scene = new Scene(new StackPane(card), 800, 600);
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