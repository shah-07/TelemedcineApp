package Tasfia;

import mainpackage.telemedicineapp.telemedicineapp.Permissions;
import Ashik.AccessControlSettingsView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import mainpackage.telemedicineapp.telemedicineapp.LoginController;
import mainpackage.telemedicineapp.telemedicineapp.Screens;

import java.io.IOException;

public class GuestUserDashboardController {

    @FXML
    private Label welcomeLabel;

    @FXML
    public void initialize() {
        welcomeLabel.setText("Welcome, Guest!");
    }

    @FXML
    public void shareThisAppButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/shareAppLink.fxml", "Share This App");
    }

    @FXML
    public void symptomsCheckButtonOnAction(ActionEvent actionEvent) throws IOException {
        if (!Permissions.check(AccessControlSettingsView::isCanUseSymptomChecker)) return;
        Screens.open("/Tasfia/useSymptomsChecker.fxml", "Symptom Checker");
    }

    @FXML
    public void searchDoctorButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/searchDoctor.fxml", "Search Doctor");
    }

    @FXML
    public void faqButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Imtia/PatientFAQ.fxml", "FAQ");
    }

    @FXML
    public void consultationFeesButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/checkConsultationFees.fxml", "Consultation Fees");
    }

    @FXML
    public void privacyPolicyButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/getPrivacyInfo.fxml", "Privacy Policy");
    }

    @FXML
    public void servicesButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/exploreServices.fxml", "Our Services");
    }

    @FXML
    public void doctorListButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/viewDoctorList.fxml", "Doctor List");
    }

    @FXML
    public void healthArticlesButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/viewHealthArticle.fxml", "Health Articles");
    }

    @FXML
    public void backToLoginButtonOnAction(ActionEvent actionEvent) throws IOException {
        LoginController.showLogin(welcomeLabel.getScene(), "");
    }
}
