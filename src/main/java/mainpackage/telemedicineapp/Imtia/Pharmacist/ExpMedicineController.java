package mainpackage.telemedicineapp.Imtia.Pharmacist;

import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;

public class ExpMedicineController {

    @FXML
    private TextField medicineNameTF;
    @FXML
    private TableView<Medicine> stockTV;

    @FXML
    public void initialize() {
        Screens.addColumn(stockTV, "Medicine", 200, Medicine::getName);
        Screens.addColumn(stockTV, "Quantity", 90, Medicine::getQuantity);
        Screens.addColumn(stockTV, "Price", 90, Medicine::getPrice);
        Screens.addColumn(stockTV, "Expires", 150, m -> m.getExpiryDate() + (m.getExpiryDate().isAfter(LocalDate.now()) ? "" : " (expired)"));
        checkExpiryOA(null);
    }

    // An empty name shows every medicine
    @FXML
    public void checkExpiryOA(ActionEvent actionEvent) {
        String name = medicineNameTF.getText().trim().toLowerCase();
        stockTV.setItems(Pharmacy.stock().filtered(m -> m.getName().toLowerCase().contains(name)));
    }
}
