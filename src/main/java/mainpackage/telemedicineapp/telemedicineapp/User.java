package mainpackage.telemedicineapp.telemedicineapp;

import java.io.Serializable;
import java.time.LocalDate;
public abstract class User implements Serializable {
    private static final long serialVersionUID = -4444153509171675937L;

    private final String name;
    private String password;
    private final int id;
    private final LocalDate dateOfBirth;
    private final LocalDate createdOn = LocalDate.now(); // empty on older accounts
    private boolean turnedOff, mustChangePassword; // both false on accounts saved before these existed

    public User(String name, int id, String password, LocalDate dateOfBirth) {
        this.name = name;
        this.id = id;
        this.password = password;
        this.dateOfBirth = dateOfBirth;
    }

    public boolean isTurnedOff() {
        return turnedOff;
    }

    public void setTurnedOff(boolean turnedOff) {
        this.turnedOff = turnedOff;
    }

    public boolean mustChangePassword() {
        return mustChangePassword;
    }

    public void setMustChangePassword(boolean mustChangePassword) {
        this.mustChangePassword = mustChangePassword;
    }

    // Shown in lists where someone chooses a person
    @Override
    public String toString() {
        return name + " (" + id + ")";
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDate getCreatedOn() {
        return createdOn;
    }
}
