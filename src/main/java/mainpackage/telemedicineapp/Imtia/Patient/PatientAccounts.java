package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Passwords;
import java.time.LocalDate;

public class PatientAccounts {

    // Throws IllegalArgumentException with a message for the patient when something is missing or wrong
    public static Patient signUp(String name, LocalDate dateOfBirth, String gender, String password) {
        Accounts.checkName(name);
        Accounts.checkDateOfBirth(dateOfBirth);
        if (gender == null) throw new IllegalArgumentException("Please choose a gender");
        Accounts.checkPassword(password);

        Patient patient = new Patient(name.trim(), Accounts.nextId(Accounts.Role.PATIENT), Passwords.hash(password), dateOfBirth, gender);
        Accounts.add(patient);
        return patient;
    }
}
