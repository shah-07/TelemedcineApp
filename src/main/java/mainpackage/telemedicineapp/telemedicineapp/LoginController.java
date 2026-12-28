package mainpackage.telemedicineapp.telemedicineapp;

import mainpackage.telemedicineapp.Ashik.CEO.CEODashboard;
import mainpackage.telemedicineapp.Ashik.ITAdmin.ItAdminDashboard;
import mainpackage.telemedicineapp.Imtia.Patient.Patient;
import mainpackage.telemedicineapp.Imtia.Pharmacist.Pharmacist;
import mainpackage.telemedicineapp.SahParan.Doctor.Doctor;
import mainpackage.telemedicineapp.SahParan.Doctor.DoctorDashBoardController;
import mainpackage.telemedicineapp.SahParan.LabTechnician.LabTechnician;
import mainpackage.telemedicineapp.SahParan.LabTechnician.LabTechnicianDashboardController;
import mainpackage.telemedicineapp.Tasfia.Accountant.Accountant;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class LoginController
{
    @javafx.fxml.FXML
    private TextField userIdTF;
    @javafx.fxml.FXML
    private Label successMessageLabel;
    @javafx.fxml.FXML
    private Label errorMessageLabel;
    @javafx.fxml.FXML
    private AnchorPane loginAnchor;
    @javafx.fxml.FXML
    private PasswordField passwordPF;
    @javafx.fxml.FXML
    private Button setUpAdminButton;

    @javafx.fxml.FXML
    public void initialize() {
        setUpAdminButton.setVisible(Accounts.needsFirstAdmin());
    }

    @javafx.fxml.FXML
    public void loginButtonOA(ActionEvent actionEvent) {
        successMessageLabel.setText("");
        errorMessageLabel.setText("");
        String idText = userIdTF.getText().trim();
        User user = idText.matches("[0-9]{3,6}") ? Accounts.logIn(Integer.parseInt(idText), passwordPF.getText()) : null;
        if (user == null) {
            errorMessageLabel.setText("User ID and Password Doesn't match");
            return;
        }
        if (user.isTurnedOff()) {
            errorMessageLabel.setText("This account is turned off");
            return;
        }

        try {
            if (user.mustChangePassword()) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainpackage/telemedicineapp/telemedicineapp/changePasswordView.fxml"));
                Parent root = loader.load();
                ChangePasswordController nextController = loader.getController();
                nextController.setUserId(user.getId());
                showInWindow(loginAnchor.getScene(), root);
                return;
            }
            Session.logIn(user);
            openDashboard(user);
            Logs.add("Login", "Logged in");
        } catch (Exception e) {
            Session.logOut();
            errorMessageLabel.setText("Could not open the dashboard");
            e.printStackTrace();
        }
    }

    private void openDashboard(User user) throws IOException {
        if (user instanceof Doctor doctor) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainpackage/telemedicineapp/SahParan/Doctor/doctorDashBoardView.fxml"));
            Node node = loader.load();
            DoctorDashBoardController nextController = loader.getController();
            nextController.setDoctorName(doctor.getName());
            nextController.setSpecialized(doctor.getSpecialized());
            nextController.populateFields();
            loginAnchor.getChildren().setAll(node);
        } else if (user instanceof LabTechnician technician) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainpackage/telemedicineapp/SahParan/LabTechnician/labTechnicianDashboardView.fxml"));
            Node node = loader.load();
            LabTechnicianDashboardController nextController = loader.getController();
            nextController.setTechnicianName(technician.getName());
            nextController.setTechnicianPosition(technician.getPosition());
            nextController.populateFields();
            loginAnchor.getChildren().setAll(node);
        } else if (user instanceof Patient) {
            showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Patient/PatientDashBoard.fxml")));
        } else if (user instanceof ItAdminDashboard) {
            showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Ashik/ITAdmin/itAdminDashboard.fxml")));
        } else if (user instanceof Pharmacist) {
            showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Pharmacist/PharmacistDashBoard.fxml")));
        } else if (user instanceof Accountant) {
            showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Tasfia/Accountant/accountantDashBoard.fxml")));
        } else if (user instanceof CEODashboard) {
            showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Ashik/CEO/ceoDashboard.fxml")));
        }
    }

    @javafx.fxml.FXML
    public void signUpButtonOA(ActionEvent actionEvent) throws IOException {
        showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Patient/PatientSignUp.fxml")));
    }

    @javafx.fxml.FXML
    public void guestButtonOA(ActionEvent actionEvent) throws IOException {
        showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Tasfia/GuestUser/guestUserDashboard.fxml")));
    }

    @javafx.fxml.FXML
    public void setUpAdminButtonOA(ActionEvent actionEvent) throws IOException {
        showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Ashik/ITAdmin/setUpAdminView.fxml")));
    }

    // Opens the login page. The ID is filled in after a sign-up, otherwise pass an empty text.
    public static void showLogin(Scene scene, String userId) throws IOException {
        showLogin(scene, userId, "");
    }

    public static void showLogin(Scene scene, String userId, String message) throws IOException {
        Session.logOut();
        FXMLLoader loader = new FXMLLoader(LoginController.class.getResource("/mainpackage/telemedicineapp/telemedicineapp/loginView.fxml"));
        Parent root = loader.load();
        LoginController controller = loader.getController();
        controller.userIdTF.setText(userId);
        controller.successMessageLabel.setText(message);
        showInWindow(scene, root);
    }

    // Replaces the whole page. Every page has the same size, so the window stays as it is.
    private static void showInWindow(Scene scene, Parent root) {
        scene.setRoot(root);
    }
}
