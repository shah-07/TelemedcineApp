module mainpackage.telemedicineapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires jnanoid;
    requires org.apache.commons.lang3;
    requires java.desktop;
    requires kernel;
    requires layout;
    requires jdk.httpserver;

    exports mainpackage.telemedicineapp.Ashik.CEO;
    opens mainpackage.telemedicineapp.Ashik.CEO to javafx.fxml;
    exports mainpackage.telemedicineapp.Ashik.ITAdmin;
    opens mainpackage.telemedicineapp.Ashik.ITAdmin to javafx.fxml;
    exports mainpackage.telemedicineapp.Imtia.Patient;
    opens mainpackage.telemedicineapp.Imtia.Patient to javafx.fxml;
    exports mainpackage.telemedicineapp.Imtia.Pharmacist;
    opens mainpackage.telemedicineapp.Imtia.Pharmacist to javafx.fxml;
    exports mainpackage.telemedicineapp.SahParan.Doctor;
    opens mainpackage.telemedicineapp.SahParan.Doctor to javafx.fxml;
    exports mainpackage.telemedicineapp.SahParan.LabTechnician;
    opens mainpackage.telemedicineapp.SahParan.LabTechnician to javafx.fxml;
    exports mainpackage.telemedicineapp.Tasfia.Accountant;
    opens mainpackage.telemedicineapp.Tasfia.Accountant to javafx.fxml;
    exports mainpackage.telemedicineapp.Tasfia.GuestUser;
    opens mainpackage.telemedicineapp.Tasfia.GuestUser to javafx.fxml;
    exports mainpackage.telemedicineapp.telemedicineapp;
    opens mainpackage.telemedicineapp.telemedicineapp to javafx.fxml;
}
