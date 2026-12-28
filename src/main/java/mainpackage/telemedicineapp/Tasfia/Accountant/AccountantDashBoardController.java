package mainpackage.telemedicineapp.Tasfia.Accountant;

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

public class AccountantDashBoardController {

    @FXML
    private Label nameLabel;
    @FXML
    private Label welcomeLabel;
    @FXML
    private AnchorPane anchorPaneForPartialWindows;

    @FXML
    public void initialize() {
        welcomeLabel.setText("Welcome!");
        nameLabel.setText(Session.getUser().getName());
    }

    @FXML
    public void paymentButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/Accountant/trackPendingPayment.fxml");
    }

    @FXML
    public void payemtHistoryButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/Accountant/viewPaymentHistory.fxml");
    }

    @FXML
    public void feeManagerButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/Accountant/doctorFeeStructure.fxml");
    }

    @FXML
    public void generateInvoiceButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/Accountant/generateInvoice.fxml");
    }

    @FXML
    public void refundRequestButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/Accountant/verifyRefundRequest.fxml");
    }

    @FXML
    public void transactionDataButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/Accountant/exportTransactionData.fxml");
    }

    @FXML
    public void doctorPayoutButtonOnAction(ActionEvent actionEvent) throws IOException {
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/Accountant/doctorPayout.fxml");
    }

    @FXML
    public void generateReportButtonOnAction(ActionEvent actionEvent) throws IOException {
        if (!Permissions.check(AccessControlSettingsView::isCanViewReport)) return;
        Screens.show(anchorPaneForPartialWindows, "/mainpackage/telemedicineapp/Tasfia/Accountant/crateBasicFinancialReport.fxml");
    }

    @FXML
    public void logOutButtonOnAction(ActionEvent actionEvent) throws IOException {
        LoginController.showLogin(anchorPaneForPartialWindows.getScene(), "");
    }
}
