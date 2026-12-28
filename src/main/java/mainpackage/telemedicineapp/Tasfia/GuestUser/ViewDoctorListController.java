package mainpackage.telemedicineapp.Tasfia.GuestUser;

import mainpackage.telemedicineapp.SahParan.Doctor.Doctor;
import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import mainpackage.telemedicineapp.telemedicineapp.User;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ViewDoctorListController {

    @FXML
    private TableView<User> doctorsTV;

    @FXML
    public void initialize() {
        Screens.addColumn(doctorsTV, "Doctor", 290, User::getName);
        Screens.addColumn(doctorsTV, "Specialist", 290, d -> ((Doctor) d).getSpecialized());
        doctorsTV.setPlaceholder(new Label("No doctors found"));
        doctorsTV.setItems(FXCollections.observableArrayList(Accounts.active(Accounts.Role.DOCTOR)));
    }
}
