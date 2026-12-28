package mainpackage.telemedicineapp.Tasfia.Accountant;

import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Export;
import mainpackage.telemedicineapp.telemedicineapp.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.util.List;

public class GenerateInvoiceController {

    @FXML
    private ComboBox<User> doctorCB;
    @FXML
    private DatePicker fromDP;
    @FXML
    private DatePicker toDP;
    @FXML
    private TextArea invoiceTA;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        doctorCB.getItems().addAll(Accounts.active(Accounts.Role.DOCTOR));
    }

    // Paid visits of the chosen doctor. Empty dates mean any date.
    @FXML
    public void previewButtonOnAction(ActionEvent actionEvent) {
        invoiceTA.clear();
        messageLabel.setText("");
        if (doctorCB.getValue() == null) {
            messageLabel.setText("Please choose a doctor");
            return;
        }
        String doctorName = doctorCB.getValue().getName();
        double total = 0;
        StringBuilder text = new StringBuilder("Invoice for " + doctorName + "\n\n");
        for (Bill b : Bills.all()) {
            if (!b.getStatus().equals(Bill.PAID) || !doctorName.equals(b.getDoctorName())) continue;
            if (fromDP.getValue() != null && b.getPaidDate().isBefore(fromDP.getValue())) continue;
            if (toDP.getValue() != null && b.getPaidDate().isAfter(toDP.getValue())) continue;
            text.append(b.getPaidDate()).append("  |  ").append(b.getPatientName()).append("  |  ").append(b.getAmount()).append("\n");
            total += b.getAmount();
        }
        invoiceTA.setText(text + "\nTotal: " + total);
    }

    @FXML
    public void pdfButtonOnAction(ActionEvent actionEvent) throws IOException {
        previewButtonOnAction(actionEvent);
        if (invoiceTA.getText().isEmpty()) return;
        messageLabel.setText("Saved to " + Export.pdf("invoice.pdf", "Telemedicine App", List.of(invoiceTA.getText().split("\n"))));
    }
}
