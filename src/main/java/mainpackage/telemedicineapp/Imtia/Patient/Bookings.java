package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.SahParan.Doctor.Doctor;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.Tasfia.Accountant.Bill;
import mainpackage.telemedicineapp.Tasfia.Accountant.Bills;
import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Logs;
import mainpackage.telemedicineapp.telemedicineapp.User;
import javafx.collections.ObservableList;

import java.time.*;
import java.util.*;

public class Bookings {
    private static final String FILE = "Appointment.bin";
    private static final LocalTime FIRST_TIME = LocalTime.of(9, 0);
    private static final LocalTime LAST_TIME = LocalTime.of(17, 0);
    private static final int MINUTES = 30;

    // Times on that day when both the doctor and the patient are free
    public static List<LocalTime> freeTimes(int doctorId, int patientId, LocalDate date, LocalDateTime now) {
        List<Appointment> appointments = GenericFileManager.readAll(Appointment.class, FILE);
        List<LocalTime> free = new ArrayList<>();
        for (LocalTime time = FIRST_TIME; !time.isAfter(LAST_TIME); time = time.plusMinutes(MINUTES)) {
            LocalDateTime start = date.atTime(time);
            if (start.isAfter(now) && !isTaken(appointments, doctorId, patientId, start)) free.add(time);
        }
        return free;
    }

    private static boolean isTaken(List<Appointment> appointments, int doctorId, int patientId, LocalDateTime start) {
        return appointments.stream()
                .filter(a -> isFor(a.getDoctorId(), doctorId) || isFor(a.getPatientId(), patientId))
                .anyMatch(a -> Duration.between(startOf(a), start).abs().toMinutes() < MINUTES);
    }

    // Throws IllegalStateException when the time is no longer free
    public static Appointment book(Patient patient, Doctor doctor, LocalDate date, LocalTime time, String reason, LocalDateTime now) {
        if (!freeTimes(doctor.getId(), patient.getId(), date, now).contains(time)) {
            throw new IllegalStateException("That time is no longer free. Please choose another.");
        }
        return save(patient, doctor, date, time, reason);
    }

    // Books the first doctor of this kind who is free right now. Returns null when nobody is.
    public static Appointment consultNow(Patient patient, String specialized, String callType, LocalDateTime now) {
        List<Appointment> appointments = GenericFileManager.readAll(Appointment.class, FILE);
        for (User user : Accounts.active(Accounts.Role.DOCTOR)) {
            Doctor doctor = (Doctor) user;
            if (doctor.getSpecialized().equals(specialized) && !isTaken(appointments, doctor.getId(), patient.getId(), now)) {
                return save(patient, doctor, now.toLocalDate(), now.toLocalTime().withSecond(0).withNano(0), callType);
            }
        }
        return null;
    }

    private static Appointment save(Patient patient, Doctor doctor, LocalDate date, LocalTime time, String reason) {
        ObservableList<Appointment> appointments = GenericFileManager.readAll(Appointment.class, FILE);
        int id = appointments.stream().mapToInt(Appointment::getId).max().orElse(0) + 1;
        Appointment appointment = new Appointment(patient.getName(), patient.getGender(), reason, id, patient.getAge(), (int) doctor.getFee(), date, time);
        appointment.setDoctorId(doctor.getId());
        appointment.setDoctorName(doctor.getName());
        appointment.setPatientId(patient.getId());
        appointments.add(appointment);
        GenericFileManager.writeAll(appointments, FILE);
        Bills.add(patient, Bill.CONSULTATION, "Visit to " + doctor.getName() + " on " + date, doctor.getFee(), appointment);
        Logs.add("Booking", patient.getName() + " booked " + doctor.getName());
        return appointment;
    }

    public static List<Appointment> forPatient(int patientId) {
        return GenericFileManager.readAll(Appointment.class, FILE).stream()
                .filter(a -> isFor(a.getPatientId(), patientId))
                .sorted(Comparator.comparing(Bookings::startOf))
                .toList();
    }

    // Only the patient's own upcoming visit can be cancelled. Returns false otherwise.
    public static boolean cancel(int appointmentId, int patientId, LocalDateTime now) {
        ObservableList<Appointment> appointments = GenericFileManager.readAll(Appointment.class, FILE);
        boolean removed = appointments.removeIf(a -> a.getId() == appointmentId && isFor(a.getPatientId(), patientId)
                && statusOf(a, now).equals("Upcoming"));
        if (removed) {
            GenericFileManager.writeAll(appointments, FILE);
            Bills.appointmentCancelled(appointmentId);
        }
        return removed;
    }

    public static String statusOf(Appointment a, LocalDateTime now) {
        if (a.isSeen()) return "Seen";
        if (startOf(a).isAfter(now)) return "Upcoming";
        return a.getAppointmentDate().equals(now.toLocalDate()) ? "Waiting" : "Missed";
    }

    private static LocalDateTime startOf(Appointment a) {
        return LocalDateTime.of(a.getAppointmentDate(), a.getAppointmentTime());
    }

    private static boolean isFor(Integer recordId, int id) {
        return recordId != null && recordId == id;
    }
}
