package mainpackage.telemedicineapp.Tasfia.Accountant;

import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class ViewPaymentHistoryController {

    @FXML
    private TextField searchTF;
    @FXML
    private TableView<Bill> billsTV;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        Screens.addColumn(billsTV, "Paid on", 95, Bill::getPaidDate);
        Screens.addColumn(billsTV, "Patient ID", 80, Bill::getPatientId);
        Screens.addColumn(billsTV, "Patient", 110, Bill::getPatientName);
        Screens.addColumn(billsTV, "Amount", 75, Bill::getAmount);
        Screens.addColumn(billsTV, "Method", 110, Bill::getMethod);
        Screens.addColumn(billsTV, "Status", 125, Bill::getStatus);
        billsTV.setPlaceholder(new Label("No payments found"));
        searchTF.textProperty().addListener((obs, oldValue, newValue) -> showPayments());
        showPayments();
    }

    private void showPayments() {
        String search = searchTF.getText().trim().toLowerCase();
        List<Bill> paid = Bills.all().stream()
                .filter(b -> b.getPaidDate() != null)
                .filter(b -> b.getPatientName().toLowerCase().contains(search) || Integer.toString(b.getPatientId()).contains(search)).toList();
        billsTV.setItems(FXCollections.observableArrayList(paid));
        messageLabel.setText("Total records: " + paid.size());
    }
}
