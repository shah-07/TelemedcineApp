package mainpackage.telemedicineapp.Ashik.CEO;

import mainpackage.telemedicineapp.Ashik.ITAdmin.AccessControlSettingsView;
import mainpackage.telemedicineapp.telemedicineapp.LoginController;
import mainpackage.telemedicineapp.telemedicineapp.Permissions;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class CeoDashboardController {

    @FXML
    private TextField nameTextField;
    @FXML
    private Label welcomeLabel;
    @FXML
    private AnchorPane anchorPaneForPartialWindows;

    @FXML
    public void initialize() {
        welcomeLabel.setText("WELCOME CEO");
        nameTextField.setText(Session.getUser().getName());
        nameTextField.setEditable(false);
    }

    @FXML
    public void appointmentStatisticButton(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Ashik/CEO/appointmentStatisticsView.fxml");
    }

    @FXML
    public void activeUserButton(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Ashik/CEO/usersOverview.fxml");
    }

    @FXML
    public void revenueButton(ActionEvent actionEvent) throws IOException {
        if (!Permissions.check(AccessControlSettingsView::isCanViewReport)) return;
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Ashik/CEO/revenueGenerated.fxml");
    }

    @FXML
    public void doctorPerfomanceButton(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Ashik/CEO/doctor'sPerformance.fxml");
    }

    @FXML
    public void systemandMajorIssuesButton(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Ashik/CEO/trackSystemUptimeAndMajorIssues.fxml");
    }

    @FXML
    public void growthTrendButton(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Ashik/CEO/userGrowthTrends.fxml");
    }

    @FXML
    public void alertAndComplaintButton(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Ashik/CEO/criticalAlert.fxml");
    }

    @FXML
    public void auditButton(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Ashik/CEO/auditLogs.fxml");
    }

    @FXML
    public void logOutButtonOnAction(ActionEvent actionEvent) throws IOException {
        LoginController.showLogin(anchorPaneForPartialWindows.getScene(), "");
    }
}
