package mainpackage.telemedicineapp.Imtia.Pharmacist;

import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.SahParan.Doctor.Prescription;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PharmacistConfirmPrescriptionController {

    @FXML
    private TableView<Prescription> prescriptionsTV;
    @FXML
    private Label messageLabel;

    private ObservableList<Prescription> prescriptions;

    @FXML
    public void initialize() {
        Screens.addColumn(prescriptionsTV, "Date", 95, Prescription::getDate);
        Screens.addColumn(prescriptionsTV, "Patient", 125, Prescription::getName);
        Screens.addColumn(prescriptionsTV, "Doctor", 130, Prescription::getDoctorName);
        Screens.addColumn(prescriptionsTV, "Medicines", 180, p -> String.join(", ", p.getMedicines()));
        prescriptionsTV.setPlaceholder(new Label("No prescriptions are waiting"));
        showPrescriptions();
    }

    private void showPrescriptions() {
        prescriptions = GenericFileManager.readAll(Prescription.class, "Prescription.bin");
        prescriptionsTV.setItems(prescriptions.filtered(p -> p.isPrescribed() && !p.isDispensed()));
    }

    @FXML
    public void confirmButtonOA(ActionEvent actionEvent) {
        Prescription selected = prescriptionsTV.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("Please select a prescription");
            return;
        }
        selected.setDispensed(true);
        GenericFileManager.writeAll(prescriptions, "Prescription.bin");
        messageLabel.setText("Medicines given to " + selected.getName());
        showPrescriptions();
    }
}
