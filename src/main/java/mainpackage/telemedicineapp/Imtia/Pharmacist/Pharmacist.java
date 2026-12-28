package mainpackage.telemedicineapp.Imtia.Pharmacist;

import mainpackage.telemedicineapp.telemedicineapp.User;
import java.time.LocalDate;

public class Pharmacist extends User {
    private static final long serialVersionUID = 1L;

    private final String position;

    public Pharmacist(String name, int id, String password, LocalDate dateOfBirth, String position) {
        super(name, id, password, dateOfBirth);
        this.position = position;
    }

    public String getPosition() {
        return position;
    }
}
