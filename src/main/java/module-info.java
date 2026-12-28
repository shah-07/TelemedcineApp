module mainpackage.telemedicineapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires jnanoid;
    requires org.apache.commons.lang3;
    requires java.desktop;
    requires kernel;
    requires layout;
    requires jdk.httpserver;

    opens mainpackage.telemedicineapp.telemedicineapp to javafx.fxml;
    exports mainpackage.telemedicineapp.telemedicineapp;
    exports Imtia;
    opens Imtia to javafx.fxml;
    exports Ashik;
    opens Ashik to javafx.fxml;
    exports Tasfia;
    opens Tasfia to javafx.fxml;
    exports mainpackage.telemedicineapp.Admin;
    opens mainpackage.telemedicineapp.Admin to javafx.fxml;
    exports mainpackage.telemedicineapp.Doctor;
    opens mainpackage.telemedicineapp.Doctor to javafx.fxml;
    exports mainpackage.telemedicineapp.LabTechnician;
    opens mainpackage.telemedicineapp.LabTechnician to javafx.fxml;
}