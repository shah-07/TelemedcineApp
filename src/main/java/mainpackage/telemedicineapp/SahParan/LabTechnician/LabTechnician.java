package mainpackage.telemedicineapp.SahParan.LabTechnician;

import mainpackage.telemedicineapp.telemedicineapp.User;
import java.io.Serializable;
import java.time.LocalDate;

public class LabTechnician extends User implements Serializable {
    private static final long serialVersionUID = 3334825180722267792L;

    private String position;

    public LabTechnician(String name, int id, String password, LocalDate dateOfBirth, String position) {
        super(name, id, password, dateOfBirth);
        this.position = position;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

}