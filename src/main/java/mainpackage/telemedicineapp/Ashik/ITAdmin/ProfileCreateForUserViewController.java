package mainpackage.telemedicineapp.Ashik.ITAdmin;

import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Logs;
import mainpackage.telemedicineapp.telemedicineapp.Accounts.Role;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ProfileCreateForUserViewController {

    @FXML
    private ComboBox<Role> roleComboBox;
    @FXML
    private TextField nameTextField;
    @FXML
    private DatePicker dateOfBirthDP;
    @FXML
    private Label detailLabel;
    @FXML
    private TextField detailTextField;
    @FXML
    private Label successMessageLabel;
    @FXML
    private Label errorMessageLabel;

    @FXML
    public void initialize() {
        roleComboBox.getItems().addAll(Role.DOCTOR, Role.LAB_TECHNICIAN, Role.PHARMACIST, Role.ACCOUNTANT, Role.CEO, Role.IT_ADMIN);
        roleComboBox.valueProperty().addListener((obs, oldValue, newValue) ->
                detailLabel.setText(newValue == Role.DOCTOR ? "Specialization:" : "Position:"));
    }

    @FXML
    public void createProfileButtonOnAction(ActionEvent actionEvent) {
        successMessageLabel.setText("");
        errorMessageLabel.setText("");
        Accounts.NewPassword account;
        try {
            account = Accounts.create(roleComboBox.getValue(), nameTextField.getText(), dateOfBirthDP.getValue(), detailTextField.getText());
        } catch (IllegalArgumentException | IllegalStateException e) {
            errorMessageLabel.setText(e.getMessage());
            return;
        }

        Logs.add("Account", "Account " + account.id() + " created");
        showNewPassword("Account created for " + nameTextField.getText().trim(), account);
        successMessageLabel.setText("Account " + account.id() + " created for " + nameTextField.getText().trim());
        nameTextField.clear();
        dateOfBirthDP.setValue(null);
        detailTextField.clear();
    }

    // The temporary password is shown only here. It is in a text field so it can be copied.
    static void showNewPassword(String header, Accounts.NewPassword account) {
        TextField passwordTextField = new TextField(account.password());
        passwordTextField.setEditable(false);
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "ID: " + account.id()
                + "\nGive this person their ID and the temporary password below. It is not shown again. They choose their own at the next login.");
        alert.setHeaderText(header);
        alert.getDialogPane().setExpandableContent(passwordTextField);
        alert.getDialogPane().setExpanded(true);
        alert.showAndWait();
    }
}
