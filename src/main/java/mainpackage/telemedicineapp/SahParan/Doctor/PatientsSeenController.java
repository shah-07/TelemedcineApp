package mainpackage.telemedicineapp.SahParan.Doctor;

import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.collections.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class PatientsSeenController
{
    @javafx.fxml.FXML
    private TableView<Prescription> patientsTV;
    @javafx.fxml.FXML
    private TableColumn<Prescription, String> genderTC;
    @javafx.fxml.FXML
    private TableColumn<Prescription, String> nameTC;
    @javafx.fxml.FXML
    private Label errorMessageLabel;
    @javafx.fxml.FXML
    private TableColumn<Prescription, Integer> ageTC;
    @javafx.fxml.FXML
    private TableColumn<Prescription, String> notesTC;
    @javafx.fxml.FXML
    private Label successMessageLabel;
    @javafx.fxml.FXML
    private AnchorPane anchorPane;

    private String doctorName;

    ObservableList<Prescription> prescriptionList = FXCollections.observableArrayList();

    private AnchorPane partialWindowAnchorPane;

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public void setPartialWindowAnchorPane(AnchorPane partialWindowAnchorPane) {
        this.partialWindowAnchorPane = partialWindowAnchorPane;
    }


    @javafx.fxml.FXML
    public void initialize() {

        genderTC.setCellValueFactory(new PropertyValueFactory<>("gender"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("name"));
        ageTC.setCellValueFactory(new PropertyValueFactory<>("age"));
        notesTC.setCellValueFactory(new PropertyValueFactory<>("notes"));

        patientsTV.setItems(prescriptionList);

    }

    @javafx.fxml.FXML
    public void prescribeMedicineOA(ActionEvent actionEvent) throws IOException {

        Prescription selectedPrescription = patientsTV.getSelectionModel().getSelectedItem();
        if (selectedPrescription == null){
            errorMessageLabel.setText("Please select a Patient");
            return;
        }
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainpackage/telemedicineapp/SahParan/Doctor/prescriptionView.fxml"));
        Parent root = loader.load();
        PrescriptionController nextController = loader.getController();
        nextController.setPrescriptionList(prescriptionList);
        nextController.setPrescriptionToEdit(selectedPrescription);
        nextController.populateField();
        partialWindowAnchorPane.getChildren().clear();
        partialWindowAnchorPane.getChildren().add(root);

    }

    @javafx.fxml.FXML
    public void referToLabOA(ActionEvent actionEvent) throws IOException{

        Prescription selectedPrescription = patientsTV.getSelectionModel().getSelectedItem();
        if (selectedPrescription == null){
            errorMessageLabel.setText("Please select a Patient");
            return;
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/mainpackage/telemedicineapp/SahParan/Doctor/sendLabTestView.fxml"));
        Parent root = loader.load();
        SendLabTestController nextController = loader.getController();
        nextController.setPrescriptionList(prescriptionList);
        nextController.setPrescriptionToEdit(selectedPrescription);
        nextController.populateFields();
        nextController.setDoctorName(doctorName);
        partialWindowAnchorPane.getChildren().clear();
        partialWindowAnchorPane.getChildren().add(root);

    }

    @javafx.fxml.FXML
    public void loadPatientButtonOA(ActionEvent actionEvent) {

        errorMessageLabel.setText("");
        successMessageLabel.setText("");

        prescriptionList = GenericFileManager.readAll(Prescription.class, "Prescription.bin");
        patientsTV.getItems().clear(); // old rows no longer belong to the list that gets saved
        for (Prescription p : prescriptionList){
            if (!Session.doctorCanSee(p.getDoctorId())) continue;
            if (!p.isPrescribed()){
                patientsTV.getItems().add(p);
            }
        }
        if(patientsTV.getItems().isEmpty()){
            errorMessageLabel.setText("No patients to load");
        }
        else {
            successMessageLabel.setText("Patients Loaded");
        }
    }
}