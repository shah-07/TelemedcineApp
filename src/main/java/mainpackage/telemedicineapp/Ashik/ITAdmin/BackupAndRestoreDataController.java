package mainpackage.telemedicineapp.Ashik.ITAdmin;

import mainpackage.telemedicineapp.telemedicineapp.Backups;
import mainpackage.telemedicineapp.telemedicineapp.Logs;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.time.LocalDateTime;

public class BackupAndRestoreDataController {

    @FXML
    private TextField lastBackupTF;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() throws IOException {
        lastBackupTF.setEditable(false);
        showLastBackup();
    }

    private void showLastBackup() throws IOException {
        LocalDateTime last = Backups.lastBackup();
        lastBackupTF.setText(last == null ? "No backup yet" : last.toLocalDate() + " " + last.toLocalTime().withNano(0));
    }

    @FXML
    public void backupButtonOnAction(ActionEvent event) throws IOException {
        Backups.backUp();
        Logs.add("Backup", "Backup made");
        showLastBackup();
        messageLabel.setText("All data was copied to the backup folder");
    }

    @FXML
    public void restoreButtonOnAction(ActionEvent event) throws IOException {
        if (Backups.lastBackup() == null) {
            messageLabel.setText("There is no backup yet");
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Go back to the last backup? Changes made after it are lost.", ButtonType.YES, ButtonType.NO);
        alert.setHeaderText("Restore data");
        if (alert.showAndWait().filter(b -> b == ButtonType.YES).isEmpty()) return;
        Backups.restore();
        Logs.add("Backup", "Backup restored");
        messageLabel.setText("Data restored");
    }
}
