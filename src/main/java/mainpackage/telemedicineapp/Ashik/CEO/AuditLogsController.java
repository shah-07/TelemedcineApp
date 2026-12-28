package mainpackage.telemedicineapp.Ashik.CEO;

import mainpackage.telemedicineapp.Ashik.ITAdmin.ViewAndExportSystemLogsView;
import mainpackage.telemedicineapp.telemedicineapp.Export;
import mainpackage.telemedicineapp.telemedicineapp.Logs;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class AuditLogsController {

    @FXML
    private DatePicker fromDP;
    @FXML
    private DatePicker toDP;
    @FXML
    private ComboBox<String> typeCB;
    @FXML
    private TextField userTF;
    @FXML
    private TableView<ViewAndExportSystemLogsView> logsTV;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        Screens.addColumn(logsTV, "Date", 95, ViewAndExportSystemLogsView::getDate);
        Screens.addColumn(logsTV, "User", 130, ViewAndExportSystemLogsView::getUser);
        Screens.addColumn(logsTV, "Type", 90, ViewAndExportSystemLogsView::getActionType);
        Screens.addColumn(logsTV, "Description", 270, ViewAndExportSystemLogsView::getDescription);
        logsTV.setPlaceholder(new Label("Nothing found"));
        typeCB.getItems().add("All");
        typeCB.getItems().addAll(Logs.all().stream().map(ViewAndExportSystemLogsView::getActionType).distinct().sorted().toList());
        typeCB.setValue("All");
        filterButton(null);
    }

    @FXML
    public void filterButton(ActionEvent actionEvent) {
        String type = typeCB.getValue().equals("All") ? "" : typeCB.getValue();
        logsTV.setItems(FXCollections.observableArrayList(Logs.find(fromDP.getValue(), toDP.getValue(), type, userTF.getText().trim())));
    }

    @FXML
    public void csvButton(ActionEvent actionEvent) throws IOException {
        messageLabel.setText("Saved to " + Export.csv("audit_logs.csv", Export.logRows(logsTV.getItems())));
    }

    @FXML
    public void pdfButton(ActionEvent actionEvent) throws IOException {
        messageLabel.setText("Saved to " + Export.pdf("audit_logs.pdf", "Audit Logs", Export.lines(Export.logRows(logsTV.getItems()))));
    }
}
