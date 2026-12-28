package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.telemedicineapp.LoginController;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.io.IOException;

public class PatientSignUpController
{
    @javafx.fxml.FXML
    private TextField nameTF;
    @javafx.fxml.FXML
    private DatePicker dateOfBirthDP;
    @javafx.fxml.FXML
    private ComboBox<String> genderCB;
    @javafx.fxml.FXML
    private PasswordField passwordPF;
    @javafx.fxml.FXML
    private PasswordField repeatPasswordPF;
    @javafx.fxml.FXML
    private Label errorMessageLabel;

    @javafx.fxml.FXML
    public void initialize() {
        genderCB.getItems().addAll("Male", "Female", "Other");
    }

    @javafx.fxml.FXML
    public void signUpButtonOA(ActionEvent actionEvent) throws IOException {
        errorMessageLabel.setText("");
        if (!passwordPF.getText().equals(repeatPasswordPF.getText())) {
            errorMessageLabel.setText("The two passwords are not the same");
            return;
        }

        Patient patient;
        try {
            patient = PatientAccounts.signUp(nameTF.getText(), dateOfBirthDP.getValue(), genderCB.getValue(), passwordPF.getText());
        } catch (IllegalArgumentException e) {
            errorMessageLabel.setText(e.getMessage());
            return;
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Your ID is " + patient.getId() + ". Write it down, you need it to log in.");
        alert.setHeaderText("Account created");
        alert.showAndWait();
        LoginController.showLogin(nameTF.getScene(), Integer.toString(patient.getId()));
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        LoginController.showLogin(nameTF.getScene(), "");
    }
}
