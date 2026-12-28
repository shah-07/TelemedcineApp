package mainpackage.telemedicineapp.Ashik.CEO;

import mainpackage.telemedicineapp.Imtia.Patient.Appointment;
import mainpackage.telemedicineapp.Imtia.Patient.Bookings;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.Map;
import java.util.TreeMap;

public class AppointmentStatisticsViewController {

    @FXML
    private ComboBox<String> periodCB;
    @FXML
    private TextField totalTF;
    @FXML
    private PieChart statusChart;
    @FXML
    private BarChart<String, Number> doctorChart;

    @FXML
    public void initialize() {
        totalTF.setEditable(false);
        periodCB.getItems().addAll("All Time", "Today", "This Month");
        periodCB.valueProperty().addListener((obs, oldPeriod, period) -> showStatistics(period));
        periodCB.setValue("All Time");
    }

    private void showStatistics(String period) {
        LocalDate today = LocalDate.now();
        int total = 0;
        Map<String, Integer> perStatus = new TreeMap<>();
        Map<String, Integer> perDoctor = new TreeMap<>();
        for (Appointment a : GenericFileManager.readAll(Appointment.class, "Appointment.bin")) {
            if (period.equals("Today") && !a.getAppointmentDate().equals(today)) continue;
            if (period.equals("This Month") && !YearMonth.from(a.getAppointmentDate()).equals(YearMonth.from(today))) continue;
            total++;
            perStatus.merge(Bookings.statusOf(a, LocalDateTime.now()), 1, Integer::sum);
            perDoctor.merge(a.getDoctorName() == null ? "No doctor" : a.getDoctorName(), 1, Integer::sum);
        }
        totalTF.setText(String.valueOf(total));
        statusChart.getData().clear();
        perStatus.forEach((status, count) -> statusChart.getData().add(new PieChart.Data(status + " (" + count + ")", count)));
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        perDoctor.forEach((doctor, count) -> series.getData().add(new XYChart.Data<>(doctor, count)));
        doctorChart.getData().clear();
        doctorChart.getData().add(series);
    }
}
