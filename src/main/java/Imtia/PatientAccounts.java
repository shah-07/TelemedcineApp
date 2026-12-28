package Imtia;

import javafx.collections.ObservableList;
import mainpackage.telemedicineapp.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.telemedicineapp.Passwords;

import java.time.LocalDate;

public class PatientAccounts {
    private static final String FILE = "Patient.bin";
    private static final int FIRST_ID = 100001; // six digits, so login can tell patients from staff
    private static final int MIN_PASSWORD_LENGTH = 6;

    // Throws IllegalArgumentException with a message for the patient when something is missing or wrong
    public static Patient signUp(String name, LocalDate dateOfBirth, String gender, String password) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Please enter your name");
        if (dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now())) throw new IllegalArgumentException("Please choose a valid date of birth");
        if (gender == null) throw new IllegalArgumentException("Please choose a gender");
        if (password == null || password.length() < MIN_PASSWORD_LENGTH) throw new IllegalArgumentException("Password needs at least " + MIN_PASSWORD_LENGTH + " characters");

        ObservableList<Patient> patients = GenericFileManager.readAll(Patient.class, FILE);
        int id = patients.stream().mapToInt(Patient::getId).max().orElse(FIRST_ID - 1) + 1;
        Patient patient = new Patient(name.trim(), id, Passwords.hash(password), dateOfBirth, gender);
        patients.add(patient);
        GenericFileManager.writeAll(patients, FILE);
        return patient;
    }

    // Returns null when the ID or password is wrong
    public static Patient logIn(int id, String password) {
        for (Patient p : GenericFileManager.readAll(Patient.class, FILE)) {
            if (p.getId() == id) {
                return Passwords.matches(password, p.getPassword()) ? p : null;
            }
        }
        return null;
    }
}
