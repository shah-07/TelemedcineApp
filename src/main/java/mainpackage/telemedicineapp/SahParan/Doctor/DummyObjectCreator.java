package mainpackage.telemedicineapp.SahParan.Doctor;

import mainpackage.telemedicineapp.Ashik.CEO.CEODashboard;
import mainpackage.telemedicineapp.Ashik.ITAdmin.ReplyFAQSView;
import mainpackage.telemedicineapp.Imtia.Patient.Appointment;
import mainpackage.telemedicineapp.Imtia.Pharmacist.Medicine;
import mainpackage.telemedicineapp.Imtia.Pharmacist.Pharmacist;
import mainpackage.telemedicineapp.Imtia.Pharmacist.Pharmacy;
import mainpackage.telemedicineapp.SahParan.LabTechnician.LabTechnician;
import mainpackage.telemedicineapp.Tasfia.Accountant.Accountant;
import javafx.collections.FXCollections;

import java.io.*;
import java.time.*;
import java.util.ArrayList;

public class DummyObjectCreator {

    // Adds sample records only when there is no readable data file yet, so saved data survives a restart
    @SafeVarargs
    private static <T> void createIfMissing(Class<T> clazz, String fileName, T... samples) {
        GenericFileManager.readAll(clazz, fileName); // moves an unreadable file out of the way
        if (!GenericFileManager.dataFile(fileName).toFile().exists()) {
            GenericFileManager.writeAll(FXCollections.observableArrayList(samples), fileName);
        }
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

        LocalDate nextYear = LocalDate.now().plusYears(1);
        createIfMissing(Medicine.class, Pharmacy.STOCK_FILE, new Medicine("Paracetamol", 100, 10, nextYear), new Medicine("Napa", 80, 12, nextYear),
                new Medicine("Aspirin", 50, 15, nextYear), new Medicine("Amoxicillin", 40, 25, nextYear));
        createIfMissing(ReplyFAQSView.class, "FAQ.bin",
                new ReplyFAQSView("How do I book a doctor appointment?", LocalDate.now(), "Answered", "Open Book Appointment, choose a doctor, a date and a free time, and enter the reason."),
                new ReplyFAQSView("Can I cancel my appointment?", LocalDate.now(), "Answered", "Yes. Open My Appointments, select it and press Cancel."),
                new ReplyFAQSView("Where can I see my lab results?", LocalDate.now(), "Answered", "Open Book a Test. Your tests and results are in the list."));

        createIfMissing(Pharmacist.class, "Pharmacist.bin", new Pharmacist("Ms. Nila Akter", 201, "123456", LocalDate.of(1992, 3, 10), "Pharmacist"));
        createIfMissing(Accountant.class, "Accountant.bin", new Accountant("Mr. Tanzil Ahmed", 301, "123456", LocalDate.of(1988, 7, 5), "Finance"));
        createIfMissing(CEODashboard.class, "CEO.bin", new CEODashboard("Ms. Farah Khan", 401, "123456", LocalDate.of(1975, 11, 20), "CEO"));

        createIfMissing(Appointment.class, "Appointment.bin", a1, a2, a3);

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
