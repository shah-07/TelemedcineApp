package Tasfia;

import mainpackage.telemedicineapp.telemedicineapp.Permissions;
import Ashik.AccessControlSettingsView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import mainpackage.telemedicineapp.telemedicineapp.LoginController;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import mainpackage.telemedicineapp.telemedicineapp.Session;

import java.io.IOException;

public class AccountantDashBoardController {

    @FXML
    private Label nameLabel;
    @FXML
    private Label welcomeLabel;

    @FXML
    public void initialize() {
        welcomeLabel.setText("Welcome!");
        nameLabel.setText(Session.getUser().getName());
    }

    @FXML
    public void paymentButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/trackPendingPayment.fxml", "Pending Payments");
    }

    @FXML
    public void payemtHistoryButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/viewPaymentHistory.fxml", "Payment History");
    }

    @FXML
    public void feeManagerButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/doctorFeeStructure.fxml", "Doctor Fee Manager");
    }

    @FXML
    public void generateInvoiceButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/generateInvoice.fxml", "Generate Invoice");
    }

    @FXML
    public void refundRequestButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/verifyRefundRequest.fxml", "Refund Requests");
    }

    @FXML
    public void transactionDataButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/exportTransactionData.fxml", "Transaction Data");
    }

    @FXML
    public void doctorPayoutButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.open("/Tasfia/doctorPayout.fxml", "Doctor Payout");
    }

    @FXML
    public void generateReportButtonOnAction(ActionEvent actionEvent) throws IOException {
        if (!Permissions.check(AccessControlSettingsView::isCanViewReport)) return;
        Screens.open("/Tasfia/crateBasicFinancialReport.fxml", "Financial Report");
    }

    @FXML
    public void logOutButtonOnAction(ActionEvent actionEvent) throws IOException {
        LoginController.showLogin(welcomeLabel.getScene(), "");
    }
}
