package org.example.nexus;

import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NexusApplication {

    public static void main(String[] args) {
        Application.launch(JavaFxApp.class, args);
    }

}