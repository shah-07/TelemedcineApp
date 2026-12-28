package mainpackage.telemedicineapp.Imtia.Patient;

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


public class PatientDashBoardController
{
    @javafx.fxml.FXML
    private Label idL;
    @javafx.fxml.FXML
    private Label nameL;
    @javafx.fxml.FXML
    private AnchorPane dashBoardAnchorPane;
    @javafx.fxml.FXML
    private AnchorPane anchorPaneForPartialWindows;

    @javafx.fxml.FXML
    public void initialize() {
        nameL.setText(Session.getPatient().getName());
        idL.setText("ID: " + Session.getPatient().getId());
    }

    @javafx.fxml.FXML
    public void myAppointmentsButtonOA(ActionEvent actionEvent) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Patient/PatientAppointments.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void messagesButtonOA(ActionEvent actionEvent) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Patient/Messages.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void logOutButtonOA(ActionEvent actionEvent) throws IOException {
        LoginController.showLogin(dashBoardAnchorPane.getScene(), "");
    }

    @javafx.fxml.FXML
    public void bookTextButtonOA(ActionEvent actionEvent) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Patient/PatientBookTest.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void getLatestButtonOA(ActionEvent actionEvent) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Patient/PatientHealthCampaignInfo.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void completedConsultationButtonOA(ActionEvent actionEvent) throws IOException {
        if (!Permissions.check(AccessControlSettingsView::isCanViewPrescription)) return;
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Patient/CompletedConsultation.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void consultNowButtonOA(ActionEvent actionEvent) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Patient/ConsultNow.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void orderMedicineButtonOA(ActionEvent actionEvent) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Patient/PatientOrderMedicine.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void viewDoctorButtonOA(ActionEvent actionEvent) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Patient/PatientCreateAppointment .fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void faqButtonOA(ActionEvent actionEvent) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Patient/PatientFAQ.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void paymentButtonOA(ActionEvent actionEvent) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Patient/PatientPayBill.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }
}