package mainpackage.telemedicineapp.Ashik.CEO;

import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class UserSOverviewController {

    @FXML
    private TextField doctorsTF;
    @FXML
    private TextField patientsTF;
    @FXML
    private TextField allTF;

    @FXML
    public void initialize() {
        doctorsTF.setText(String.valueOf(Accounts.active(Accounts.Role.DOCTOR).size()));
        patientsTF.setText(String.valueOf(Accounts.active(Accounts.Role.PATIENT).size()));
        allTF.setText(String.valueOf(Accounts.all().size()));
        doctorsTF.setEditable(false);
        patientsTF.setEditable(false);
        allTF.setEditable(false);
    }
}
