module com.josephsystems.elpcl {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.elpcl to javafx.fxml;
    exports com.josephsystems.elpcl;
}