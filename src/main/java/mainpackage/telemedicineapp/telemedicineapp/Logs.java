package mainpackage.telemedicineapp.telemedicineapp;

import mainpackage.telemedicineapp.Ashik.ITAdmin.ViewAndExportSystemLogsView;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.List;

// Remembers what happened in the app. The CEO and the IT Admin can read it.
public class Logs {
    private static final String FILE = "Log.bin";

    public static List<ViewAndExportSystemLogsView> all() {
        return GenericFileManager.readAll(ViewAndExportSystemLogsView.class, FILE);
    }

    public static void add(String type, String description) {
        String user = Session.getUser() == null ? "Guest" : Session.getUser().getName();
        ObservableList<ViewAndExportSystemLogsView> logs = GenericFileManager.readAll(ViewAndExportSystemLogsView.class, FILE);
        logs.add(new ViewAndExportSystemLogsView(LocalDate.now(), type, user, description));
        GenericFileManager.writeAll(logs, FILE);
    }

    // An empty date or text means "any"
    public static List<ViewAndExportSystemLogsView> find(LocalDate from, LocalDate to, String type, String user) {
        return all().stream()
                .filter(l -> from == null || !l.getDate().isBefore(from))
                .filter(l -> to == null || !l.getDate().isAfter(to))
                .filter(l -> type.isEmpty() || l.getActionType().equals(type))
                .filter(l -> l.getUser().toLowerCase().contains(user.toLowerCase()))
                .toList();
    }
}
