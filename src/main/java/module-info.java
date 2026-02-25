module com.example.gestion_bibliotheques {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    // requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires java.persistence;
    requires static lombok;
    //requires eu.hansolo.tilesfx;
    // requires com.almasb.fxgl.all;
    requires org.hibernate.orm.core;
    requires java.sql;
    requires kernel;
    requires layout;
    opens com.example.devoir_javafx.models to javafx.base, javafx.fxml, org.hibernate.orm.core;

    opens com.example.devoir_javafx to javafx.fxml, org.hibernate.orm.core;
    exports com.example.devoir_javafx;
    opens com.example.devoir_javafx.Controller to javafx.fxml, org.hibernate.orm.core;
}