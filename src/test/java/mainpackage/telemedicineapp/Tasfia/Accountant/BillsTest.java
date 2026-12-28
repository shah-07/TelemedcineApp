package mainpackage.telemedicineapp.Tasfia.Accountant;

import mainpackage.telemedicineapp.Imtia.Patient.Appointment;
import mainpackage.telemedicineapp.Imtia.Patient.Bookings;
import mainpackage.telemedicineapp.Imtia.Patient.Patient;
import mainpackage.telemedicineapp.Imtia.Pharmacist.Pharmacy;
import mainpackage.telemedicineapp.SahParan.Doctor.Doctor;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.telemedicineapp.Backups;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.time.*;

import static org.junit.jupiter.api.Assertions.*;

class BillsTest {
    private static final LocalDate DAY = LocalDate.now().plusDays(3);
    private final Doctor alice = new Doctor("Dr. Alice Smith", 1001, "x", LocalDate.of(1980, 5, 14), "Cardiologist");
    private final Patient rina = new Patient("Rina", 100001, "x", LocalDate.of(2000, 1, 31), "Female");

    @BeforeEach
    void useTemporaryFolder(@TempDir Path folder) {
        System.setProperty("telemedicine.data", folder.toString());
    }

    @AfterEach
    void stopUsingTemporaryFolder() {
        System.clearProperty("telemedicine.data");
    }

    private Appointment book() {
        return Bookings.book(rina, alice, DAY, LocalTime.of(10, 0), "Headache", LocalDateTime.now());
    }

    private static String status() {
        return Bills.all().get(0).getStatus();
    }

    @Test
    void bookingIsBilledPaidAndRefunded() {
        alice.setFee(800);
        book();

        assertEquals(800, Bills.all().get(0).getAmount());
        assertFalse(Bills.requestRefund(1, "Too early")); // not paid yet
        assertTrue(Bills.pay(1, "Card"));
        assertFalse(Bills.pay(1, "Card")); // cannot pay twice
        assertTrue(Bills.requestRefund(1, "Changed my mind"));
        assertTrue(Bills.decideRefund(1, true));
        assertEquals(Bill.REFUNDED, status());
        assertEquals(2, Bills.transactions().size());
    }

    @Test
    void cancellingRemovesAnUnpaidBillAndRefundsAPaidOne() {
        Appointment first = book();
        Bookings.cancel(first.getId(), rina.getId(), LocalDateTime.now());
        assertTrue(Bills.all().isEmpty());

        Appointment second = book();
        Bills.pay(Bills.all().get(0).getId(), "Cash");
        Bookings.cancel(second.getId(), rina.getId(), LocalDateTime.now());
        assertEquals(Bill.REFUND_REQUESTED, status());
    }

    @Test
    void medicineOrderUsesTheStockAndIsBilled() {
        Pharmacy.updateStock("Napa", 5, DAY);
        Pharmacy.updatePrice("napa", 12);
        Pharmacy.order(rina, "Napa", 3, "Dhaka", "01700000000");

        assertEquals(2, Pharmacy.stock().get(0).getQuantity());
        assertEquals(36, Bills.all().get(0).getAmount());
        assertThrows(IllegalArgumentException.class, () -> Pharmacy.order(rina, "Napa", 3, "Dhaka", "01700000000"));
        assertEquals(1, Pharmacy.orders().size());
        Pharmacy.markDelivered(1);
        assertEquals("Delivered", Pharmacy.orders().get(0).getStatus());
    }

    @Test
    void backupBringsDataBack() throws Exception {
        book();
        assertNull(Backups.lastBackup());
        assertThrows(java.io.IOException.class, Backups::restore);
        Backups.backUp();
        Bills.pay(1, "Cash");
        Backups.restore();

        assertEquals(Bill.PENDING, status());
        assertNotNull(Backups.lastBackup());
        assertEquals(1, GenericFileManager.readAll(Appointment.class, "Appointment.bin").size());
    }
}
