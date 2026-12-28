package mainpackage.telemedicineapp.Ashik.ITAdmin;

import mainpackage.telemedicineapp.telemedicineapp.LoginController;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class ItAdminDashboardController {

    @FXML
    private Label nameLabel;
    @FXML
    private Label idLabel;
    @FXML
    private AnchorPane anchorPaneForPartialWindows;

    @FXML
    public void initialize() {
        nameLabel.setText(Session.getAdmin().getName());
        idLabel.setText("ID: " + Session.getAdmin().getId());
    }

    private void open(String fxmlFile) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Ashik/ITAdmin/" + fxmlFile));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @FXML
    public void createProfileButton(ActionEvent actionEvent) throws IOException {
        open("profileCreateForUserView.fxml");
    }

    // Passwords are reset from the same list, so both buttons open it
    @FXML
    public void accountStatusButton(ActionEvent actionEvent) throws IOException {
        open("manageUserAccountView.fxml");
    }

    @FXML
    public void faqButton(ActionEvent actionEvent) throws IOException {
        open("replyFAQ'sView.fxml");
    }

    @FXML
    public void accessControllerButton(ActionEvent actionEvent) throws IOException {
        open("accessControlSettingsView.fxml");
    }

    @FXML
    public void systemPerformanceButton(ActionEvent actionEvent) throws IOException {
        open("systemPerformanceView.fxml");
    }

    @FXML
    public void systemDataButton(ActionEvent actionEvent) throws IOException {
        open("backupAndRestoreData.fxml");
    }

    @FXML
    public void systemLogsButton(ActionEvent actionEvent) throws IOException {
        open("viewAndExportSystemLogsView.fxml");
    }

    @FXML
    public void logOutButtonOnAction(ActionEvent actionEvent) throws IOException {
        LoginController.showLogin(anchorPaneForPartialWindows.getScene(), "");
    }
}
