package mainpackage.telemedicineapp.telemedicineapp;

import mainpackage.telemedicineapp.Ashik.ITAdmin.ViewAndExportSystemLogsView;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// Saves tables and texts as files in the "exports" folder
public class Export {

    // Each row is a list of values. The first row holds the column names. Returns where the file was saved.
    public static String csv(String fileName, List<List<Object>> rows) throws IOException {
        Path file = file(fileName);
        Files.write(file, rows.stream().map(row -> row.stream()
                .map(value -> "\"" + String.valueOf(value).replace("\"", "\"\"") + "\"")
                .collect(Collectors.joining(","))).toList());
        return file.toString();
    }

    public static String pdf(String fileName, String title, List<String> lines) throws IOException {
        Path file = file(fileName);
        try (Document document = new Document(new PdfDocument(new PdfWriter(file.toString())))) {
            document.add(new Paragraph(title).setFontSize(18));
            for (String line : lines) {
                document.add(new Paragraph(line));
            }
        }
        return file.toString();
    }

    public static List<List<Object>> logRows(List<ViewAndExportSystemLogsView> logs) {
        Stream<List<Object>> rows = logs.stream().map(l -> List.of(l.getDate(), l.getActionType(), l.getUser(), l.getDescription()));
        return Stream.concat(Stream.of(List.<Object>of("Date", "Action Type", "User", "Description")), rows).toList();
    }

    // The same rows as plain lines, for a PDF
    public static List<String> lines(List<List<Object>> rows) {
        return rows.stream().map(row -> row.stream().map(String::valueOf).collect(Collectors.joining("  |  "))).toList();
    }

    private static Path file(String fileName) throws IOException {
        return Files.createDirectories(GenericFileManager.dataFile("exports")).resolve(fileName);
    }
}
