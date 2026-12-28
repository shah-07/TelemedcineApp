package mainpackage.telemedicineapp.Tasfia.Accountant;

import mainpackage.telemedicineapp.telemedicineapp.Export;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class CrateBasicFinancialReportController {

    @FXML
    private ComboBox<String> rangeCB;
    @FXML
    private TableView<FinancialRecord> reportTV;
    @FXML
    private Label totalLabel;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        Screens.addColumn(reportTV, "Date", 150, FinancialRecord::getDate);
        Screens.addColumn(reportTV, "Income", 145, FinancialRecord::getTotalIncome);
        Screens.addColumn(reportTV, "Refund", 145, FinancialRecord::getRefund);
        Screens.addColumn(reportTV, "Payout", 145, FinancialRecord::getPayout);
        reportTV.setPlaceholder(new Label("No transactions in this time"));
        rangeCB.getItems().addAll("Today", "Last 7 Days", "This Month", "All Time");
        rangeCB.valueProperty().addListener((obs, oldRange, range) -> showReport(range));
        rangeCB.setValue("All Time");
    }

    private void showReport(String range) {
        LocalDate today = LocalDate.now();
        LocalDate from = switch (range) {
            case "Today" -> today;
            case "Last 7 Days" -> today.minusDays(6);
            case "This Month" -> today.withDayOfMonth(1);
            default -> LocalDate.MIN;
        };
        // One row per day: income, refund, payout
        Map<LocalDate, double[]> days = new TreeMap<>();
        double[] total = new double[3];
        for (TransactionRecord t : Bills.transactions()) {
            if (t.getDate().isBefore(from)) continue;
            int column = t.getType().equals("Income") ? 0 : t.getType().equals("Refund") ? 1 : 2;
            days.computeIfAbsent(t.getDate(), day -> new double[3])[column] += t.getAmount();
            total[column] += t.getAmount();
        }
        reportTV.getItems().clear();
        days.forEach((day, sums) -> reportTV.getItems().add(new FinancialRecord(day.toString(), sums[0], sums[2], sums[1])));
        totalLabel.setText("Income " + total[0] + "  -  Refund " + total[1] + "  -  Payout " + total[2] + "  =  " + (total[0] - total[1] - total[2]));
    }

    private List<List<Object>> rows() {
        List<List<Object>> rows = new ArrayList<>();
        rows.add(List.of("Date", "Income", "Refund", "Payout"));
        for (FinancialRecord r : reportTV.getItems()) {
            rows.add(List.of(r.getDate(), r.getTotalIncome(), r.getRefund(), r.getPayout()));
        }
        return rows;
    }

    @FXML
    public void csvButtonOnAction(ActionEvent actionEvent) throws IOException {
        messageLabel.setText("Saved to " + Export.csv("financial_report.csv", rows()));
    }

    @FXML
    public void pdfButtonOnAction(ActionEvent actionEvent) throws IOException {
        List<String> lines = new ArrayList<>(Export.lines(rows()));
        lines.add(totalLabel.getText());
        messageLabel.setText("Saved to " + Export.pdf("financial_report.pdf", "Financial Report", lines));
    }
}
