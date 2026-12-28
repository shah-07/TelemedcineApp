package mainpackage.telemedicineapp.Ashik.CEO;

import mainpackage.telemedicineapp.Ashik.ITAdmin.SystemPerformanceViewController;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.SahParan.LabTechnician.Issue;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class TrackSystemUptimeAndMajorIssuesController {

    @FXML
    private TextField uptimeTF;
    @FXML
    private TableView<Issue> issuesTV;
    @FXML
    private TextArea detailsTA;

    // Issues are reported by the lab technicians
    @FXML
    public void initialize() {
        uptimeTF.setText(SystemPerformanceViewController.uptime());
        uptimeTF.setEditable(false);
        detailsTA.setEditable(false);
        Screens.addColumn(issuesTV, "Date", 100, Issue::getDate);
        Screens.addColumn(issuesTV, "Urgency", 90, Issue::getUrgencyLevel);
        Screens.addColumn(issuesTV, "Reported by", 130, Issue::getReporterName);
        Screens.addColumn(issuesTV, "Issue", 265, Issue::getDescription);
        issuesTV.setPlaceholder(new Label("No issues reported"));
        issuesTV.setItems(GenericFileManager.readAll(Issue.class, "Issue.bin"));
        issuesTV.getSelectionModel().selectedItemProperty().addListener((obs, oldIssue, issue) -> detailsTA.setText(issue.getDescription()));
    }
}
