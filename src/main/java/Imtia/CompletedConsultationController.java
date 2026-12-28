package Imtia;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import mainpackage.telemedicineapp.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.Doctor.Prescription;
import mainpackage.telemedicineapp.telemedicineapp.Session;

import java.time.LocalDate;

public class CompletedConsultationController
{
    @javafx.fxml.FXML
    private TableView<Prescription> viewPrescriptionTV;
    @javafx.fxml.FXML
    private TableColumn<Prescription, LocalDate> dateTC;
    @javafx.fxml.FXML
    private TableColumn<Prescription, String> doctorTC;
    @javafx.fxml.FXML
    private TableColumn<Prescription, String> diagnosisTC;
    @javafx.fxml.FXML
    private TableColumn<Prescription, String> medicinesTC;
    @javafx.fxml.FXML
    private TableColumn<Prescription, String> notesTC;

    @javafx.fxml.FXML
    public void initialize() {
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));
        doctorTC.setCellValueFactory(new PropertyValueFactory<>("doctorName"));
        diagnosisTC.setCellValueFactory(new PropertyValueFactory<>("diagnosis"));
        medicinesTC.setCellValueFactory(cell -> new SimpleStringProperty(String.join(", ", cell.getValue().getMedicines())));
        notesTC.setCellValueFactory(new PropertyValueFactory<>("notes"));
        viewPrescriptionTV.setPlaceholder(new Label("You have no prescriptions yet"));

        Integer patientId = Session.getPatient().getId();
        for (Prescription p : GenericFileManager.readAll(Prescription.class, "Prescription.bin")) {
            if (p.isPrescribed() && patientId.equals(p.getPatientId())) {
                viewPrescriptionTV.getItems().add(p);
            }
        }
    }
}
