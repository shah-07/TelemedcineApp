package mainpackage.telemedicineapp.Tasfia.Accountant;

import mainpackage.telemedicineapp.Imtia.Patient.Appointment;
import mainpackage.telemedicineapp.Imtia.Patient.Patient;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

// All money in the app: what patients owe and paid, refunds, and what doctors received
public class Bills {
    private static final String FILE = "Bill.bin";

    public static List<Bill> all() {
        return GenericFileManager.readAll(Bill.class, FILE);
    }

    public static Bill add(Patient patient, String type, String description, double amount) {
        return add(patient, type, description, amount, null);
    }

    // The appointment is null for tests and medicines
    public static Bill add(Patient patient, String type, String description, double amount, Appointment appointment) {
        ObservableList<Bill> bills = GenericFileManager.readAll(Bill.class, FILE);
        int id = bills.stream().mapToInt(Bill::getId).max().orElse(0) + 1;
        Bill bill = new Bill(id, patient.getId(), patient.getName(), type, description, amount, LocalDate.now());
        if (appointment != null) {
            bill.setAppointmentId(appointment.getId());
            bill.setDoctorName(appointment.getDoctorName());
        }
        bills.add(bill);
        GenericFileManager.writeAll(bills, FILE);
        return bill;
    }

    // Each change below returns false when the bill is not in the right state for it
    public static boolean pay(int id, String method) {
        return change(id, Bill.PENDING, b -> {
            b.setStatus(Bill.PAID);
            b.setMethod(method);
            b.setPaidDate(LocalDate.now());
        });
    }

    public static boolean requestRefund(int id, String reason) {
        return change(id, Bill.PAID, b -> {
            b.setStatus(Bill.REFUND_REQUESTED);
            b.setReason(reason);
        });
    }

    public static boolean decideRefund(int id, boolean approve) {
        return change(id, Bill.REFUND_REQUESTED, b -> {
            b.setStatus(approve ? Bill.REFUNDED : Bill.PAID);
            if (approve) b.setRefundedDate(LocalDate.now());
        });
    }

    public static boolean payDoctor(int id) {
        return change(id, Bill.PAID, b -> b.setPaidOutDate(LocalDate.now()));
    }

    private static boolean change(int id, String neededStatus, Consumer<Bill> change) {
        ObservableList<Bill> bills = GenericFileManager.readAll(Bill.class, FILE);
        for (Bill b : bills) {
            if (b.getId() == id && b.getStatus().equals(neededStatus)) {
                change.accept(b);
                GenericFileManager.writeAll(bills, FILE);
                return true;
            }
        }
        return false;
    }

    // An unpaid bill disappears with its appointment. A paid one becomes a refund request.
    public static void appointmentCancelled(int appointmentId) {
        ObservableList<Bill> bills = GenericFileManager.readAll(Bill.class, FILE);
        bills.removeIf(b -> isFor(b, appointmentId) && b.getStatus().equals(Bill.PENDING));
        for (Bill b : bills) {
            if (isFor(b, appointmentId)) {
                b.setAppointmentId(null);
                if (b.getStatus().equals(Bill.PAID)) {
                    b.setStatus(Bill.REFUND_REQUESTED);
                    b.setReason("Appointment cancelled");
                }
            }
        }
        GenericFileManager.writeAll(bills, FILE);
    }

    private static boolean isFor(Bill b, int appointmentId) {
        return b.getAppointmentId() != null && b.getAppointmentId() == appointmentId;
    }

    // Every payment, refund and doctor payout, used by the reports
    public static List<TransactionRecord> transactions() {
        List<TransactionRecord> list = new ArrayList<>();
        for (Bill b : all()) {
            if (b.getPaidDate() != null) list.add(new TransactionRecord("B" + b.getId(), "Income", b.getAmount(), b.getPaidDate()));
            if (b.getRefundedDate() != null) list.add(new TransactionRecord("B" + b.getId(), "Refund", b.getAmount(), b.getRefundedDate()));
            if (b.getPaidOutDate() != null) list.add(new TransactionRecord("B" + b.getId(), "Payout", b.getAmount(), b.getPaidOutDate()));
        }
        return list;
    }
}
