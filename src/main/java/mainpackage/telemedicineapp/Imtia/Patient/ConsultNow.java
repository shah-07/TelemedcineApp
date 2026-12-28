package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.SahParan.Doctor.Doctor;
import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import mainpackage.telemedicineapp.telemedicineapp.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDateTime;

public class ConsultNow {

    @FXML
    private ComboBox<String> typeOfDoctorCB;
    @FXML
    private ComboBox<String> consultTypeCB;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        for (User user : Accounts.active(Accounts.Role.DOCTOR)) {
            String type = ((Doctor) user).getSpecialized();
            if (!typeOfDoctorCB.getItems().contains(type)) typeOfDoctorCB.getItems().add(type);
        }
        consultTypeCB.getItems().addAll("Audio Call", "Video Call");
    }

    @FXML
    public void requestButtonOA(ActionEvent actionEvent) {
        if (typeOfDoctorCB.getValue() == null || consultTypeCB.getValue() == null) {
            messageLabel.setText("Please choose the type of doctor and call");
            return;
        }
        Appointment a = Bookings.consultNow(Session.getPatient(), typeOfDoctorCB.getValue(), consultTypeCB.getValue(), LocalDateTime.now());
        messageLabel.setText(a == null ? "Nobody is free right now. Please book an appointment instead."
                : a.getDoctorName() + " can see you now. It is under My Appointments.");
    }
}
