package mainpackage.telemedicineapp.Tasfia.Accountant;

import mainpackage.telemedicineapp.telemedicineapp.Logs;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class VerifyRefundRequestController {

    @FXML
    private TableView<Bill> billsTV;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        Screens.addColumn(billsTV, "Date", 95, Bill::getDate);
        Screens.addColumn(billsTV, "Patient", 130, Bill::getPatientName);
        Screens.addColumn(billsTV, "Bill", 200, Bill::getDescription);
        Screens.addColumn(billsTV, "Amount", 75, Bill::getAmount);
        Screens.addColumn(billsTV, "Reason", 105, Bill::getReason);
        billsTV.setPlaceholder(new Label("No refund requests"));
        showRequests();
    }

    private void showRequests() {
        billsTV.setItems(FXCollections.observableArrayList(Bills.all().stream().filter(b -> b.getStatus().equals(Bill.REFUND_REQUESTED)).toList()));
    }

    private void decide(boolean approve) {
        Bill bill = billsTV.getSelectionModel().getSelectedItem();
        if (bill == null) {
            messageLabel.setText("Please select a request");
            return;
        }
        Bills.decideRefund(bill.getId(), approve);
        String result = "Refund " + (approve ? "approved" : "rejected") + " for " + bill.getPatientName();
        Logs.add("Payment", result);
        messageLabel.setText(result);
        showRequests();
    }

    @FXML
    public void approveButtonOnAction(ActionEvent actionEvent) {
        decide(true);
    }

    @FXML
    public void rejectButtonOnAction(ActionEvent actionEvent) {
        decide(false);
    }
}
