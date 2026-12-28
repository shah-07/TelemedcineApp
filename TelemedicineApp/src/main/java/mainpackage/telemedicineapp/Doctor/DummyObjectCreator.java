package mainpackage.telemedicineapp.Doctor;

import Imtia.Appointment;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import mainpackage.telemedicineapp.LabTechnician.LabTechnician;

import java.io.*;
import java.time.*;
import java.util.ArrayList;

public class DummyObjectCreator {

    // Adds sample records only when there is no readable data file yet, so saved data survives a restart
    @SafeVarargs
    private static <T> void createIfMissing(Class<T> clazz, String fileName, T... samples) {
        GenericFileManager.readAll(clazz, fileName); // moves an unreadable file out of the way
        if (!new File(fileName).exists()) {
            GenericFileManager.writeAll(FXCollections.observableArrayList(samples), fileName);
        }
    }

    // Patients cannot book real appointments yet, so doctors would soon have nothing to start.
    // When nothing is upcoming, move the sample appointment to today. Other records are not touched.
    private static void keepSampleAppointmentUpcoming(Appointment sample) {
        ObservableList<Appointment> appointments = GenericFileManager.readAll(Appointment.class, "Appointment.bin");
        Appointment oldSample = null;
        for (Appointment a : appointments) {
            if (a.isSeen()) continue;
            if (LocalDateTime.of(a.getAppointmentDate(), a.getAppointmentTime()).isAfter(LocalDateTime.now())) return;
            if (a.getId() == sample.getId()) oldSample = a;
        }
        if (oldSample == null) {
            appointments.add(sample);
        } else {
            oldSample.setAppointmentDate(sample.getAppointmentDate());
            oldSample.setAppointmentTime(sample.getAppointmentTime());
        }
        GenericFileManager.writeAll(appointments, "Appointment.bin");
    }

    public void createDummyObjects() throws IOException {

        ArrayList<String> medicineList = new ArrayList<>();
        medicineList.add("Napa");
        medicineList.add("Histacin");

        Doctor doc1 = new Doctor("Dr. Alice Smith", 1001, "123456", LocalDate.of(1980, 5, 14), "Cardiologist");
        Doctor doc2 = new Doctor("Dr. Bob Johnson", 1002, "234567", LocalDate.of(1975, 9, 22),"Neurologist");

        LabTechnician lab1 = new LabTechnician("Mr. Anis Mark", 10001, "123456", LocalDate.of(1995, 4, 24), "Manager");
        LabTechnician lab2 = new LabTechnician("Ms. Samira Jahan", 10002, "234567",LocalDate.of(1998, 4, 24), "Cashier");


        Appointment a1 = new Appointment("Poran", "Male", "Headache",152648, 20, 500, LocalDate.of(2025, 8, 20), LocalTime.of(10, 15));
        Appointment a2 = new Appointment("N. N.", "Female", "Pain in Stomach", 252648, 20, 500, LocalDate.of(2025, 8, 18), LocalTime.of(14, 30));
        LocalDateTime soon = LocalDateTime.now().plusMinutes(30);
        Appointment a3 = new Appointment("San", "Female", "Pain in hand", 3526489, 18, 500, soon.toLocalDate(), soon.toLocalTime());

        Prescription p1 = new Prescription("Poran","Male", 20, medicineList, "Fever", LocalDate.of(2025, 8, 20), LocalTime.of(10, 15), "Nothing");
        createIfMissing(Prescription.class, "Prescription.bin", p1);

        createIfMissing(Doctor.class, "Doctor.bin", doc1, doc2);

        createIfMissing(LabTechnician.class, "LabTechnician.bin", lab1, lab2);

        createIfMissing(Appointment.class, "Appointment.bin", a1, a2, a3);
        keepSampleAppointmentUpcoming(a3);

        ArrayList<String> testList = new ArrayList<String>();
        testList.add("CBC");
        testList.add("CTR");

        LabTestForm l1 = new LabTestForm("Rifat", "Rabi", "Male", "Fever", testList,"Nothing", 20, LocalDate.of(2025,8, 10), LocalTime.of(10,20));
        LabTestForm l2 = new LabTestForm("Safin", "Kawsar", "Male", "Cold", testList,"Nothing", 20, LocalDate.of(2025,8, 7), LocalTime.of(13,15));

        createIfMissing(LabTestForm.class, "LabTestForm.bin", l1, l2);


    }
/*
    public void dummy(){
        Boolean found = false;
        LocalTime fromTime = LocalTime.parse(fromTimeOfAppointment.getText());
        LocalTime toTime = LocalTime.parse(toTimeOfAppointment.getText());
        try{
            FileInputStream fis = new FileInputStream("Appointment.bin");
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true){
                Appointment s = (Appointment) ois.readObject();
                if (dateOfThePendingAppointmentDP.getValue().equals(s.getDateOfAppointment()) && ((s.getTimeOfAppointment().equals(fromTime) || s.getTimeOfAppointment().isAfter(fromTime)) && (s.getTimeOfAppointment().equals(toTime) || s.getTimeOfAppointment().isBefore(toTime)))) {
                    pendingAppointmentsTableView.getItems().add(s);
                    found = true;
                }
            }
        }
        catch (EOFException eof) {
            if (found){
                successMessageLabel.setText("Appointment Loaded");
            }
            else {
                errorMessageLabel.setText("No appointments to show");
            }
            ois.close();
        }
        catch (Exception e) {
            e.printStackTrace(); // Helpful for debugging
            errorMessageLabel.setText("Error reading appointment file.");
        }

    }

 */
}
