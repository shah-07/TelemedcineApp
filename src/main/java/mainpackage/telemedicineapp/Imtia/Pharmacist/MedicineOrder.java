package mainpackage.telemedicineapp.Imtia.Pharmacist;

import mainpackage.telemedicineapp.Imtia.Patient.Patient;
import java.io.Serializable;
import java.time.LocalDate;

public class MedicineOrder implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id, patientId, quantity;
    private final String patientName, medicine, address, phone;
    private final LocalDate date;
    private String status = "Ordered";

    public MedicineOrder(int id, Patient patient, String medicine, int quantity, String address, String phone) {
        this.id = id;
        this.patientId = patient.getId();
        this.patientName = patient.getName();
        this.medicine = medicine;
        this.quantity = quantity;
        this.address = address;
        this.phone = phone;
        this.date = LocalDate.now();
    }

    public int getId() { return id; }
    public int getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public String getMedicine() { return medicine; }
    public int getQuantity() { return quantity; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public LocalDate getDate() { return date; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
