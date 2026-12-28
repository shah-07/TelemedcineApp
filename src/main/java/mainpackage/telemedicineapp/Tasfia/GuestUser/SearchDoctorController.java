package mainpackage.telemedicineapp.Tasfia.GuestUser;

import mainpackage.telemedicineapp.SahParan.Doctor.Doctor;
import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import mainpackage.telemedicineapp.telemedicineapp.User;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.List;

public class SearchDoctorController {

    @FXML
    private TextField nameTF;
    @FXML
    private ComboBox<String> departmentCB;
    @FXML
    private TableView<Doctor> doctorsTV;
    @FXML
    private Label messageLabel;

    private final List<Doctor> doctors = new ArrayList<>();

    @FXML
    public void initialize() {
        Screens.addColumn(doctorsTV, "Doctor", 200, Doctor::getName);
        Screens.addColumn(doctorsTV, "Department", 170, Doctor::getSpecialized);
        Screens.addColumn(doctorsTV, "Hours", 120, d -> "09:00 - 17:00");
        Screens.addColumn(doctorsTV, "Fee", 95, Doctor::getFee);
        doctorsTV.setPlaceholder(new Label("No doctors found"));
        departmentCB.getItems().add("All");
        for (User user : Accounts.active(Accounts.Role.DOCTOR)) {
            Doctor doctor = (Doctor) user;
            doctors.add(doctor);
            if (!departmentCB.getItems().contains(doctor.getSpecialized())) departmentCB.getItems().add(doctor.getSpecialized());
        }
        departmentCB.setValue("All");
        departmentCB.valueProperty().addListener((obs, oldValue, newValue) -> showDoctors());
        nameTF.textProperty().addListener((obs, oldValue, newValue) -> showDoctors());
        showDoctors();
    }

    private void showDoctors() {
        String name = nameTF.getText().trim().toLowerCase();
        String department = departmentCB.getValue();
        doctorsTV.setItems(FXCollections.observableArrayList(doctors.stream()
                .filter(d -> d.getName().toLowerCase().contains(name))
                .filter(d -> department.equals("All") || department.equals(d.getSpecialized())).toList()));
    }

    @FXML
    public void profileButtonOnAction(ActionEvent actionEvent) {
        Doctor doctor = doctorsTV.getSelectionModel().getSelectedItem();
        if (doctor == null) {
            messageLabel.setText("Please select a doctor");
            return;
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION, doctor.getSpecialized() + "\nVisits: 09:00 - 17:00\nFee: " + doctor.getFee());
        alert.setHeaderText(doctor.getName());
        alert.showAndWait();
    }

    @FXML
    public void bookButtonOnAction(ActionEvent actionEvent) {
        messageLabel.setText("Please sign up on the login page first, then book there.");
    }
}
