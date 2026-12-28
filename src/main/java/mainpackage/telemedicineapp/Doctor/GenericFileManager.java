package mainpackage.telemedicineapp.Doctor;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.*;
import java.nio.file.*;

public class GenericFileManager {

    // Data files live in the folder the app runs from. Tests point this somewhere else.
    public static Path dataFile(String fileName) {
        return Path.of(System.getProperty("telemedicine.data", ""), fileName);
    }


    public static <T> ObservableList<T> readAll(Class<T> clazz, String fileName) {
        ObservableList<T> list = FXCollections.observableArrayList();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(dataFile(fileName).toFile()))) {
            while (true) {
                try {
                    Object obj = ois.readObject();
                    if (clazz.isInstance(obj)) {
                        list.add(clazz.cast(obj));
                    }
                } catch (EOFException eof) {
                    break; // reached end of file
                }
            }
        } catch (FileNotFoundException e) {
            // No file yet — ignore
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            setAsideUnreadableFile(list, fileName);
        }

        return list;
    }

    // Keeps a copy of a file we cannot read, so a later save never overwrites it.
    // Records that were read before the error stay in the original file.
    private static <T> void setAsideUnreadableFile(ObservableList<T> readableRecords, String fileName) {
        Path backup = dataFile(fileName + ".unreadable-" + System.currentTimeMillis());
        try {
            Files.move(dataFile(fileName), backup);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not back up unreadable file " + fileName, e);
        }
        System.err.println(fileName + " could not be read. It was kept as " + backup);
        if (!readableRecords.isEmpty()) {
            writeAll(readableRecords, fileName);
        }
    }


    public static <T> void writeAll(ObservableList<T> list, String fileName) {
        // Write to a temporary file first, so a failed save cannot destroy the existing data
        Path temp = dataFile(fileName + ".tmp");
        try {
            try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(temp))) {
                for (T obj : list) {
                    oos.writeObject(obj);
                }
            }
            Files.move(temp, dataFile(fileName), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not save " + fileName, e);
        }
    }


    public static <T> void append(T object, String fileName) {
        try {
            File file = dataFile(fileName).toFile();
            boolean append = file.exists();
            ObjectOutputStream oos;

            if (append) {
                oos = new AppendableObjectOutputStream(new FileOutputStream(file, true));
            } else {
                oos = new ObjectOutputStream(new FileOutputStream(file, true));
            }

            oos.writeObject(object);
            oos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}