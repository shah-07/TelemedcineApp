package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.SahParan.Doctor.Prescription;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class CompletedConsultationController {

    @FXML
    private TableView<Prescription> consultationsTV;
    @FXML
    private ComboBox<Integer> ratingCB;
    @FXML
    private Label messageLabel;

    private ObservableList<Prescription> prescriptions;

    @FXML
    public void initialize() {
        Screens.addColumn(consultationsTV, "Date", 90, Prescription::getDate);
        Screens.addColumn(consultationsTV, "Doctor", 130, Prescription::getDoctorName);
        Screens.addColumn(consultationsTV, "Diagnosis", 110, Prescription::getDiagnosis);
        Screens.addColumn(consultationsTV, "Medicines", 120, p -> String.join(", ", p.getMedicines()));
        Screens.addColumn(consultationsTV, "Notes", 95, Prescription::getNotes);
        Screens.addColumn(consultationsTV, "Rating", 55, p -> p.getRating() == 0 ? "" : p.getRating());
        consultationsTV.setPlaceholder(new Label("You have no prescriptions yet"));
        ratingCB.getItems().addAll(1, 2, 3, 4, 5);

        Integer patientId = Session.getPatient().getId();
        prescriptions = GenericFileManager.readAll(Prescription.class, "Prescription.bin");
        consultationsTV.setItems(prescriptions.filtered(p -> p.isPrescribed() && patientId.equals(p.getPatientId())));
    }

    @FXML
    public void rateButtonOA(ActionEvent actionEvent) {
        Prescription selected = consultationsTV.getSelectionModel().getSelectedItem();
        if (selected == null || ratingCB.getValue() == null) {
            messageLabel.setText("Please select a visit and a rating");
            return;
        }
        selected.setRating(ratingCB.getValue());
        GenericFileManager.writeAll(prescriptions, "Prescription.bin");
        consultationsTV.refresh();
        messageLabel.setText("Thank you for your rating");
    }
}
