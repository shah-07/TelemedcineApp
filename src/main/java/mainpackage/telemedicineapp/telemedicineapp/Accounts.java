package mainpackage.telemedicineapp.telemedicineapp;

import mainpackage.telemedicineapp.Ashik.CEO.CEODashboard;
import mainpackage.telemedicineapp.Ashik.ITAdmin.ItAdminDashboard;
import mainpackage.telemedicineapp.Imtia.Patient.Patient;
import mainpackage.telemedicineapp.Imtia.Pharmacist.Pharmacist;
import mainpackage.telemedicineapp.SahParan.Doctor.Doctor;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.SahParan.LabTechnician.LabTechnician;
import mainpackage.telemedicineapp.Tasfia.Accountant.Accountant;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// The one place that loads, checks and changes accounts for every role
public class Accounts {
    private static final int MIN_PASSWORD_LENGTH = 6;
    private static final String TEMPORARY_CHARACTERS = "abcdefghjkmnpqrstuvwxyz23456789"; // no look-alikes such as l and 1

    // Each role has its own range of IDs, so an ID also tells us the role
    public enum Role {
        IT_ADMIN("IT Admin", "ItAdmin.bin", ItAdminDashboard.class, 101, 199),
        PHARMACIST("Pharmacist", "Pharmacist.bin", Pharmacist.class, 201, 299),
        ACCOUNTANT("Accountant", "Accountant.bin", Accountant.class, 301, 399),
        CEO("CEO", "CEO.bin", CEODashboard.class, 401, 499),
        DOCTOR("Doctor", "Doctor.bin", Doctor.class, 1001, 9999),
        LAB_TECHNICIAN("Lab Technician", "LabTechnician.bin", LabTechnician.class, 10001, 99999),
        PATIENT("Patient", "Patient.bin", Patient.class, 100001, 999999);

        private final String title, fileName;
        private final Class<? extends User> type;
        private final int firstId, lastId;

        Role(String title, String fileName, Class<? extends User> type, int firstId, int lastId) {
            this.title = title;
            this.fileName = fileName;
            this.type = type;
            this.firstId = firstId;
            this.lastId = lastId;
        }

        // Returns null when no role uses IDs like this
        public static Role of(int id) {
            for (Role role : values()) {
                if (id >= role.firstId && id <= role.lastId) return role;
            }
            return null;
        }

        @Override
        public String toString() {
            return title;
        }
    }

    public record NewPassword(int id, String password) {
    }

    public static List<User> all() {
        List<User> users = new ArrayList<>();
        for (Role role : Role.values()) {
            users.addAll(load(role));
        }
        return users;
    }

    // Returns null when the ID or password is wrong. The caller checks isTurnedOff and mustChangePassword.
    public static User logIn(int id, String password) {
        Role role = Role.of(id);
        if (role == null) return null;
        for (User user : load(role)) {
            if (user.getId() == id) {
                return Passwords.matches(password, user.getPassword()) ? user : null;
            }
        }
        return null;
    }

    public static boolean needsFirstAdmin() {
        return load(Role.IT_ADMIN).isEmpty();
    }

    public static User setUpFirstAdmin(String name, String password) {
        if (!needsFirstAdmin()) throw new IllegalStateException("An IT Admin already exists");
        checkName(name);
        checkPassword(password);
        User admin = new ItAdminDashboard(name.trim(), Role.IT_ADMIN.firstId, Passwords.hash(password), null, "IT Admin");
        add(admin);
        return admin;
    }

    // Creates a staff account with a temporary password. The detail is the specialization or the position.
    public static NewPassword create(Role role, String name, LocalDate dateOfBirth, String detail) {
        if (role == null) throw new IllegalArgumentException("Please choose a role");
        checkName(name);
        checkDateOfBirth(dateOfBirth);
        if (detail == null || detail.isBlank()) throw new IllegalArgumentException("Please fill in all the fields");

        String password = temporaryPassword();
        String hash = Passwords.hash(password);
        int id = nextId(role);
        User user = switch (role) {
            case DOCTOR -> new Doctor(name.trim(), id, hash, dateOfBirth, detail.trim());
            case LAB_TECHNICIAN -> new LabTechnician(name.trim(), id, hash, dateOfBirth, detail.trim());
            case IT_ADMIN -> new ItAdminDashboard(name.trim(), id, hash, dateOfBirth, detail.trim());
            case PHARMACIST -> new Pharmacist(name.trim(), id, hash, dateOfBirth, detail.trim());
            case ACCOUNTANT -> new Accountant(name.trim(), id, hash, dateOfBirth, detail.trim());
            case CEO -> new CEODashboard(name.trim(), id, hash, dateOfBirth, detail.trim());
            case PATIENT -> throw new IllegalArgumentException("Patients sign up themselves");
        };
        user.setMustChangePassword(true);
        add(user);
        return new NewPassword(id, password);
    }

    public static NewPassword resetPassword(int id) {
        String password = temporaryPassword();
        ObservableList<User> users = loadWith(id);
        User user = find(users, id);
        user.setPassword(Passwords.hash(password));
        user.setMustChangePassword(true);
        save(Role.of(id), users);
        return new NewPassword(id, password);
    }

    public static void changePassword(int id, String newPassword) {
        checkPassword(newPassword);
        ObservableList<User> users = loadWith(id);
        User user = find(users, id);
        if (Passwords.matches(newPassword, user.getPassword())) {
            throw new IllegalArgumentException("Please choose a different password from the current one");
        }
        user.setPassword(Passwords.hash(newPassword));
        user.setMustChangePassword(false);
        save(Role.of(id), users);
    }

    public static void setTurnedOff(int id, boolean turnedOff, int adminId) {
        if (id == adminId) throw new IllegalArgumentException("You cannot turn off your own account");
        ObservableList<User> users = loadWith(id);
        find(users, id).setTurnedOff(turnedOff);
        save(Role.of(id), users);
    }

    public static void setDoctorFee(int id, double fee) {
        ObservableList<User> doctors = load(Role.DOCTOR);
        ((Doctor) find(doctors, id)).setFee(fee);
        save(Role.DOCTOR, doctors);
    }

    // People who can log in, of one role
    public static List<User> active(Role role) {
        return load(role).stream().filter(u -> !u.isTurnedOff()).toList();
    }

    // Staff passwords used to be saved as plain text. This hashes any that still are.
    public static void hashPlainPasswords() {
        for (Role role : Role.values()) {
            ObservableList<User> users = load(role);
            List<User> plain = users.stream().filter(u -> !Passwords.isHash(u.getPassword())).toList();
            if (plain.isEmpty()) continue;
            plain.forEach(u -> u.setPassword(Passwords.hash(u.getPassword())));
            save(role, users);
        }
    }

    public static int nextId(Role role) {
        int id = load(role).stream().mapToInt(User::getId).max().orElse(role.firstId - 1) + 1;
        if (id > role.lastId) throw new IllegalStateException("There are no free IDs left for this role");
        return id;
    }

    public static void add(User user) {
        Role role = Role.of(user.getId());
        ObservableList<User> users = load(role);
        users.add(user);
        save(role, users);
    }

    public static void checkName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Please enter a name");
    }

    public static void checkDateOfBirth(LocalDate date) {
        if (date == null || date.isAfter(LocalDate.now())) throw new IllegalArgumentException("Please choose a valid date of birth");
    }

    public static void checkPassword(String password) {
        if (password == null || password.length() < MIN_PASSWORD_LENGTH) {
            throw new IllegalArgumentException("Password needs at least " + MIN_PASSWORD_LENGTH + " characters");
        }
    }

    private static String temporaryPassword() {
        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            password.append(TEMPORARY_CHARACTERS.charAt(random.nextInt(TEMPORARY_CHARACTERS.length())));
        }
        return password.toString();
    }

    private static ObservableList<User> loadWith(int id) {
        Role role = Role.of(id);
        if (role == null) throw new IllegalArgumentException("There is no account with ID " + id);
        return load(role);
    }

    private static User find(List<User> users, int id) {
        return users.stream().filter(u -> u.getId() == id).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("There is no account with ID " + id));
    }

    private static ObservableList<User> load(Role role) {
        ObservableList<User> users = FXCollections.observableArrayList();
        users.addAll(GenericFileManager.readAll(role.type, role.fileName));
        return users;
    }

    private static void save(Role role, ObservableList<User> users) {
        GenericFileManager.writeAll(users, role.fileName);
    }
}
