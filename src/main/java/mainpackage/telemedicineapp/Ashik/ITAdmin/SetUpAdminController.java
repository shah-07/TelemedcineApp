package mainpackage.telemedicineapp.Ashik.ITAdmin;

import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.LoginController;
import mainpackage.telemedicineapp.telemedicineapp.User;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.io.IOException;

// Creates the first IT Admin. The login page offers this only while there is none.
public class SetUpAdminController
{
    @javafx.fxml.FXML
    private TextField nameTF;
    @javafx.fxml.FXML
    private PasswordField passwordPF;
    @javafx.fxml.FXML
    private PasswordField repeatPasswordPF;
    @javafx.fxml.FXML
    private Label errorMessageLabel;

    @javafx.fxml.FXML
    public void saveButtonOA(ActionEvent actionEvent) throws IOException {
        errorMessageLabel.setText("");
        if (!passwordPF.getText().equals(repeatPasswordPF.getText())) {
            errorMessageLabel.setText("The two passwords are not the same");
            return;
        }

        User admin;
        try {
            admin = Accounts.setUpFirstAdmin(nameTF.getText(), passwordPF.getText());
        } catch (IllegalArgumentException | IllegalStateException e) {
            errorMessageLabel.setText(e.getMessage());
            return;
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Your ID is " + admin.getId() + ". Write it down, you need it to log in.");
        alert.setHeaderText("IT Admin account created");
        alert.showAndWait();
        LoginController.showLogin(nameTF.getScene(), Integer.toString(admin.getId()));
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        LoginController.showLogin(nameTF.getScene(), "");
    }
}
