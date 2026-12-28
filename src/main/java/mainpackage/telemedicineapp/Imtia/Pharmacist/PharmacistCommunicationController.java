package mainpackage.telemedicineapp.Imtia.Pharmacist;

import mainpackage.telemedicineapp.Imtia.Patient.Messages;
import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import mainpackage.telemedicineapp.telemedicineapp.User;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PharmacistCommunicationController {

    @FXML
    private TableView<User> patientsTV;
    @FXML
    private TextArea textTA;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        Screens.addColumn(patientsTV, "ID", 120, User::getId);
        Screens.addColumn(patientsTV, "Patient", 400, User::getName);
        patientsTV.setPlaceholder(new Label("There are no patients yet"));
        patientsTV.setItems(FXCollections.observableArrayList(Accounts.active(Accounts.Role.PATIENT)));
    }

    private void send(String text) {
        User patient = patientsTV.getSelectionModel().getSelectedItem();
        if (patient == null || text.isBlank()) {
            messageLabel.setText("Please select a patient and enter a message");
            return;
        }
        Messages.send(patient.getId(), text);
        messageLabel.setText("Sent to " + patient.getName());
        textTA.clear();
    }

    @FXML
    public void startChatOA(ActionEvent actionEvent) {
        send(textTA.getText());
    }

    @FXML
    public void videoCallOA(ActionEvent actionEvent) {
        send("The pharmacist would like a video call with you.");
    }
}
