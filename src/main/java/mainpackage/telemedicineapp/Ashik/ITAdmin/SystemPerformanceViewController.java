package mainpackage.telemedicineapp.Ashik.ITAdmin;

import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Logs;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

public class SystemPerformanceViewController {

    @FXML
    private TextField uptimeTF;
    @FXML
    private TextField memoryTF;
    @FXML
    private TextField accountsTF;
    @FXML
    private TextField updatedTF;
    @FXML
    private LineChart<String, Number> loginChart;

    // How long the app has been open
    public static String uptime() {
        long minutes = Duration.between(ProcessHandle.current().info().startInstant().orElseThrow(), Instant.now()).toMinutes();
        return minutes / 60 + " h " + minutes % 60 + " min";
    }

    @FXML
    public void initialize() {
        refreshButton(null);
    }

    @FXML
    public void refreshButton(ActionEvent actionEvent) {
        Runtime runtime = Runtime.getRuntime();
        uptimeTF.setText(uptime());
        memoryTF.setText((runtime.totalMemory() - runtime.freeMemory()) / 1024 / 1024 + " MB");
        accountsTF.setText(String.valueOf(Accounts.all().stream().filter(u -> !u.isTurnedOff()).count()));
        updatedTF.setText(LocalTime.now().withNano(0).toString());

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        for (int day = 6; day >= 0; day--) {
            LocalDate date = LocalDate.now().minusDays(day);
            series.getData().add(new XYChart.Data<>(date.toString(), Logs.find(date, date, "Login", "").size()));
        }
        loginChart.getData().clear();
        loginChart.getData().add(series);
    }
}
