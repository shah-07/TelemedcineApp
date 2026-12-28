package mainpackage.telemedicineapp.Imtia.Pharmacist;

import mainpackage.telemedicineapp.Ashik.ITAdmin.AccessControlSettingsView;
import mainpackage.telemedicineapp.telemedicineapp.LoginController;
import mainpackage.telemedicineapp.telemedicineapp.Permissions;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class PharmacistDashBoard
{

    @javafx.fxml.FXML
    private Label welcomeLabel;
    @javafx.fxml.FXML
    private AnchorPane dashBoardAnchorPane;
    @javafx.fxml.FXML
    private AnchorPane anchorPaneForPartialWindows;

    @javafx.fxml.FXML
    public void initialize() {
        welcomeLabel.setText("Welcome, " + Session.getUser().getName());
    }

    @javafx.fxml.FXML
    public void logOutButton(ActionEvent actionEvent) throws IOException {
        LoginController.showLogin(dashBoardAnchorPane.getScene(), "");
    }

    @javafx.fxml.FXML
    public void updatePriceButton(ActionEvent actionEvent) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Pharmacist/PharmacistUpdatePrice.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void contectDoctorButton(ActionEvent actionEvent) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Pharmacist/PharmacistShareUpdateToDoctor.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void deliveryOrderButton(ActionEvent actionEvent) throws IOException{
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Pharmacist/PharmacistReceiveOrder.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void updateStockButton(ActionEvent actionEvent) throws IOException{
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Pharmacist/PharmacistManageInventory.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void communicateButton(ActionEvent actionEvent) throws IOException{
        if (!Permissions.check(AccessControlSettingsView::isCanAccessPatientInformation)) return;
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Pharmacist/PharmacistCommunication.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void checkExpButton(ActionEvent actionEvent) throws IOException{
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Pharmacist/PharmacistExpMedicine.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void takeOrderButton(ActionEvent actionEvent)throws IOException {
        if (!Permissions.check(AccessControlSettingsView::isCanViewPrescription)) return;
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Pharmacist/PharmacistConfirmPrescription.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void showBillButton(ActionEvent actionEvent)throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Pharmacist/PharmacistGetPayment.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }
}