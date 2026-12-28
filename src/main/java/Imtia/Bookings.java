package Imtia;

import javafx.collections.ObservableList;
import mainpackage.telemedicineapp.Doctor.Doctor;
import mainpackage.telemedicineapp.Doctor.GenericFileManager;

import java.time.*;
import java.util.*;

public class Bookings {
    private static final String FILE = "Appointment.bin";
    private static final LocalTime FIRST_TIME = LocalTime.of(9, 0);
    private static final LocalTime LAST_TIME = LocalTime.of(17, 0);
    private static final int MINUTES = 30;
    private static final int FEE = 500;

    // Times on that day when both the doctor and the patient are free
    public static List<LocalTime> freeTimes(int doctorId, int patientId, LocalDate date, LocalDateTime now) {
        List<Appointment> appointments = GenericFileManager.readAll(Appointment.class, FILE);
        List<LocalTime> free = new ArrayList<>();
        for (LocalTime time = FIRST_TIME; !time.isAfter(LAST_TIME); time = time.plusMinutes(MINUTES)) {
            LocalDateTime start = date.atTime(time);
            boolean taken = appointments.stream()
                    .filter(a -> isFor(a.getDoctorId(), doctorId) || isFor(a.getPatientId(), patientId))
                    .anyMatch(a -> Duration.between(startOf(a), start).abs().toMinutes() < MINUTES);
            if (start.isAfter(now) && !taken) free.add(time);
        }
        return free;
    }

    // Throws IllegalStateException when the time is no longer free
    public static Appointment book(Patient patient, Doctor doctor, LocalDate date, LocalTime time, String reason, LocalDateTime now) {
        if (!freeTimes(doctor.getId(), patient.getId(), date, now).contains(time)) {
            throw new IllegalStateException("That time is no longer free. Please choose another.");
        }
        ObservableList<Appointment> appointments = GenericFileManager.readAll(Appointment.class, FILE);
        int id = appointments.stream().mapToInt(Appointment::getId).max().orElse(0) + 1;
        Appointment appointment = new Appointment(patient.getName(), patient.getGender(), reason, id, patient.getAge(), FEE, date, time);
        appointment.setDoctorId(doctor.getId());
        appointment.setDoctorName(doctor.getName());
        appointment.setPatientId(patient.getId());
        appointments.add(appointment);
        GenericFileManager.writeAll(appointments, FILE);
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
        if (removed) GenericFileManager.writeAll(appointments, FILE);
        return removed;
    }

    public static String statusOf(Appointment a, LocalDateTime now) {
        if (a.isSeen()) return "Seen";
        return startOf(a).isAfter(now) ? "Upcoming" : "Not seen";
    }

    private static LocalDateTime startOf(Appointment a) {
        return LocalDateTime.of(a.getAppointmentDate(), a.getAppointmentTime());
    }

    private static boolean isFor(Integer recordId, int id) {
        return recordId != null && recordId == id;
    }
}
