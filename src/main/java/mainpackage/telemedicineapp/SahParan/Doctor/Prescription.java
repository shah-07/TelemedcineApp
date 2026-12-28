package mainpackage.telemedicineapp.SahParan.Doctor;

import java.io.Serializable;
import java.time.*;
import java.util.ArrayList;

public class Prescription implements Serializable {
    private static final long serialVersionUID = 8368389538567042865L;

    private String name, gender, notes, diagnosis;
    private ArrayList<String> medicines;
    private int age;
    private LocalDate date;
    private LocalTime time;
    private boolean prescribed = false;
    private Integer doctorId, patientId; // empty on records made before patients had accounts
    private String doctorName;
    private boolean dispensed; // the pharmacist has given the medicines
    private int rating; // 1 to 5 from the patient, 0 means not rated

    public Prescription(String name, String gender, int age, ArrayList<String> medicines, String diagnosis, LocalDate date, LocalTime time, String notes) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.medicines = new ArrayList<String>(medicines);
        this.diagnosis = diagnosis;
        this.date = date;
        this.time = time;
        this.notes = notes;
    }

    public Integer getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Integer doctorId) {
        this.doctorId = doctorId;
    }

    public Integer getPatientId() {
        return patientId;
    }

    public void setPatientId(Integer patientId) {
        this.patientId = patientId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public ArrayList<String> getMedicines() {
        return medicines;
    }

    public void setMedicines(ArrayList<String> medicines) {
        this.medicines = medicines;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isPrescribed() {
        return prescribed;
    }

    public void setPrescribed(boolean prescribed) {
        this.prescribed = prescribed;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotesString (String notes) {
        this.notes = notes;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getName() {
        return name;
    }


    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public boolean isDispensed() {
        return dispensed;
    }

    public void setDispensed(boolean dispensed) {
        this.dispensed = dispensed;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
}
