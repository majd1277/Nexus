module org.example.nexus {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.ikonli.javafx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens org.example.nexus to javafx.fxml, javafx.graphics;
    opens org.example.nexus.UI to javafx.fxml, javafx.graphics;
    opens org.example.nexus.Code.Model to javafx.fxml, javafx.graphics;

    exports org.example.nexus;
    exports org.example.nexus.UI;
    exports org.example.nexus.Code.Model;
    exports org.example.nexus.UI.Control;
    opens org.example.nexus.UI.Control to javafx.fxml, javafx.graphics;
    exports org.example.nexus.UI.View;
    opens org.example.nexus.UI.View to javafx.fxml, javafx.graphics;
}