package mainpackage.telemedicineapp.telemedicineapp;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.function.Function;

// Small helpers used by many screens
public class Screens {

    // Opens a screen in its own window. Close the window to go back to the dashboard.
    public static void open(String fxmlFile, String title) throws IOException {
        Parent root = FXMLLoader.load(Screens.class.getResource(fxmlFile));
        Stage stage = new Stage();
        stage.setTitle(title);
        stage.setScene(new Scene(root));
        stage.show();
    }

    // Adds a column that shows one value of each record
    public static <T> void addColumn(TableView<T> table, String title, double width, Function<T, Object> value) {
        TableColumn<T, String> column = new TableColumn<>(title);
        column.setPrefWidth(width);
        column.setCellValueFactory(cell -> {
            Object text = value.apply(cell.getValue());
            return new SimpleStringProperty(text == null ? "" : text.toString());
        });
        table.getColumns().add(column);
    }
}
