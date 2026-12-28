package mainpackage.telemedicineapp.telemedicineapp;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;

import java.io.IOException;

// Shown at login when the IT Admin gave out a temporary password
public class ChangePasswordController
{
    @javafx.fxml.FXML
    private PasswordField passwordPF;
    @javafx.fxml.FXML
    private PasswordField repeatPasswordPF;
    @javafx.fxml.FXML
    private Label errorMessageLabel;

    private int userId;

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @javafx.fxml.FXML
    public void saveButtonOA(ActionEvent actionEvent) throws IOException {
        errorMessageLabel.setText("");
        if (!passwordPF.getText().equals(repeatPasswordPF.getText())) {
            errorMessageLabel.setText("The two passwords are not the same");
            return;
        }
        try {
            Accounts.changePassword(userId, passwordPF.getText());
        } catch (IllegalArgumentException e) {
            errorMessageLabel.setText(e.getMessage());
            return;
        }
        LoginController.showLogin(passwordPF.getScene(), Integer.toString(userId), "Password changed. Please log in.");
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        LoginController.showLogin(passwordPF.getScene(), "");
    }
}
