package mainpackage.telemedicineapp.telemedicineapp;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.util.function.Function;

// Small helpers used by many screens
public class Screens {

    // Shows a screen in the empty area next to the menu of a dashboard
    public static void show(AnchorPane area, String fxmlFile) throws IOException {
        Node screen = FXMLLoader.load(Screens.class.getResource(fxmlFile));
        area.getChildren().setAll(screen);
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
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN); // fill the whole width
    }
}
