package mainpackage.telemedicineapp.telemedicineapp;

import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import java.io.IOException;
import java.nio.file.*;
import java.time.*;

// Keeps one copy of every data file in the "backup" folder
public class Backups {

    public static void backUp() throws IOException {
        Files.createDirectories(folder());
        copyDataFiles(GenericFileManager.dataFile(""), folder());
    }

    public static void restore() throws IOException {
        if (lastBackup() == null) throw new IOException("There is no backup yet");
        copyDataFiles(folder(), GenericFileManager.dataFile(""));
    }

    // Returns null when there is no backup yet
    public static LocalDateTime lastBackup() throws IOException {
        LocalDateTime last = null;
        if (!Files.exists(folder())) return null;
        try (DirectoryStream<Path> files = Files.newDirectoryStream(folder(), "*.bin")) {
            for (Path file : files) {
                LocalDateTime time = LocalDateTime.ofInstant(Files.getLastModifiedTime(file).toInstant(), ZoneId.systemDefault());
                if (last == null || time.isAfter(last)) last = time;
            }
        }
        return last;
    }

    private static Path folder() {
        return GenericFileManager.dataFile("backup");
    }

    private static void copyDataFiles(Path from, Path to) throws IOException {
        try (DirectoryStream<Path> files = Files.newDirectoryStream(from, "*.bin")) {
            for (Path file : files) {
                Files.copy(file, to.resolve(file.getFileName()), StandardCopyOption.REPLACE_EXISTING);
            }
        }
    }
}
