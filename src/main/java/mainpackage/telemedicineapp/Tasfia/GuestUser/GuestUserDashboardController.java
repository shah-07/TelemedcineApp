package mainpackage.telemedicineapp.Tasfia.GuestUser;

import mainpackage.telemedicineapp.Ashik.ITAdmin.AccessControlSettingsView;
import mainpackage.telemedicineapp.telemedicineapp.LoginController;
import mainpackage.telemedicineapp.telemedicineapp.Permissions;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class GuestUserDashboardController {

    @FXML
    private Label welcomeLabel;
    @FXML
    private AnchorPane anchorPaneForPartialWindows;

    @FXML
    public void initialize() {
        welcomeLabel.setText("Welcome, Guest!");
    }

    @FXML
    public void shareThisAppButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/GuestUser/shareAppLink.fxml");
    }

    @FXML
    public void symptomsCheckButtonOnAction(ActionEvent actionEvent) throws IOException {
        if (!Permissions.check(AccessControlSettingsView::isCanUseSymptomChecker)) return;
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/GuestUser/useSymptomsChecker.fxml");
    }

    @FXML
    public void searchDoctorButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/GuestUser/searchDoctor.fxml");
    }

    @FXML
    public void faqButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Imtia/Patient/PatientFAQ.fxml");
    }

    @FXML
    public void consultationFeesButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/GuestUser/checkConsultationFees.fxml");
    }

    @FXML
    public void privacyPolicyButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/GuestUser/getPrivacyInfo.fxml");
    }

    @FXML
    public void servicesButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/GuestUser/exploreServices.fxml");
    }

    @FXML
    public void doctorListButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/GuestUser/viewDoctorList.fxml");
    }

    @FXML
    public void healthArticlesButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/GuestUser/viewHealthArticle.fxml");
    }

    @FXML
    public void backToLoginButtonOnAction(ActionEvent actionEvent) throws IOException {
        LoginController.showLogin(anchorPaneForPartialWindows.getScene(), "");
    }
}
