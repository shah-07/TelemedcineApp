package mainpackage.telemedicineapp.SahParan.LabTechnician;

import java.io.Serializable;
import java.time.LocalDate;

public class Issue implements Serializable {
    private static final long serialVersionUID = -2185321338401315710L;

    private final String reporterName, token;
    private final int reporterId;
    private String urgencyLevel, description;
    private LocalDate date = LocalDate.now(); // empty on older issues

    public Issue(String reporterName, String token, int reporterId, String urgencyLevel, String description) {
        this.reporterName = reporterName;
        this.token = token;
        this.reporterId = reporterId;
        this.urgencyLevel = urgencyLevel;
        this.description = description;
    }

    public String getToken() {
        return token;
    }

    public String getReporterName() {
        return reporterName;
    }

    public int getReporterId() {
        return reporterId;
    }

    public String getUrgencyLevel() {
        return urgencyLevel;
    }

    public void setUrgencyLevel(String urgencyLevel) {
        this.urgencyLevel = urgencyLevel;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }
}
