package mainpackage.telemedicineapp.Imtia.Pharmacist;

import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;

public class PharmacistUpdatePriceController {

    @FXML
    private ComboBox<String> medicineCB;
    @FXML
    private TextField priceTF;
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
        for (Medicine medicine : stockTV.getItems()) {
            medicineCB.getItems().add(medicine.getName());
        }
    }

    @FXML
    public void saveOA(ActionEvent actionEvent) {
        if (medicineCB.getValue() == null || !priceTF.getText().matches("[0-9]{1,6}([.][0-9]{1,2})?")) {
            messageLabel.setText("Please choose a medicine and enter the price as a number");
            return;
        }
        Pharmacy.updatePrice(medicineCB.getValue(), Double.parseDouble(priceTF.getText()));
        messageLabel.setText(medicineCB.getValue() + " now costs " + priceTF.getText());
        stockTV.setItems(Pharmacy.stock());
    }
}
