package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.collections.ObservableList;

import java.util.List;

public class Messages {
    private static final String FILE = "Message.bin";

    // Sends a message from the person who is logged in
    public static void send(int toId, String text) {
        ObservableList<Message> messages = GenericFileManager.readAll(Message.class, FILE);
        messages.add(new Message(toId, Session.getUser().getName(), text));
        GenericFileManager.writeAll(messages, FILE);
    }

    public static List<Message> forUser(int userId) {
        return GenericFileManager.readAll(Message.class, FILE).stream().filter(m -> m.getToId() == userId).toList();
    }
}
