package mainpackage.telemedicineapp.Ashik.CEO;

import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.SahParan.Doctor.Prescription;
import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import mainpackage.telemedicineapp.telemedicineapp.User;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class DoctorSPerformanceController {

    @FXML
    private DatePicker fromDP;
    @FXML
    private DatePicker toDP;
    @FXML
    private TableView<DoctorPerformance> doctorsTV;

    @FXML
    public void initialize() {
        Screens.addColumn(doctorsTV, "Doctor", 220, DoctorPerformance::getDoctorName);
        Screens.addColumn(doctorsTV, "Avg. Rating", 110, d -> d.getFeedbackCount() == 0 ? "-" : String.format("%.1f", d.getAvgRating()));
        Screens.addColumn(doctorsTV, "Ratings", 110, DoctorPerformance::getFeedbackCount);
        Screens.addColumn(doctorsTV, "Visits", 110, DoctorPerformance::getConsultationCount);
        fromDP.valueProperty().addListener((obs, oldDate, newDate) -> showDoctors());
        toDP.valueProperty().addListener((obs, oldDate, newDate) -> showDoctors());
        showDoctors();
    }

    // Counts visits and patient ratings. Empty dates mean any date.
    private void showDoctors() {
        List<Prescription> visits = GenericFileManager.readAll(Prescription.class, "Prescription.bin").stream()
                .filter(p -> fromDP.getValue() == null || !p.getDate().isBefore(fromDP.getValue()))
                .filter(p -> toDP.getValue() == null || !p.getDate().isAfter(toDP.getValue())).toList();
        doctorsTV.getItems().clear();
        for (User doctor : Accounts.active(Accounts.Role.DOCTOR)) {
            List<Prescription> own = visits.stream().filter(p -> p.getDoctorId() != null && p.getDoctorId() == doctor.getId()).toList();
            List<Prescription> rated = own.stream().filter(p -> p.getRating() > 0).toList();
            double average = rated.stream().mapToInt(Prescription::getRating).average().orElse(0);
            doctorsTV.getItems().add(new DoctorPerformance(doctor.getName(), average, rated.size(), own.size()));
        }
    }
}
