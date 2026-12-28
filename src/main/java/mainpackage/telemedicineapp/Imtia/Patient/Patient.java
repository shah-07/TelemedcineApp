package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.telemedicineapp.User;
import java.time.LocalDate;
import java.time.Period;

public class Patient extends User {
    private static final long serialVersionUID = 1L;

    private final String gender;

    // The password must already be hashed, see PatientAccounts
    public Patient(String name, int id, String passwordHash, LocalDate dateOfBirth, String gender) {
        super(name, id, passwordHash, dateOfBirth);
        this.gender = gender;
    }

    public String getGender() {
        return gender;
    }

    public int getAge() {
        return Period.between(getDateOfBirth(), LocalDate.now()).getYears();
    }
}
