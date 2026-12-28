package mainpackage.telemedicineapp.Imtia.Pharmacist;

import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PharmacistReceiveOrderController {

    @FXML
    private TableView<MedicineOrder> ordersTV;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        Screens.addColumn(ordersTV, "Date", 90, MedicineOrder::getDate);
        Screens.addColumn(ordersTV, "Patient", 100, MedicineOrder::getPatientName);
        Screens.addColumn(ordersTV, "Medicine", 120, o -> o.getQuantity() + " x " + o.getMedicine());
        Screens.addColumn(ordersTV, "Address", 125, MedicineOrder::getAddress);
        Screens.addColumn(ordersTV, "Phone", 105, MedicineOrder::getPhone);
        ordersTV.setPlaceholder(new Label("No orders are waiting"));
        showOrders();
    }

    private void showOrders() {
        ordersTV.setItems(Pharmacy.orders().filtered(o -> o.getStatus().equals("Ordered")));
    }

    @FXML
    public void deliverButtonOA(ActionEvent actionEvent) {
        MedicineOrder order = ordersTV.getSelectionModel().getSelectedItem();
        if (order == null) {
            messageLabel.setText("Please select an order");
            return;
        }
        Pharmacy.markDelivered(order.getId());
        messageLabel.setText("Delivered to " + order.getPatientName());
        showOrders();
    }
}
