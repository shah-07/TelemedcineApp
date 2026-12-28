package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.SahParan.Doctor.Doctor;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;

import java.io.InputStream;
import java.nio.file.*;
import java.time.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BookingsTest {
    private static final LocalDate DAY = LocalDate.of(2030, 5, 6);
    private static final LocalDateTime BEFORE = DAY.minusDays(1).atTime(12, 0);
    private static final LocalTime TEN = LocalTime.of(10, 0);

    private final Doctor alice = new Doctor("Dr. Alice Smith", 1001, "x", LocalDate.of(1980, 5, 14), "Cardiologist");
    private final Doctor bob = new Doctor("Dr. Bob Johnson", 1002, "x", LocalDate.of(1975, 9, 22), "Neurologist");
    private final Patient rina = new Patient("Rina", 100001, "x", LocalDate.of(2000, 1, 31), "Female");
    private final Patient karim = new Patient("Karim", 100002, "x", LocalDate.of(1990, 1, 31), "Male");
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

    private static List<Appointment> saved() {
        return GenericFileManager.readAll(Appointment.class, "Appointment.bin");
    }

    @Test
    void freeTimesAreEveryHalfHourFromNineToFive() {
        List<LocalTime> times = Bookings.freeTimes(1001, 100001, DAY, BEFORE);

        assertEquals(17, times.size());
        assertEquals(LocalTime.of(9, 0), times.get(0));
        assertEquals(LocalTime.of(9, 30), times.get(1));
        assertEquals(LocalTime.of(17, 0), times.get(16));
    }

    @Test
    void pastTimesAreNotOffered() {
        assertEquals(List.of(LocalTime.of(16, 30), LocalTime.of(17, 0)), Bookings.freeTimes(1001, 100001, DAY, DAY.atTime(16, 0)));
        assertTrue(Bookings.freeTimes(1001, 100001, DAY, DAY.plusDays(1).atTime(8, 0)).isEmpty());
    }

    @Test
    void bookingIsSavedForThatDoctorAndPatient() {
        Bookings.book(rina, alice, DAY, TEN, "Headache", BEFORE);
        Appointment a = saved().get(0);

        assertEquals(1001, a.getDoctorId());
        assertEquals("Dr. Alice Smith", a.getDoctorName());
        assertEquals(100001, a.getPatientId());
        assertEquals("Rina", a.getName());
        assertEquals("Female", a.getGender());
        assertEquals("Headache", a.getReason());
        assertEquals(DAY, a.getAppointmentDate());
        assertEquals(TEN, a.getAppointmentTime());
    }

    @Test
    void takenTimeIsNotOfferedAndCannotBeBookedTwice() {
        Bookings.book(rina, alice, DAY, TEN, "Headache", BEFORE);

        assertFalse(Bookings.freeTimes(1001, 100002, DAY, BEFORE).contains(TEN));
        assertTrue(Bookings.freeTimes(1002, 100002, DAY, BEFORE).contains(TEN));
        assertThrows(IllegalStateException.class, () -> Bookings.book(karim, alice, DAY, TEN, "Fever", BEFORE));
        assertEquals(1, saved().size());
    }

    @Test
    void patientCannotBeWithTwoDoctorsAtOnce() {
        Bookings.book(rina, alice, DAY, TEN, "Headache", BEFORE);

        assertFalse(Bookings.freeTimes(1002, 100001, DAY, BEFORE).contains(TEN));
    }

    @Test
    void visitMovedToAnOddTimeBlocksBothNeighbours() {
        Bookings.book(rina, alice, DAY, TEN, "Headache", BEFORE);
        var all = GenericFileManager.readAll(Appointment.class, "Appointment.bin");
        all.get(0).setAppointmentTime(LocalTime.of(10, 10));
        GenericFileManager.writeAll(all, "Appointment.bin");
        List<LocalTime> times = Bookings.freeTimes(1001, 100002, DAY, BEFORE);

        assertFalse(times.contains(TEN));
        assertFalse(times.contains(LocalTime.of(10, 30)));
        assertTrue(times.contains(LocalTime.of(11, 0)));
    }

    @Test
    void patientsSeeAndCancelOnlyTheirOwnUpcomingVisits() {
        Appointment mine = Bookings.book(rina, alice, DAY, TEN, "Headache", BEFORE);
        Appointment other = Bookings.book(karim, alice, DAY, LocalTime.of(11, 0), "Fever", BEFORE);

        assertEquals(1, Bookings.forPatient(100001).size());
        assertFalse(Bookings.cancel(other.getId(), 100001, BEFORE));
        assertFalse(Bookings.cancel(mine.getId(), 100001, DAY.atTime(10, 1)));
        assertEquals(2, saved().size());
        assertTrue(Bookings.cancel(mine.getId(), 100001, BEFORE));
        assertEquals("Karim", saved().get(0).getName());
        assertTrue(Bookings.freeTimes(1001, 100002, DAY, BEFORE).contains(TEN));
    }

    @Test
    void seenVisitCannotBeCancelled() {
        Appointment mine = Bookings.book(rina, alice, DAY, TEN, "Headache", BEFORE);
        var all = GenericFileManager.readAll(Appointment.class, "Appointment.bin");
        all.get(0).setSeen(true);
        GenericFileManager.writeAll(all, "Appointment.bin");

        assertFalse(Bookings.cancel(mine.getId(), 100001, BEFORE));
        assertEquals("Seen", Bookings.statusOf(saved().get(0), BEFORE));
    }

    @Test
    void appointmentsSavedBeforeThisFeatureStillOpen() throws Exception {
        try (InputStream old = getClass().getResourceAsStream("/old-Appointment.bin")) {
            Files.copy(old, folder.resolve("Appointment.bin"));
        }
        Bookings.book(rina, alice, DAY, TEN, "Headache", BEFORE);

        assertEquals(4, saved().size());
        assertNull(saved().get(0).getDoctorId());
        assertEquals("Poran", saved().get(0).getName());
        assertEquals(4, saved().stream().map(Appointment::getId).distinct().count());
    }
}
