package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.*;

public class PatientAppointmentsController
{
    @javafx.fxml.FXML
    private TableView<Appointment> appointmentsTV;
    @javafx.fxml.FXML
    private TableColumn<Appointment, LocalDate> dateTC;
    @javafx.fxml.FXML
    private TableColumn<Appointment, LocalTime> timeTC;
    @javafx.fxml.FXML
    private TableColumn<Appointment, String> doctorTC;
    @javafx.fxml.FXML
    private TableColumn<Appointment, String> reasonTC;
    @javafx.fxml.FXML
    private TableColumn<Appointment, String> statusTC;
    @javafx.fxml.FXML
    private Label successMessageLabel;
    @javafx.fxml.FXML
    private Label errorMessageLabel;

    @javafx.fxml.FXML
    public void initialize() {
        dateTC.setCellValueFactory(new PropertyValueFactory<>("appointmentDate"));
        timeTC.setCellValueFactory(new PropertyValueFactory<>("appointmentTime"));
        doctorTC.setCellValueFactory(new PropertyValueFactory<>("doctorName"));
        reasonTC.setCellValueFactory(new PropertyValueFactory<>("reason"));
        statusTC.setCellValueFactory(cell -> new SimpleStringProperty(Bookings.statusOf(cell.getValue(), LocalDateTime.now())));
        appointmentsTV.setPlaceholder(new Label("You have no appointments yet"));
        showAppointments();
    }

    private void showAppointments() {
        appointmentsTV.setItems(FXCollections.observableArrayList(Bookings.forPatient(Session.getPatient().getId())));
    }

    @javafx.fxml.FXML
    public void cancelAppointmentButtonOA(ActionEvent actionEvent) {
        successMessageLabel.setText("");
        errorMessageLabel.setText("");
        Appointment selected = appointmentsTV.getSelectionModel().getSelectedItem();
        if (selected == null) {
            errorMessageLabel.setText("Please select an appointment to cancel");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Cancel your appointment with " + selected.getDoctorName()
                + " on " + selected.getAppointmentDate() + " at " + selected.getAppointmentTime() + "?", ButtonType.YES, ButtonType.NO);
        alert.setHeaderText("Cancel appointment");
        if (alert.showAndWait().filter(b -> b == ButtonType.YES).isEmpty()) return;

        if (Bookings.cancel(selected.getId(), Session.getPatient().getId(), LocalDateTime.now())) {
            successMessageLabel.setText("Appointment cancelled");
        } else {
            errorMessageLabel.setText("Only upcoming appointments can be cancelled");
        }
        showAppointments();
    }
}
