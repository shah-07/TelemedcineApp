package mainpackage.telemedicineapp.Tasfia.Accountant;

import mainpackage.telemedicineapp.telemedicineapp.Export;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExportTransactionDataController {

    @FXML
    private ComboBox<String> typeCB;
    @FXML
    private TableView<TransactionRecord> transactionsTV;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        Screens.addColumn(transactionsTV, "Bill", 100, TransactionRecord::getId);
        Screens.addColumn(transactionsTV, "Type", 150, TransactionRecord::getType);
        Screens.addColumn(transactionsTV, "Amount", 150, TransactionRecord::getAmount);
        Screens.addColumn(transactionsTV, "Date", 190, TransactionRecord::getDate);
        transactionsTV.setPlaceholder(new Label("No transactions yet"));
        typeCB.getItems().addAll("All", "Income", "Refund", "Payout");
        typeCB.valueProperty().addListener((obs, oldType, type) -> transactionsTV.setItems(FXCollections.observableArrayList(
                Bills.transactions().stream().filter(t -> type.equals("All") || type.equals(t.getType())).toList())));
        typeCB.setValue("All");
    }

    private List<List<Object>> rows() {
        List<List<Object>> rows = new ArrayList<>();
        rows.add(List.of("Bill", "Type", "Amount", "Date"));
        for (TransactionRecord t : transactionsTV.getItems()) {
            rows.add(List.of(t.getId(), t.getType(), t.getAmount(), t.getDate()));
        }
        return rows;
    }

    @FXML
    public void csvButtonOnAction(ActionEvent actionEvent) throws IOException {
        messageLabel.setText("Saved to " + Export.csv("transactions.csv", rows()));
    }

    @FXML
    public void pdfButtonOnAction(ActionEvent actionEvent) throws IOException {
        messageLabel.setText("Saved to " + Export.pdf("transactions.pdf", "Transactions", Export.lines(rows())));
    }
}
