package mainpackage.telemedicineapp.Tasfia.Accountant;

import java.io.Serializable;
import java.time.LocalDate;

public class Bill implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final String CONSULTATION = "Consultation", TEST = "Test", MEDICINE = "Medicine";
    public static final String PENDING = "Pending", PAID = "Paid", REFUND_REQUESTED = "Refund requested", REFUNDED = "Refunded";

    private final int id, patientId;
    private final String patientName, type, description;
    private final double amount;
    private final LocalDate date;
    private String status = PENDING, method, reason = "", doctorName;
    private Integer appointmentId;
    private LocalDate paidDate, refundedDate, paidOutDate; // paid out means the doctor got the money

    public Bill(int id, int patientId, String patientName, String type, String description, double amount, LocalDate date) {
        this.id = id;
        this.patientId = patientId;
        this.patientName = patientName;
        this.type = type;
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    public int getId() { return id; }
    public int getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public String getType() { return type; }
    public String getDescription() { return description; }
    public double getAmount() { return amount; }
    public LocalDate getDate() { return date; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public Integer getAppointmentId() { return appointmentId; }
    public void setAppointmentId(Integer appointmentId) { this.appointmentId = appointmentId; }
    public LocalDate getPaidDate() { return paidDate; }
    public void setPaidDate(LocalDate paidDate) { this.paidDate = paidDate; }
    public LocalDate getRefundedDate() { return refundedDate; }
    public void setRefundedDate(LocalDate refundedDate) { this.refundedDate = refundedDate; }
    public LocalDate getPaidOutDate() { return paidOutDate; }
    public void setPaidOutDate(LocalDate paidOutDate) { this.paidOutDate = paidOutDate; }
    public String getPayoutStatus() { return paidOutDate == null ? "Pending" : "Paid"; }
}
