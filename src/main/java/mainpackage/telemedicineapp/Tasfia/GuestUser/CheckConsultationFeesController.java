package mainpackage.telemedicineapp.Tasfia.GuestUser;

import mainpackage.telemedicineapp.SahParan.Doctor.Doctor;
import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import mainpackage.telemedicineapp.telemedicineapp.User;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class CheckConsultationFeesController {

    @FXML
    private TableView<User> doctorsTV;

    @FXML
    public void initialize() {
        Screens.addColumn(doctorsTV, "Doctor", 230, User::getName);
        Screens.addColumn(doctorsTV, "Specialist", 220, d -> ((Doctor) d).getSpecialized());
        Screens.addColumn(doctorsTV, "Fee", 130, d -> ((Doctor) d).getFee());
        doctorsTV.setPlaceholder(new Label("No doctors found"));
        doctorsTV.setItems(FXCollections.observableArrayList(Accounts.active(Accounts.Role.DOCTOR)));
    }
}
