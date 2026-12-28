package mainpackage.telemedicineapp.telemedicineapp;

import mainpackage.telemedicineapp.Ashik.ITAdmin.AccessControlSettingsView;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

import java.util.function.Predicate;

// What each role may do. The IT Admin changes this on the Access Control screen.
public class Permissions {
    public static final String GUEST = "Guest User";
    private static final String FILE = "AccessControl.bin";

    // Everything is allowed until the IT Admin saves something else
    public static AccessControlSettingsView forRole(String role) {
        for (AccessControlSettingsView settings : GenericFileManager.readAll(AccessControlSettingsView.class, FILE)) {
            if (settings.getRole().equals(role)) return settings;
        }
        return new AccessControlSettingsView(role, true, true, true, true, true);
    }

    public static void save(AccessControlSettingsView settings) {
        ObservableList<AccessControlSettingsView> all = GenericFileManager.readAll(AccessControlSettingsView.class, FILE);
        all.removeIf(s -> s.getRole().equals(settings.getRole()));
        all.add(settings);
        GenericFileManager.writeAll(all, FILE);
    }

    // Example: if (!Permissions.check(AccessControlSettingsView::isCanViewReport)) return;
    public static boolean check(Predicate<AccessControlSettingsView> permission) {
        User user = Session.getUser();
        String role = user == null ? GUEST : Accounts.Role.of(user.getId()).toString();
        if (permission.test(forRole(role))) return true;
        Alert alert = new Alert(Alert.AlertType.WARNING, "The IT Admin has turned this off for your role.");
        alert.setHeaderText(null);
        alert.showAndWait();
        return false;
    }
}
