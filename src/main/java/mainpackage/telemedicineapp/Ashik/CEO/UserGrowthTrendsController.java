package mainpackage.telemedicineapp.Ashik.CEO;

import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.User;
import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.LinkedHashMap;
import java.util.Map;

public class UserGrowthTrendsController {

    @FXML
    private ComboBox<String> periodCB;
    @FXML
    private LineChart<String, Number> growthChart;

    @FXML
    public void initialize() {
        periodCB.getItems().addAll("Last 7 Days", "This Year");
        periodCB.valueProperty().addListener((obs, oldPeriod, period) -> showGrowth(period.equals("This Year")));
        periodCB.setValue("Last 7 Days");
    }

    private void showGrowth(boolean perMonth) {
        LocalDate today = LocalDate.now();
        Map<String, Integer> counts = new LinkedHashMap<>();
        if (perMonth) {
            for (int month = 1; month <= today.getMonthValue(); month++) counts.put(YearMonth.of(today.getYear(), month).toString(), 0);
        } else {
            for (int day = 6; day >= 0; day--) counts.put(today.minusDays(day).toString(), 0);
        }
        for (User user : Accounts.all()) {
            if (user.getCreatedOn() == null) continue;
            String key = perMonth ? YearMonth.from(user.getCreatedOn()).toString() : user.getCreatedOn().toString();
            counts.computeIfPresent(key, (k, count) -> count + 1);
        }
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        counts.forEach((time, count) -> series.getData().add(new XYChart.Data<>(time, count)));
        growthChart.getData().clear();
        growthChart.getData().add(series);
    }
}
