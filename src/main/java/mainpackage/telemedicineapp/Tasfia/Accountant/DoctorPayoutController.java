package mainpackage.telemedicineapp.Tasfia.Accountant;

import mainpackage.telemedicineapp.telemedicineapp.Logs;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class DoctorPayoutController {

    @FXML
    private TextField nameTF;
    @FXML
    private TableView<Bill> billsTV;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        Screens.addColumn(billsTV, "Doctor", 170, Bill::getDoctorName);
        Screens.addColumn(billsTV, "Patient", 130, Bill::getPatientName);
        Screens.addColumn(billsTV, "Amount", 90, Bill::getAmount);
        Screens.addColumn(billsTV, "Status", 90, Bill::getPayoutStatus);
        Screens.addColumn(billsTV, "Paid out on", 115, Bill::getPaidOutDate);
        billsTV.setPlaceholder(new Label("No paid visits yet"));
        nameTF.textProperty().addListener((obs, oldValue, newValue) -> showPayouts());
        showPayouts();
    }

    // A doctor is paid for a visit after the patient has paid for it
    private void showPayouts() {
        String name = nameTF.getText().trim().toLowerCase();
        billsTV.setItems(FXCollections.observableArrayList(Bills.all().stream()
                .filter(b -> b.getType().equals(Bill.CONSULTATION) && b.getStatus().equals(Bill.PAID))
                .filter(b -> b.getDoctorName().toLowerCase().contains(name)).toList()));
    }

    @FXML
    public void payButtonOnAction(ActionEvent actionEvent) {
        Bill bill = billsTV.getSelectionModel().getSelectedItem();
        if (bill == null || bill.getPaidOutDate() != null) {
            messageLabel.setText("Please select a pending payout");
            return;
        }
        Bills.payDoctor(bill.getId());
        Logs.add("Payment", "Paid " + bill.getAmount() + " to " + bill.getDoctorName());
        messageLabel.setText("Paid " + bill.getAmount() + " to " + bill.getDoctorName());
        showPayouts();
    }
}
