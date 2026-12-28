package mainpackage.telemedicineapp.Ashik.ITAdmin;

import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Logs;
import mainpackage.telemedicineapp.telemedicineapp.Permissions;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class AccessControlSettingsViewController {

    @FXML
    private ComboBox<String> roleCB;
    @FXML
    private CheckBox viewReportCheckBox;
    @FXML
    private CheckBox editReportCheckBox;
    @FXML
    private CheckBox patientInformationCheckBox;
    @FXML
    private CheckBox viewPrescriptionCheckBox;
    @FXML
    private CheckBox symptomCheckerCheckBox;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        roleCB.getItems().add(Permissions.GUEST);
        for (Accounts.Role role : Accounts.Role.values()) {
            if (role != Accounts.Role.IT_ADMIN) roleCB.getItems().add(role.toString());
        }
        roleCB.valueProperty().addListener((obs, oldRole, role) -> {
            AccessControlSettingsView settings = Permissions.forRole(role);
            viewReportCheckBox.setSelected(settings.isCanViewReport());
            editReportCheckBox.setSelected(settings.isCanEditReport());
            patientInformationCheckBox.setSelected(settings.isCanAccessPatientInformation());
            viewPrescriptionCheckBox.setSelected(settings.isCanViewPrescription());
            symptomCheckerCheckBox.setSelected(settings.isCanUseSymptomChecker());
        });
    }

    @FXML
    public void saveChangesButtonOnAction(ActionEvent actionEvent) {
        if (roleCB.getValue() == null) {
            messageLabel.setText("Please choose a role");
            return;
        }
        Permissions.save(new AccessControlSettingsView(roleCB.getValue(), viewReportCheckBox.isSelected(), patientInformationCheckBox.isSelected(),
                symptomCheckerCheckBox.isSelected(), editReportCheckBox.isSelected(), viewPrescriptionCheckBox.isSelected()));
        Logs.add("Account", "Access of " + roleCB.getValue() + " changed");
        messageLabel.setText("Saved for " + roleCB.getValue());
    }
}
