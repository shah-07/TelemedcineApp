package mainpackage.telemedicineapp.Imtia.Pharmacist;

import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;

public class PharmacistManageInventoryController {

    @FXML
    private TextField nameTF;
    @FXML
    private TextField quantityTF;
    @FXML
    private DatePicker expiryDP;
    @FXML
    private TableView<Medicine> stockTV;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        Screens.addColumn(stockTV, "Medicine", 200, Medicine::getName);
        Screens.addColumn(stockTV, "Quantity", 90, Medicine::getQuantity);
        Screens.addColumn(stockTV, "Price", 90, Medicine::getPrice);
        Screens.addColumn(stockTV, "Expires", 150, m -> m.getExpiryDate() + (m.getExpiryDate().isAfter(LocalDate.now()) ? "" : " (expired)"));
        stockTV.setItems(Pharmacy.stock());
        // Click a medicine to change it, or type a new name to add one
        stockTV.getSelectionModel().selectedItemProperty().addListener((obs, oldMedicine, medicine) -> {
            if (medicine == null) return;
            nameTF.setText(medicine.getName());
            quantityTF.setText(Integer.toString(medicine.getQuantity()));
            expiryDP.setValue(medicine.getExpiryDate());
        });
    }

    @FXML
    public void updateOA(ActionEvent actionEvent) {
        if (nameTF.getText().isBlank() || expiryDP.getValue() == null || !quantityTF.getText().matches("[0-9]{1,6}")) {
            messageLabel.setText("Please enter a name, a quantity in digits and an expiry date");
            return;
        }
        Pharmacy.updateStock(nameTF.getText().trim(), Integer.parseInt(quantityTF.getText()), expiryDP.getValue());
        messageLabel.setText(nameTF.getText().trim() + " saved");
        stockTV.setItems(Pharmacy.stock());
    }
}
