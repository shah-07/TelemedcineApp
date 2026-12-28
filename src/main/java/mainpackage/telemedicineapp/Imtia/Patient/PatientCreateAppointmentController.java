package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.SahParan.Doctor.Doctor;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.util.StringConverter;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class PatientCreateAppointmentController
{
    @javafx.fxml.FXML
    private ComboBox<Doctor> doctorCB;
    @javafx.fxml.FXML
    private DatePicker dateDP;
    @javafx.fxml.FXML
    private ComboBox<LocalTime> timeCB;
    @javafx.fxml.FXML
    private TextField reasonTF;
    @javafx.fxml.FXML
    private Label successMessageLabel;
    @javafx.fxml.FXML
    private Label errorMessageLabel;

    @javafx.fxml.FXML
    public void initialize() {
        doctorCB.setConverter(new StringConverter<>() {
            @Override
            public String toString(Doctor doctor) {
                return doctor == null ? "" : doctor.getName() + " - " + doctor.getSpecialized();
            }

            @Override
            public Doctor fromString(String text) {
                return null; // the list is not editable
            }
        });
        doctorCB.setItems(GenericFileManager.readAll(Doctor.class, "Doctor.bin").filtered(doctor -> !doctor.isTurnedOff()));
        doctorCB.valueProperty().addListener((obs, oldValue, newValue) -> showFreeTimes());
        dateDP.valueProperty().addListener((obs, oldValue, newValue) -> showFreeTimes());
    }

    private void showFreeTimes() {
        successMessageLabel.setText("");
        errorMessageLabel.setText("");
        timeCB.setValue(null);
        timeCB.getItems().clear();
        if (doctorCB.getValue() == null || dateDP.getValue() == null) return;

        timeCB.setItems(FXCollections.observableArrayList(Bookings.freeTimes(
                doctorCB.getValue().getId(), Session.getPatient().getId(), dateDP.getValue(), LocalDateTime.now())));
        if (timeCB.getItems().isEmpty()) {
            errorMessageLabel.setText("No free times on that day. Please choose another.");
        }
    }

    @javafx.fxml.FXML
    public void bookAppointmentOA(ActionEvent actionEvent) {
        successMessageLabel.setText("");
        errorMessageLabel.setText("");
        if (doctorCB.getValue() == null || dateDP.getValue() == null || timeCB.getValue() == null || reasonTF.getText().isBlank()) {
            errorMessageLabel.setText("Please choose a doctor, date and time, and enter a reason");
            return;
        }

        try {
            Appointment a = Bookings.book(Session.getPatient(), doctorCB.getValue(), dateDP.getValue(), timeCB.getValue(),
                    reasonTF.getText().trim(), LocalDateTime.now());
            showFreeTimes();
            reasonTF.clear();
            errorMessageLabel.setText("");
            successMessageLabel.setText("Booked with " + a.getDoctorName() + " on " + a.getAppointmentDate() + " at " + a.getAppointmentTime());
        } catch (IllegalStateException e) {
            showFreeTimes();
            errorMessageLabel.setText(e.getMessage());
        }
    }
}
