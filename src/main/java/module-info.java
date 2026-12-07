module com.demoocho {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;

    opens com.demoocho.controller to javafx.fxml;
    exports com.demoocho;
}