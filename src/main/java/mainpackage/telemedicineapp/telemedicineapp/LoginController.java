package mainpackage.telemedicineapp.telemedicineapp;

import Ashik.CEODashboard;
import Ashik.ItAdminDashboard;
import Imtia.Patient;
import Imtia.Pharmacist;
import Tasfia.Accountant;
import mainpackage.telemedicineapp.Doctor.Doctor;
import mainpackage.telemedicineapp.Doctor.DoctorDashBoardController;
import mainpackage.telemedicineapp.LabTechnician.LabTechnician;
import mainpackage.telemedicineapp.LabTechnician.LabTechnicianDashboardController;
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
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainpackage.telemedicineapp/changePasswordView.fxml"));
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
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainpackage/telemedicineapp/Doctor/doctorDashBoardView.fxml"));
            Node node = loader.load();
            DoctorDashBoardController nextController = loader.getController();
            nextController.setDoctorName(doctor.getName());
            nextController.setSpecialized(doctor.getSpecialized());
            nextController.populateFields();
            loginAnchor.getChildren().setAll(node);
        } else if (user instanceof LabTechnician technician) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainpackage/telemedicineapp/LabTechnician/labTechnicianDashboardView.fxml"));
            Node node = loader.load();
            LabTechnicianDashboardController nextController = loader.getController();
            nextController.setTechnicianName(technician.getName());
            nextController.setTechnicianPosition(technician.getPosition());
            nextController.populateFields();
            loginAnchor.getChildren().setAll(node);
        } else if (user instanceof Patient) {
            showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/Imtia/PatientDashBoard.fxml")));
        } else if (user instanceof ItAdminDashboard) {
            showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/Ashik/itAdminDashboard.fxml")));
        } else if (user instanceof Pharmacist) {
            showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/Imtia/PharmacistDashBoard.fxml")));
        } else if (user instanceof Accountant) {
            showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/Tasfia/accountantDashBoard.fxml")));
        } else if (user instanceof CEODashboard) {
            showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/Ashik/ceoDashboard.fxml")));
        }
    }

    @javafx.fxml.FXML
    public void signUpButtonOA(ActionEvent actionEvent) throws IOException {
        showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/Imtia/PatientSignUp.fxml")));
    }

    @javafx.fxml.FXML
    public void guestButtonOA(ActionEvent actionEvent) throws IOException {
        showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/Tasfia/guestUserDashboard.fxml")));
    }

    @javafx.fxml.FXML
    public void setUpAdminButtonOA(ActionEvent actionEvent) throws IOException {
        showInWindow(loginAnchor.getScene(), FXMLLoader.load(getClass().getResource("/Ashik/setUpAdminView.fxml")));
    }

    // Opens the login page. The ID is filled in after a sign-up, otherwise pass an empty text.
    public static void showLogin(Scene scene, String userId) throws IOException {
        showLogin(scene, userId, "");
    }

    public static void showLogin(Scene scene, String userId, String message) throws IOException {
        Session.logOut();
        FXMLLoader loader = new FXMLLoader(LoginController.class.getResource("/mainpackage.telemedicineapp/loginView.fxml"));
        Parent root = loader.load();
        LoginController controller = loader.getController();
        controller.userIdTF.setText(userId);
        controller.successMessageLabel.setText(message);
        showInWindow(scene, root);
    }

    // Replaces the whole page and resizes the window, because pages have different sizes
    private static void showInWindow(Scene scene, Parent root) {
        scene.setRoot(root);
        if (scene.getWindow() != null) {
            scene.getWindow().sizeToScene();
        }
    }
}
