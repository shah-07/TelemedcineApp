package mainpackage.telemedicineapp.Imtia.Pharmacist;

import mainpackage.telemedicineapp.Imtia.Patient.Messages;
import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PharmacistShareUpdateToDoctorController {

    @FXML
    private ComboBox<User> doctorCB;
    @FXML
    private TextArea notesTA;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        doctorCB.getItems().addAll(Accounts.active(Accounts.Role.DOCTOR));
    }

    @FXML
    public void sendOA(ActionEvent actionEvent) {
        if (doctorCB.getValue() == null || notesTA.getText().isBlank()) {
            messageLabel.setText("Please choose a doctor and enter a message");
            return;
        }
        Messages.send(doctorCB.getValue().getId(), notesTA.getText());
        messageLabel.setText("Sent to " + doctorCB.getValue().getName());
        notesTA.clear();
    }
}
