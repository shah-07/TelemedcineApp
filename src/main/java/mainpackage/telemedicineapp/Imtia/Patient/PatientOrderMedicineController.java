package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.Imtia.Pharmacist.Medicine;
import mainpackage.telemedicineapp.Imtia.Pharmacist.MedicineOrder;
import mainpackage.telemedicineapp.Imtia.Pharmacist.Pharmacy;
import mainpackage.telemedicineapp.Tasfia.Accountant.Bill;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PatientOrderMedicineController {

    @FXML
    private ComboBox<String> medicineCB;
    @FXML
    private TextField quantityTF;
    @FXML
    private TextField addressTF;
    @FXML
    private TextField phoneTF;
    @FXML
    private TableView<MedicineOrder> ordersTV;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        for (Medicine medicine : Pharmacy.available()) {
            medicineCB.getItems().add(medicine.getName());
        }
        Screens.addColumn(ordersTV, "Date", 100, MedicineOrder::getDate);
        Screens.addColumn(ordersTV, "Medicine", 220, MedicineOrder::getMedicine);
        Screens.addColumn(ordersTV, "Quantity", 100, MedicineOrder::getQuantity);
        Screens.addColumn(ordersTV, "Status", 150, MedicineOrder::getStatus);
        ordersTV.setPlaceholder(new Label("You have no orders yet"));
        showOrders();
    }

    private void showOrders() {
        int patientId = Session.getPatient().getId();
        ordersTV.setItems(Pharmacy.orders().filtered(o -> o.getPatientId() == patientId));
    }

    @FXML
    public void orderButtonOA(ActionEvent actionEvent) {
        if (medicineCB.getValue() == null || addressTF.getText().isBlank() || !quantityTF.getText().matches("[0-9]{1,4}") || !phoneTF.getText().matches("[0-9+ -]{6,}")) {
            messageLabel.setText("Please fill in all the fields. Quantity and phone need digits.");
            return;
        }
        try {
            Bill bill = Pharmacy.order(Session.getPatient(), medicineCB.getValue(), Integer.parseInt(quantityTF.getText()), addressTF.getText(), phoneTF.getText());
            messageLabel.setText("Ordered. The bill of " + bill.getAmount() + " is under Payment.");
            quantityTF.clear();
            showOrders();
        } catch (IllegalArgumentException e) {
            messageLabel.setText(e.getMessage());
        }
    }
}
