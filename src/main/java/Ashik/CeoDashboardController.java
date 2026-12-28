package Ashik;

import mainpackage.telemedicineapp.telemedicineapp.Permissions;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import mainpackage.telemedicineapp.telemedicineapp.LoginController;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import mainpackage.telemedicineapp.telemedicineapp.Session;

import java.io.IOException;

public class CeoDashboardController {

    @FXML
    private TextField nameTextField;
    @FXML
    private Label welcomeLabel;

    @FXML
    public void initialize() {
        welcomeLabel.setText("WELCOME CEO");
        nameTextField.setText(Session.getUser().getName());
        nameTextField.setEditable(false);
    }

    @FXML
    public void appointmentStatisticButton(ActionEvent actionEvent) throws IOException {
        Screens.open("/Ashik/appointmentStatisticsView.fxml", "Appointment Statistics");
    }

    @FXML
    public void activeUserButton(ActionEvent actionEvent) throws IOException {
        Screens.open("/Ashik/usersOverview.fxml", "Active Users");
    }

    @FXML
    public void revenueButton(ActionEvent actionEvent) throws IOException {
        if (!Permissions.check(AccessControlSettingsView::isCanViewReport)) return;
        Screens.open("/Ashik/revenueGenerated.fxml", "Revenue");
    }

    @FXML
    public void doctorPerfomanceButton(ActionEvent actionEvent) throws IOException {
        Screens.open("/Ashik/doctor'sPerformance.fxml", "Doctors' Performance");
    }

    @FXML
    public void systemandMajorIssuesButton(ActionEvent actionEvent) throws IOException {
        Screens.open("/Ashik/trackSystemUptimeAndMajorIssues.fxml", "System and Major Issues");
    }

    @FXML
    public void growthTrendButton(ActionEvent actionEvent) throws IOException {
        Screens.open("/Ashik/userGrowthTrends.fxml", "User Growth Trends");
    }

    @FXML
    public void alertAndComplaintButton(ActionEvent actionEvent) throws IOException {
        Screens.open("/Ashik/criticalAlert.fxml", "Alerts and Complaints");
    }

    @FXML
    public void auditButton(ActionEvent actionEvent) throws IOException {
        Screens.open("/Ashik/auditLogs.fxml", "Audit Logs");
    }

    @FXML
    public void logOutButtonOnAction(ActionEvent actionEvent) throws IOException {
        LoginController.showLogin(welcomeLabel.getScene(), "");
    }
}
