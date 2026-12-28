package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.Tasfia.Accountant.Bill;
import mainpackage.telemedicineapp.Tasfia.Accountant.Bills;
import mainpackage.telemedicineapp.telemedicineapp.Logs;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PatientPayBillController {

    @FXML
    private TableView<Bill> billsTV;
    @FXML
    private ComboBox<String> paymentMethodCB;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        Screens.addColumn(billsTV, "Date", 95, Bill::getDate);
        Screens.addColumn(billsTV, "Bill", 270, Bill::getDescription);
        Screens.addColumn(billsTV, "Amount", 90, Bill::getAmount);
        Screens.addColumn(billsTV, "Status", 130, Bill::getStatus);
        billsTV.setPlaceholder(new Label("You have no bills"));
        paymentMethodCB.getItems().addAll("Cash", "Card", "Mobile Banking");
        showBills();
    }

    private void showBills() {
        int patientId = Session.getPatient().getId();
        billsTV.setItems(FXCollections.observableArrayList(Bills.all().stream().filter(b -> b.getPatientId() == patientId).toList()));
    }

    @FXML
    public void payButtonOA(ActionEvent actionEvent) {
        Bill bill = billsTV.getSelectionModel().getSelectedItem();
        if (bill == null || paymentMethodCB.getValue() == null) {
            messageLabel.setText("Please select a bill and a payment method");
        } else if (Bills.pay(bill.getId(), paymentMethodCB.getValue())) {
            Logs.add("Payment", "Paid " + bill.getAmount() + " for " + bill.getDescription());
            messageLabel.setText("Paid " + bill.getAmount() + " with " + paymentMethodCB.getValue());
            showBills();
        } else {
            messageLabel.setText("Only pending bills can be paid");
        }
    }

    @FXML
    public void refundButtonOA(ActionEvent actionEvent) {
        Bill bill = billsTV.getSelectionModel().getSelectedItem();
        if (bill == null || !bill.getStatus().equals(Bill.PAID)) {
            messageLabel.setText("Please select a paid bill");
            return;
        }
        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("Why do you want a refund?");
        String reason = dialog.showAndWait().orElse("");
        if (reason.isBlank()) return;
        Bills.requestRefund(bill.getId(), reason);
        messageLabel.setText("Refund requested. The accountant will check it.");
        showBills();
    }
}
