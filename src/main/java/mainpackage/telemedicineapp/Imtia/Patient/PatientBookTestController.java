package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.SahParan.Doctor.LabTestForm;
import mainpackage.telemedicineapp.Tasfia.Accountant.Bill;
import mainpackage.telemedicineapp.Tasfia.Accountant.Bills;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class PatientBookTestController {

    @FXML
    private ComboBox<String> testTypeCB;
    @FXML
    private DatePicker dateDP;
    @FXML
    private ComboBox<LocalTime> timeCB;
    @FXML
    private TableView<LabTestForm> testsTV;
    @FXML
    private Label messageLabel;

    private static final int PRICE = 500;

    @FXML
    public void initialize() {
        testTypeCB.getItems().addAll("CBC Test", "Blood Sugar Test", "Lipid Profile Test", "Liver Function Test", "Kidney Function Test", "Thyroid Test");
        for (int hour = 10; hour <= 14; hour++) {
            timeCB.getItems().add(LocalTime.of(hour, 0));
        }
        Screens.addColumn(testsTV, "Date", 95, LabTestForm::getDate);
        Screens.addColumn(testsTV, "Test", 220, t -> String.join(", ", t.getTestList()));
        Screens.addColumn(testsTV, "Asked by", 150, LabTestForm::getDoctorName);
        Screens.addColumn(testsTV, "Result", 120, t -> t.isCompleted() ? t.getResult() : "Waiting");
        testsTV.setPlaceholder(new Label("Your tests and results are shown here"));
        showTests();
    }

    private void showTests() {
        Integer patientId = Session.getPatient().getId();
        testsTV.setItems(GenericFileManager.readAll(LabTestForm.class, "LabTestForm.bin").filtered(t -> patientId.equals(t.getPatientId())));
    }

    @FXML
    public void bookButtonOA(ActionEvent actionEvent) {
        if (testTypeCB.getValue() == null || dateDP.getValue() == null || timeCB.getValue() == null) {
            messageLabel.setText("Please choose a test, date and time");
            return;
        }
        if (dateDP.getValue().atTime(timeCB.getValue()).isBefore(LocalDateTime.now())) {
            messageLabel.setText("Please choose a time in the future");
            return;
        }
        Patient patient = Session.getPatient();
        ObservableList<LabTestForm> tests = GenericFileManager.readAll(LabTestForm.class, "LabTestForm.bin");
        LabTestForm test = new LabTestForm(patient.getName(), "Myself", patient.getGender(), "Check-up",
                new ArrayList<>(List.of(testTypeCB.getValue())), "", patient.getAge(), dateDP.getValue(), timeCB.getValue());
        test.setPatientId(patient.getId());
        tests.add(test);
        GenericFileManager.writeAll(tests, "LabTestForm.bin");
        Bills.add(patient, Bill.TEST, testTypeCB.getValue(), PRICE);
        messageLabel.setText("Test booked. The bill of " + PRICE + " is under Payment.");
        showTests();
    }
}
