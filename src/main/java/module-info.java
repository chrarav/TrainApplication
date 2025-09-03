module com.example.trainapplication {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.trainapplication to javafx.fxml;
    exports com.example.trainapplication;
}