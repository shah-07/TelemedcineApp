package mainpackage.telemedicineapp.Ashik.ITAdmin;

import mainpackage.telemedicineapp.telemedicineapp.User;
import java.io.Serializable;
import java.time.LocalDate;

public class ItAdminDashboard extends User implements Serializable {
    private static final long serialVersionUID = 1L;

    private String position;

    public ItAdminDashboard(String name, int id, String password, LocalDate dateOfBirth, String position) {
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
