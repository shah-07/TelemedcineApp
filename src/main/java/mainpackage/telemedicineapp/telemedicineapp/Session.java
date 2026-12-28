package mainpackage.telemedicineapp.telemedicineapp;

import mainpackage.telemedicineapp.Ashik.ITAdmin.ItAdminDashboard;
import mainpackage.telemedicineapp.Imtia.Patient.Patient;
import mainpackage.telemedicineapp.SahParan.Doctor.Doctor;
// Remembers who is logged in, so each screen can show only that person's records
public class Session {
    private static User user;

    public static void logIn(User loggedInUser) {
        user = loggedInUser;
    }

    public static void logOut() {
        user = null;
    }

    public static User getUser() {
        return user;
    }

    public static Patient getPatient() {
        return user instanceof Patient patient ? patient : null;
    }

    public static Doctor getDoctor() {
        return user instanceof Doctor doctor ? doctor : null;
    }

    public static ItAdminDashboard getAdmin() {
        return user instanceof ItAdminDashboard admin ? admin : null;
    }

    // Older records have no doctor. They stay visible to every doctor, so nothing disappears.
    public static boolean doctorCanSee(Integer doctorId) {
        Doctor doctor = getDoctor();
        return doctorId == null || (doctor != null && doctorId == doctor.getId());
    }
}
