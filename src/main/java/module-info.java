module org.example.nexus {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    // السماح للـ JavaFX بالوصول لجميع الحزم الخاصة بك
    opens org.example.nexus to javafx.fxml;
    opens org.example.nexus.Code to javafx.graphics, javafx.fxml;
    opens org.example.nexus.UIAndController to javafx.graphics, javafx.fxml;
    opens UIAndController to javafx.graphics, javafx.fxml;

    exports org.example.nexus;
    exports UIAndController;
    exports Code.Model;
    exports Code.AI;
    exports DB;    exports org.example.nexus.UIAndController;
    exports org.example.nexus.Code.Model;
    opens org.example.nexus.Code.Model to javafx.fxml, javafx.graphics;
}