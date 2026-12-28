package mainpackage.telemedicineapp.Imtia.Pharmacist;

import mainpackage.telemedicineapp.Imtia.Patient.Messages;
import mainpackage.telemedicineapp.Tasfia.Accountant.Bill;
import mainpackage.telemedicineapp.Tasfia.Accountant.Bills;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PharmacistGetPaymentController {

    @FXML
    private TableView<Bill> billsTV;
    @FXML
    private TextField textTF;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        Screens.addColumn(billsTV, "Date", 100, Bill::getDate);
        Screens.addColumn(billsTV, "Patient", 150, Bill::getPatientName);
        Screens.addColumn(billsTV, "Medicine", 180, Bill::getDescription);
        Screens.addColumn(billsTV, "Amount", 100, Bill::getAmount);
        billsTV.setPlaceholder(new Label("There are no pending bills"));
        billsTV.setItems(FXCollections.observableArrayList(Bills.all().stream()
                .filter(b -> b.getType().equals(Bill.MEDICINE) && b.getStatus().equals(Bill.PENDING)).toList()));
        textTF.setText("Please pay your medicine bill.");
    }

    @FXML
    public void sendOA(ActionEvent actionEvent) {
        Bill bill = billsTV.getSelectionModel().getSelectedItem();
        if (bill == null || textTF.getText().isBlank()) {
            messageLabel.setText("Please select a bill and enter a reminder");
            return;
        }
        Messages.send(bill.getPatientId(), textTF.getText());
        messageLabel.setText("Reminder sent to " + bill.getPatientName());
    }
}
