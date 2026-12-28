package mainpackage.telemedicineapp.Tasfia.GuestUser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert;

public class ViewHealthArticleController {

    @FXML
    private TableView<HealthArticle> listOfArticleTableView;

    @FXML
    private TableColumn<HealthArticle, String> listOfArticleTableCol;

    @FXML
    private TextArea shortDescriptionTextArea;

    @FXML
    private TextField searchTextField;

    private ObservableList<HealthArticle> articles;

    @FXML
    public void initialize() {
        // TableColumn setup
        listOfArticleTableCol.setCellValueFactory(new PropertyValueFactory<>("title"));

        // Sample articles
        articles = FXCollections.observableArrayList(
                new HealthArticle("Healthy Eating", "Tips for balanced diet", "Fill half of your plate with vegetables and fruit. Choose whole grains, drink enough water, and keep sugar and salt low."),
                new HealthArticle("Exercise Benefits", "Why exercise is important", "Try to move for 30 minutes on most days. Walking, cycling or swimming helps your heart, your sleep and your mood."),
                new HealthArticle("Mental Health", "How to reduce stress", "Sleep well, take short breaks and talk to people you trust. If you feel low for more than two weeks, please see a doctor.")
        );

        listOfArticleTableView.setItems(articles);

        // Show short description on row selection
        listOfArticleTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                shortDescriptionTextArea.setText(newSelection.getShortDescription());
            }
        });
    }

    @FXML
    public void readMoreButtonOnAction(ActionEvent actionEvent) {
        HealthArticle selected = listOfArticleTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle(selected.getTitle());
            alert.setHeaderText("Full Article Content");
            alert.setContentText(selected.getFullContent());
            alert.showAndWait();
        }
    }

    @FXML
    public void shareButtonOnAction(ActionEvent actionEvent) {
        HealthArticle selected = listOfArticleTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            // Simple share simulation
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Share Article");
            alert.setHeaderText(null);
            alert.setContentText("Article \"" + selected.getTitle() + "\" shared successfully!");
            alert.showAndWait();
        }
    }
}
