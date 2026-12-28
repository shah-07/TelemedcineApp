package mainpackage.telemedicineapp.Ashik.CEO;

import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.SahParan.LabTechnician.Issue;
import mainpackage.telemedicineapp.Tasfia.Accountant.Bill;
import mainpackage.telemedicineapp.Tasfia.Accountant.Bills;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CriticalAlertController {

    @FXML
    private DatePicker dateDP;
    @FXML
    private TableView<CriticalAlert> alertsTV;
    @FXML
    private TextArea detailsTA;

    private final List<CriticalAlert> alerts = new ArrayList<>();

    // Alerts are urgent issues from the lab. Complaints are refund requests from patients.
    @FXML
    public void initialize() {
        Screens.addColumn(alertsTV, "Date", 100, CriticalAlert::getDate);
        Screens.addColumn(alertsTV, "Type", 130, CriticalAlert::getAlertType);
        Screens.addColumn(alertsTV, "Summary", 355, CriticalAlert::getDescriptionSummary);
        alertsTV.setPlaceholder(new Label("No alerts"));
        detailsTA.setEditable(false);
        for (Issue issue : GenericFileManager.readAll(Issue.class, "Issue.bin")) {
            if ("High".equals(issue.getUrgencyLevel())) {
                alerts.add(new CriticalAlert(issue.getDate(), "Urgent issue", issue.getDescription(),
                        issue.getDescription() + "\nReported by " + issue.getReporterName() + " (" + issue.getReporterId() + ")"));
            }
        }
        for (Bill b : Bills.all()) {
            if (b.getStatus().equals(Bill.REFUND_REQUESTED)) {
                alerts.add(new CriticalAlert(b.getDate(), "Complaint", "Refund requested by " + b.getPatientName(),
                        b.getDescription() + ", " + b.getAmount() + "\nReason: " + b.getReason()));
            }
        }
        dateDP.valueProperty().addListener((obs, oldDate, date) -> showAlerts());
        alertsTV.getSelectionModel().selectedItemProperty().addListener((obs, oldAlert, alert) ->
                detailsTA.setText(alert == null ? "" : alert.getFullDescription()));
        showAlerts();
    }

    private void showAlerts() {
        LocalDate date = dateDP.getValue();
        alertsTV.setItems(FXCollections.observableArrayList(alerts.stream().filter(a -> date == null || date.equals(a.getDate())).toList()));
    }
}
