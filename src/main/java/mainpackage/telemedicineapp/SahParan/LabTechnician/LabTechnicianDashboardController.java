package mainpackage.telemedicineapp.SahParan.LabTechnician;

import mainpackage.telemedicineapp.Ashik.ITAdmin.AccessControlSettingsView;
import mainpackage.telemedicineapp.telemedicineapp.Permissions;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import java.io.IOException;

public class LabTechnicianDashboardController
{
    @javafx.fxml.FXML
    private ImageView doctorProfileImage;
    @javafx.fxml.FXML
    private Button dashBoardButton;
    @javafx.fxml.FXML
    private Button inventoryAndEquipmentsButton;
    @javafx.fxml.FXML
    private Button manageBookingButton;
    @javafx.fxml.FXML
    private Label haveAGreatDayLabel;
    @javafx.fxml.FXML
    private AnchorPane dashBoardAnchorPane;
    @javafx.fxml.FXML
    private AnchorPane anchorPaneForPartialWindow;
    @javafx.fxml.FXML
    private Button completedLabTestsButton;
    @javafx.fxml.FXML
    private Label welcomeLabel;
    @javafx.fxml.FXML
    private Button logOutButton;
    @javafx.fxml.FXML
    private Button labTestRequestButton;
    @javafx.fxml.FXML
    private Label technicianNameLabel;
    @javafx.fxml.FXML
    private Button generateReportButton;
    @javafx.fxml.FXML
    private Button reportIssueButton;
    @javafx.fxml.FXML
    private Label technicianPositionLabel;
    @javafx.fxml.FXML
    private Button markTestsAsSeenButton;
    @javafx.fxml.FXML
    private Button addItemButton;

    @javafx.fxml.FXML
    public void initialize() {

        setupHoverEffect(dashBoardButton);
        setupHoverEffect(labTestRequestButton);
        setupHoverEffect(manageBookingButton);
        setupHoverEffect(generateReportButton);
        setupHoverEffect(reportIssueButton);
        setupHoverEffect(completedLabTestsButton);
        setupHoverEffect(inventoryAndEquipmentsButton);
        setupHoverEffect(manageBookingButton);
        setupHoverEffect(logOutButton);
        setupHoverEffect(addItemButton);
        setupHoverEffect(markTestsAsSeenButton);

    }

    private String technicianName, technicianPosition;

    public String getTechnicianName() {
        return technicianName;
    }

    public void setTechnicianName(String technicianName) {
        this.technicianName = technicianName;
    }

    public String getTechnicianPosition() {
        return technicianPosition;
    }

    public void setTechnicianPosition(String technicianPosition) {
        this.technicianPosition = technicianPosition;
    }

    private void setupHoverEffect(Button button) {
        if (button == null) return; // in case any button wasn't properly injected

        button.setStyle("-fx-background-color: transparent; -fx-text-fill: black;");

        button.setOnMouseEntered(e ->
                button.setStyle("-fx-background-color: transparent; -fx-text-fill: grey;")
        );

        button.setOnMouseExited(e ->
                button.setStyle("-fx-background-color: transparent; -fx-text-fill: black;")
        );
    }


    public void populateFields (){
        technicianNameLabel.setText(technicianName);
        technicianPositionLabel.setText(technicianPosition);
    }

    @javafx.fxml.FXML
    public void reportIssueButtonOA(ActionEvent actionEvent) throws IOException {

        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/SahParan/LabTechnician/reportIssueView.fxml"));
        anchorPaneForPartialWindow.getChildren().setAll(node);

    }

    @javafx.fxml.FXML
    public void completedLabTestsButtonOA(ActionEvent actionEvent) throws IOException{
        if (!Permissions.check(AccessControlSettingsView::isCanViewReport)) return;

        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/SahParan/LabTechnician/completedTestsView.fxml"));
        anchorPaneForPartialWindow.getChildren().setAll(node);

    }

    @javafx.fxml.FXML
    public void generateReportButtonOA(ActionEvent actionEvent) throws IOException{
        if (!Permissions.check(AccessControlSettingsView::isCanViewReport)) return;

        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/SahParan/LabTechnician/generateReportView.fxml"));
        anchorPaneForPartialWindow.getChildren().setAll(node);

    }

    @javafx.fxml.FXML
    public void dashBoardButtonOA(ActionEvent actionEvent) {

        anchorPaneForPartialWindow.getChildren().setAll(welcomeLabel, haveAGreatDayLabel);

    }

    @javafx.fxml.FXML
    public void inventoryAndEquipmentsButtonOA(ActionEvent actionEvent) throws IOException{

        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/SahParan/LabTechnician/inventoryAndEquipmentView.fxml"));
        anchorPaneForPartialWindow.getChildren().setAll(node);

    }

    @javafx.fxml.FXML
    public void manageBookingButtonOA(ActionEvent actionEvent) throws IOException{

        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/SahParan/LabTechnician/manageBookingView.fxml"));
        anchorPaneForPartialWindow.getChildren().setAll(node);

    }


    @javafx.fxml.FXML
    public void labTestRequestButtonOA(ActionEvent actionEvent) throws IOException{
        if (!Permissions.check(AccessControlSettingsView::isCanAccessPatientInformation)) return;

        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/SahParan/LabTechnician/labTestRequestView.fxml"));
        anchorPaneForPartialWindow.getChildren().setAll(node);

    }

    @javafx.fxml.FXML
    public void logOutButtonOA(ActionEvent actionEvent) throws IOException{
        Session.logOut();

        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/telemedicineapp/loginView.fxml"));
        dashBoardAnchorPane.getChildren().setAll(node);

    }

    @javafx.fxml.FXML
    public void addItemButtonOA(ActionEvent actionEvent) throws IOException{

        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/SahParan/LabTechnician/addInventoryItemView.fxml"));
        anchorPaneForPartialWindow.getChildren().setAll(node);

    }

    @javafx.fxml.FXML
    public void markTestsAsSeenButtonOA(ActionEvent actionEvent) throws IOException{
        if (!Permissions.check(AccessControlSettingsView::isCanEditReport)) return;

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainpackage/telemedicineapp/SahParan/LabTechnician/markAsCompleteView.fxml"));
        Parent root = loader.load();
        MarkAsCompleteController nextController = loader.getController();
        nextController.setTechnicianName(technicianName);
        anchorPaneForPartialWindow.getChildren().clear();
        anchorPaneForPartialWindow.getChildren().add(root);

    }
}