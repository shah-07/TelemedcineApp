package mainpackage.telemedicineapp.Imtia.Patient;

import java.io.Serializable;
import java.time.LocalDate;

public class Message implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int toId;
    private final String fromName, text;
    private final LocalDate date;

    public Message(int toId, String fromName, String text) {
        this.toId = toId;
        this.fromName = fromName;
        this.text = text;
        this.date = LocalDate.now();
    }

    public int getToId() { return toId; }
    public String getFromName() { return fromName; }
    public String getText() { return text; }
    public LocalDate getDate() { return date; }
}
