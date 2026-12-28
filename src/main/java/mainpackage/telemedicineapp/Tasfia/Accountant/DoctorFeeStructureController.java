package mainpackage.telemedicineapp.Tasfia.Accountant;

import mainpackage.telemedicineapp.SahParan.Doctor.Doctor;
import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Logs;
import mainpackage.telemedicineapp.telemedicineapp.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class DoctorFeeStructureController {

    @FXML
    private ComboBox<User> doctorCB;
    @FXML
    private TextField currentFeeTF;
    @FXML
    private TextField newFeeTF;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        currentFeeTF.setEditable(false);
        doctorCB.getItems().addAll(Accounts.active(Accounts.Role.DOCTOR));
        doctorCB.valueProperty().addListener((obs, oldDoctor, doctor) -> currentFeeTF.setText(String.valueOf(((Doctor) doctor).getFee())));
    }

    @FXML
    public void saveButtonOnAction(ActionEvent actionEvent) {
        if (doctorCB.getValue() == null || !newFeeTF.getText().matches("[1-9][0-9]{0,5}")) {
            messageLabel.setText("Please choose a doctor and enter the fee in digits");
            return;
        }
        Doctor doctor = (Doctor) doctorCB.getValue();
        doctor.setFee(Double.parseDouble(newFeeTF.getText()));
        Accounts.setDoctorFee(doctor.getId(), doctor.getFee());
        Logs.add("Account", "Fee of " + doctor.getName() + " changed to " + doctor.getFee());
        currentFeeTF.setText(String.valueOf(doctor.getFee()));
        newFeeTF.clear();
        messageLabel.setText("Saved. New bookings with " + doctor.getName() + " cost " + doctor.getFee());
    }
}
