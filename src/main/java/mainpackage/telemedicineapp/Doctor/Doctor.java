package mainpackage.telemedicineapp.Doctor;

import mainpackage.telemedicineapp.telemedicineapp.User;

import java.io.Serializable;
import java.time.LocalDate;

public class Doctor extends User implements Serializable{
    private static final long serialVersionUID = 1595885809942990561L;

    private String specialized;

    public String getSpecialized() {
        return specialized;
    }

    public void setSpecialized(String specialized) {
        this.specialized = specialized;
    }

    public Doctor(String name, int id, String password, LocalDate dateOfBirth, String specialized) {
        super(name, id, password, dateOfBirth);
        this.specialized = specialized;

    }
}
