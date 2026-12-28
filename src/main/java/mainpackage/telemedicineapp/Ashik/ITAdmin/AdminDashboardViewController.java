package mainpackage.telemedicineapp.Ashik.ITAdmin;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

public class AdminDashboardViewController
{
    @javafx.fxml.FXML
    private Label welcomeDoctorLabel;
    @javafx.fxml.FXML
    private Button rescheduleAppointmentButton;
    @javafx.fxml.FXML
    private AnchorPane dashBoardAnchorPane;
    @javafx.fxml.FXML
    private AnchorPane anchorPaneForPartialWindows;
    @javafx.fxml.FXML
    private Button cancelAppointmentButton;
    @javafx.fxml.FXML
    private Button pendingAppointmentsButton;
    @javafx.fxml.FXML
    private Button startAnAppointmentButton;
    @javafx.fxml.FXML
    private ImageView doctorProfileImage;
    @javafx.fxml.FXML
    private Button patientsSeenButton;
    @javafx.fxml.FXML
    private Button logOutButton;
    @javafx.fxml.FXML
    private Label appointmentNumberLabel;
    @javafx.fxml.FXML
    private Button dashBoardButton;
    @javafx.fxml.FXML
    private Label doctorNameLabel;
    @javafx.fxml.FXML
    private Button appointmentHistoryButton;
    @javafx.fxml.FXML
    private Button generatePrescriptionButton;
    @javafx.fxml.FXML
    private Label doctorIdLabel;

    @javafx.fxml.FXML
    public void initialize() {

        setupHoverEffect(dashBoardButton);
        setupHoverEffect(appointmentHistoryButton);
        setupHoverEffect(cancelAppointmentButton);
        setupHoverEffect(pendingAppointmentsButton);
        setupHoverEffect(startAnAppointmentButton);
        setupHoverEffect(patientsSeenButton);
        setupHoverEffect(rescheduleAppointmentButton);
        setupHoverEffect(logOutButton);
        setupHoverEffect(generatePrescriptionButton);

    }

    private void setupHoverEffect(Button button) {
        if (button == null) return; // in case any button wasn't properly injected

        button.setStyle("-fx-background-color: transparent; -fx-text-fill: black;");

        button.setOnMouseEntered(e ->
                button.setStyle("-fx-background-color: transparent; -fx-text-fill: grey;")
        );

        button.setOnMouseExited(e ->
                button.setStyle("-fx-background-color: transparent; -fx-text-fill: black;")
        );
    }

    @javafx.fxml.FXML
    public void cancelAppointmentButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void createUserButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void rescheduleAppointmentButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void generatePrescriptionButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void dashBoardButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void appointmentHistoryButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void patientsSeenButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void startAnAppointmentButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void logOutButtonOA(ActionEvent actionEvent) {
    }
}