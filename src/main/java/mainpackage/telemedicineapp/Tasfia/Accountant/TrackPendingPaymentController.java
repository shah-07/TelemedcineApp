package mainpackage.telemedicineapp.Tasfia.Accountant;

import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class TrackPendingPaymentController {

    @FXML
    private TextField nameTF;
    @FXML
    private ComboBox<String> statusCB;
    @FXML
    private TableView<Bill> billsTV;

    @FXML
    public void initialize() {
        Screens.addColumn(billsTV, "Date", 95, Bill::getDate);
        Screens.addColumn(billsTV, "Patient", 130, Bill::getPatientName);
        Screens.addColumn(billsTV, "Bill", 200, Bill::getDescription);
        Screens.addColumn(billsTV, "Amount", 75, Bill::getAmount);
        Screens.addColumn(billsTV, "Status", 105, Bill::getStatus);
        billsTV.setPlaceholder(new Label("No payments found"));
        statusCB.getItems().addAll("All", Bill.PENDING, Bill.PAID, Bill.REFUND_REQUESTED, Bill.REFUNDED);
        statusCB.setValue(Bill.PENDING);
        statusCB.valueProperty().addListener((obs, oldValue, newValue) -> showBills());
        nameTF.textProperty().addListener((obs, oldValue, newValue) -> showBills());
        showBills();
    }

    private void showBills() {
        String name = nameTF.getText().trim().toLowerCase();
        String status = statusCB.getValue();
        billsTV.setItems(FXCollections.observableArrayList(Bills.all().stream()
                .filter(b -> b.getPatientName().toLowerCase().contains(name))
                .filter(b -> status.equals("All") || status.equals(b.getStatus())).toList()));
    }
}
