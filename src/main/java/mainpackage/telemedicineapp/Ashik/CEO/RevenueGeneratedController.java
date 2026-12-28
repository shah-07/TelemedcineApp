package mainpackage.telemedicineapp.Ashik.CEO;

import mainpackage.telemedicineapp.Tasfia.Accountant.Bill;
import mainpackage.telemedicineapp.Tasfia.Accountant.Bills;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;

import java.util.Map;
import java.util.TreeMap;

public class RevenueGeneratedController {

    @FXML
    private TextField totalTF;
    @FXML
    private BarChart<String, Number> doctorChart;

    // Visits patients paid for and did not get back
    @FXML
    public void initialize() {
        double total = 0;
        Map<String, Double> perDoctor = new TreeMap<>();
        for (Bill b : Bills.all()) {
            if (!b.getType().equals(Bill.CONSULTATION) || b.getPaidDate() == null || b.getRefundedDate() != null) continue;
            total += b.getAmount();
            perDoctor.merge(b.getDoctorName(), b.getAmount(), Double::sum);
        }
        totalTF.setText(String.valueOf(total));
        totalTF.setEditable(false);
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        perDoctor.forEach((doctor, revenue) -> series.getData().add(new XYChart.Data<>(doctor, revenue)));
        doctorChart.getData().add(series);
    }
}
