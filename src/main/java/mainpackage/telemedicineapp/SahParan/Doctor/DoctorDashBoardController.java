package mainpackage.telemedicineapp.SahParan.Doctor;

import mainpackage.telemedicineapp.Ashik.ITAdmin.AccessControlSettingsView;
import mainpackage.telemedicineapp.Imtia.Patient.Appointment;
import mainpackage.telemedicineapp.telemedicineapp.Permissions;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.time.LocalDate;

public class DoctorDashBoardController {

    @javafx.fxml.FXML
    private ImageView doctorProfileImage;
    @javafx.fxml.FXML
    private Button patientsSeenButton;
    @javafx.fxml.FXML
    private Button rescheduleAppointmentButton;
    @javafx.fxml.FXML
    private Button dashBoardButton;
    @javafx.fxml.FXML
    private Label doctorNameLabel;
    @javafx.fxml.FXML
    private Button appointmentHistoryButton;
    @javafx.fxml.FXML
    private Button cancelAppointmentButton;
    @javafx.fxml.FXML
    private Button pendingAppointmentsButton;
    @javafx.fxml.FXML
    private Label doctorIdLabel;
    @javafx.fxml.FXML
    private Button startAnAppointmentButton;
    @javafx.fxml.FXML
    private AnchorPane dashBoardAnchorPane;
    @javafx.fxml.FXML
    private AnchorPane anchorPaneForPartialWindows;
    @javafx.fxml.FXML
    private Button logOutButton;
    @javafx.fxml.FXML
    private Label welcomeDoctorLabel;
    @javafx.fxml.FXML
    private Label appointmentTextLabel;
    @javafx.fxml.FXML
    private Label appointmentNumberLabel;
    @javafx.fxml.FXML
    private Button generatePrescriptionButton;



    int appointmentNumber = 0;

    @javafx.fxml.FXML
    public void initialize() {

        appointmentNumber = 0;
        appointmentNum();
        appointmentNumberLabel.setText(Integer.toString(appointmentNumber));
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
    // Visits of today that are still waiting
    private void appointmentNum(){
        for (Appointment a: GenericFileManager.readAll(Appointment.class, "Appointment.bin")){
            if(!a.isSeen() && a.getAppointmentDate().equals(LocalDate.now()) && Session.doctorCanSee(a.getDoctorId())){
                appointmentNumber++;
            }
        }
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

    private String doctorName, specialized;

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getSpecialized() {
        return specialized;
    }

    public void setSpecialized(String specialized) {
        this.specialized = specialized;
    }

    public void populateFields (){
        doctorNameLabel.setText(doctorName);
        doctorIdLabel.setText(specialized);
    }

    @javafx.fxml.FXML
    public void pendingAppointmentsButtonOA(ActionEvent actionEvent) throws IOException{
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/SahParan/Doctor/pendingAppointmentsView.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);

    }

    @javafx.fxml.FXML
    public void cancelAppointmentButtonOA(ActionEvent actionEvent) throws IOException{
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/SahParan/Doctor/cancelAppointmentView.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void rescheduleAppointmentButtonOA(ActionEvent actionEvent) throws IOException{
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/SahParan/Doctor/rescheduleAppointmentView.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void appointmentHistoryButtonOA(ActionEvent actionEvent) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/SahParan/Doctor/appointmentHistoryView.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void patientsSeenButtonOA(ActionEvent actionEvent) throws IOException{
        if (!Permissions.check(AccessControlSettingsView::isCanAccessPatientInformation)) return;
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainpackage/telemedicineapp/SahParan/Doctor/patientsSeenView.fxml"));
        Parent root = loader.load();
        PatientsSeenController controller = loader.getController();
        controller.setPartialWindowAnchorPane(anchorPaneForPartialWindows);
        controller.setDoctorName(doctorName);
        anchorPaneForPartialWindows.getChildren().clear();
        anchorPaneForPartialWindows.getChildren().add(root);
    }

    @javafx.fxml.FXML
    public void startAnAppointmentButtonOA(ActionEvent actionEvent) throws IOException{
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/SahParan/Doctor/startAppointmentView.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }


    @javafx.fxml.FXML
    public void dashBoardButtonOA(ActionEvent actionEvent){

        appointmentNumber = 0;
        appointmentNum();
        appointmentNumberLabel.setText(Integer.toString(appointmentNumber));

        anchorPaneForPartialWindows.getChildren().setAll(welcomeDoctorLabel, appointmentTextLabel, appointmentNumberLabel );
    }

    @javafx.fxml.FXML
    public void messagesButtonOA(ActionEvent actionEvent) throws IOException {
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/Imtia/Patient/Messages.fxml"));
        anchorPaneForPartialWindows.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void logOutButtonOA(ActionEvent actionEvent) throws IOException {
        Session.logOut();
        Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/telemedicineapp/loginView.fxml"));
        dashBoardAnchorPane.getChildren().setAll(node);
    }

    @javafx.fxml.FXML
    public void generatePrescriptionButtonOA (ActionEvent actionEvent) throws IOException{
        if (!Permissions.check(AccessControlSettingsView::isCanViewPrescription)) return;
    Node node = FXMLLoader.load(getClass().getResource("/mainpackage/telemedicineapp/SahParan/Doctor/generatePrescriptionView.fxml"));
    anchorPaneForPartialWindows.getChildren().setAll(node);

    }
}