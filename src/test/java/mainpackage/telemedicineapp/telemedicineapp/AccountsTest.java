package mainpackage.telemedicineapp.telemedicineapp;

import mainpackage.telemedicineapp.Imtia.Patient.PatientAccounts;
import mainpackage.telemedicineapp.SahParan.Doctor.Doctor;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.telemedicineapp.Accounts.Role;
import javafx.collections.FXCollections;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;

import java.io.InputStream;
import java.nio.file.*;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AccountsTest {
    private static final LocalDate BIRTHDAY = LocalDate.of(1980, 5, 14);
    private Path folder;

    @BeforeEach
    void useTemporaryFolder(@TempDir Path folder) {
        this.folder = folder;
        System.setProperty("telemedicine.data", folder.toString());
    }

    @AfterEach
    void stopUsingTemporaryFolder() {
        System.clearProperty("telemedicine.data");
    }

    private void useDoctorsSavedBeforeThisFeature() throws Exception {
        try (InputStream old = getClass().getResourceAsStream("/old-Doctor.bin")) {
            Files.copy(old, folder.resolve("Doctor.bin"));
        }
    }

    @Test
    void firstAdminCanBeSetUpOnlyOnce() {
        assertTrue(Accounts.needsFirstAdmin());
        User admin = Accounts.setUpFirstAdmin("Nadia", "secret1");

        assertEquals(101, admin.getId());
        assertFalse(Accounts.needsFirstAdmin());
        assertEquals("Nadia", Accounts.logIn(101, "secret1").getName());
        assertFalse(Accounts.logIn(101, "secret1").mustChangePassword());
        assertThrows(IllegalStateException.class, () -> Accounts.setUpFirstAdmin("Intruder", "secret2"));
        assertThrows(IllegalArgumentException.class, () -> Accounts.create(Role.IT_ADMIN, " ", BIRTHDAY, "Support"));
    }

    @Test
    void oldStaffPasswordsAreHashedOnceAndKeepWorking() throws Exception {
        useDoctorsSavedBeforeThisFeature();
        Accounts.hashPlainPasswords();
        Accounts.hashPlainPasswords();
        User alice = Accounts.logIn(1001, "123456");

        assertEquals("Dr. Alice Smith", alice.getName());
        assertFalse(alice.isTurnedOff());
        assertFalse(alice.mustChangePassword());
        assertNotNull(Accounts.logIn(1002, "234567"));
        assertNull(Accounts.logIn(1001, "234567"));
        assertNull(Accounts.logIn(1001, alice.getPassword()));
        for (Doctor d : GenericFileManager.readAll(Doctor.class, "Doctor.bin")) {
            assertFalse(d.getPassword().contains("123456") || d.getPassword().contains("234567"));
        }
    }

    @Test
    void newStaffGetTheNextIdAndATemporaryPassword() throws Exception {
        useDoctorsSavedBeforeThisFeature();
        Accounts.NewPassword doctor = Accounts.create(Role.DOCTOR, "Dr. Sara", BIRTHDAY, "Dermatologist");
        Accounts.NewPassword lab = Accounts.create(Role.LAB_TECHNICIAN, "Tom", BIRTHDAY, "Staff");
        Accounts.NewPassword admin = Accounts.create(Role.IT_ADMIN, "Nadia", BIRTHDAY, "Support");

        assertEquals(1003, doctor.id());
        assertEquals(10001, lab.id());
        assertEquals(101, admin.id());
        assertEquals("Dermatologist", ((Doctor) Accounts.logIn(1003, doctor.password())).getSpecialized());
        assertTrue(Accounts.logIn(1003, doctor.password()).mustChangePassword());
        assertEquals(3, GenericFileManager.readAll(Doctor.class, "Doctor.bin").size());
        assertEquals(5, Accounts.all().size());
    }

    @Test
    void missingDetailsAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> Accounts.create(null, "Tom", BIRTHDAY, "Staff"));
        assertThrows(IllegalArgumentException.class, () -> Accounts.create(Role.DOCTOR, "Tom", null, "Staff"));
        assertThrows(IllegalArgumentException.class, () -> Accounts.create(Role.DOCTOR, "Tom", LocalDate.now().plusDays(1), "Staff"));
        assertThrows(IllegalArgumentException.class, () -> Accounts.create(Role.DOCTOR, "Tom", BIRTHDAY, " "));
        assertThrows(IllegalArgumentException.class, () -> Accounts.create(Role.PATIENT, "Tom", BIRTHDAY, "x"));
        assertThrows(IllegalArgumentException.class, () -> Accounts.setUpFirstAdmin("Nadia", "12345"));
        assertTrue(Accounts.all().isEmpty());
    }

    @Test
    void resetGivesATemporaryPasswordThatMustBeChanged() {
        PatientAccounts.signUp("Rina", BIRTHDAY, "Female", "secret1");
        PatientAccounts.signUp("Karim", BIRTHDAY, "Male", "secret2");
        String temporary = Accounts.resetPassword(100001).password();

        assertNull(Accounts.logIn(100001, "secret1"));
        assertTrue(Accounts.logIn(100001, temporary).mustChangePassword());
        assertThrows(IllegalArgumentException.class, () -> Accounts.changePassword(100001, temporary));
        assertThrows(IllegalArgumentException.class, () -> Accounts.changePassword(100001, "12345"));
        Accounts.changePassword(100001, "secret9");
        assertNull(Accounts.logIn(100001, temporary));
        assertFalse(Accounts.logIn(100001, "secret9").mustChangePassword());
        assertNotNull(Accounts.logIn(100002, "secret2"));
    }

    @Test
    void accountsCanBeTurnedOffAndOnButNotYourOwn() {
        User admin = Accounts.setUpFirstAdmin("Nadia", "secret1");
        PatientAccounts.signUp("Rina", BIRTHDAY, "Female", "secret1");

        Accounts.setTurnedOff(100001, true, admin.getId());
        assertTrue(Accounts.logIn(100001, "secret1").isTurnedOff());
        Accounts.setTurnedOff(100001, false, admin.getId());
        assertFalse(Accounts.logIn(100001, "secret1").isTurnedOff());
        assertThrows(IllegalArgumentException.class, () -> Accounts.setTurnedOff(101, true, 101));
        assertFalse(Accounts.logIn(101, "secret1").isTurnedOff());
    }

    @Test
    void unknownIdsAreRefused() {
        assertNull(Accounts.logIn(7, "x"));
        assertNull(Accounts.logIn(1234567, "x"));
        assertNull(Accounts.logIn(1001, "x"));
        assertThrows(IllegalArgumentException.class, () -> Accounts.resetPassword(1001));
    }
}
