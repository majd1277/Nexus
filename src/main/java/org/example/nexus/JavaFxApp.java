package org.example.nexus;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.nexus.UI.Control.NexusLoginApp;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

public class JavaFxApp extends Application {

    private ConfigurableApplicationContext context;

    @Override
    public void init() {
        context = new SpringApplicationBuilder(NexusApplication.class).run();
    }

    @Override
    public void start(Stage stage) {
        NexusLoginApp login = new NexusLoginApp();
        login.init();        // creates the test user
        login.start(stage);  // shows the window
    }

    @Override
    public void stop() {
        context.close();
    }
}