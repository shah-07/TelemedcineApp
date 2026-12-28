package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PatientAccountsTest {
    private static final LocalDate BIRTHDAY = LocalDate.of(2000, 1, 31);

    @BeforeEach
    void useTemporaryFolder(@TempDir Path folder) {
        System.setProperty("telemedicine.data", folder.toString());
    }

    @AfterEach
    void stopUsingTemporaryFolder() {
        System.clearProperty("telemedicine.data");
    }

    @Test
    void newPatientsGetTheirOwnSixDigitIdsAndCanLogIn() {
        Patient first = PatientAccounts.signUp(" Rina ", BIRTHDAY, "Female", "secret1");
        Patient second = PatientAccounts.signUp("Karim", BIRTHDAY, "Male", "secret2");

        assertEquals(100001, first.getId());
        assertEquals(100002, second.getId());
        assertEquals("Rina", first.getName());
        assertEquals("Karim", Accounts.logIn(100002, "secret2").getName());
        assertEquals("Female", ((Patient) Accounts.logIn(100001, "secret1")).getGender());
    }

    @Test
    void wrongPasswordOrUnknownIdIsRefused() {
        PatientAccounts.signUp("Rina", BIRTHDAY, "Female", "secret1");

        assertNull(Accounts.logIn(100001, "secret2"));
        assertNull(Accounts.logIn(100001, ""));
        assertNull(Accounts.logIn(100099, "secret1"));
    }

    @Test
    void passwordIsNotStoredAsPlainText() {
        PatientAccounts.signUp("Rina", BIRTHDAY, "Female", "secret1");
        PatientAccounts.signUp("Karim", BIRTHDAY, "Male", "secret1");
        var saved = GenericFileManager.readAll(Patient.class, "Patient.bin");

        assertFalse(saved.get(0).getPassword().contains("secret1"));
        assertNotEquals(saved.get(0).getPassword(), saved.get(1).getPassword());
    }

    @Test
    void missingOrImpossibleDetailsAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> PatientAccounts.signUp("  ", BIRTHDAY, "Female", "secret1"));
        assertThrows(IllegalArgumentException.class, () -> PatientAccounts.signUp("Rina", null, "Female", "secret1"));
        assertThrows(IllegalArgumentException.class, () -> PatientAccounts.signUp("Rina", LocalDate.now().plusDays(1), "Female", "secret1"));
        assertThrows(IllegalArgumentException.class, () -> PatientAccounts.signUp("Rina", BIRTHDAY, null, "secret1"));
        assertThrows(IllegalArgumentException.class, () -> PatientAccounts.signUp("Rina", BIRTHDAY, "Female", "12345"));
        assertTrue(GenericFileManager.readAll(Patient.class, "Patient.bin").isEmpty());
    }

    @Test
    void ageComesFromDateOfBirth() {
        Patient tenToday = PatientAccounts.signUp("Rina", LocalDate.now().minusYears(10), "Female", "secret1");
        Patient tenTomorrow = PatientAccounts.signUp("Karim", LocalDate.now().minusYears(10).plusDays(1), "Male", "secret1");

        assertEquals(10, tenToday.getAge());
        assertEquals(9, tenTomorrow.getAge());
    }
}
