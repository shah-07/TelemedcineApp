package mainpackage.telemedicineapp.Ashik.ITAdmin;

import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ReplyFAQSViewController {

    @FXML
    private TableView<ReplyFAQSView> faqTV;
    @FXML
    private TextArea questionTA;
    @FXML
    private TextArea answerTA;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        Screens.addColumn(faqTV, "Date", 100, ReplyFAQSView::getDate);
        Screens.addColumn(faqTV, "Question", 380, ReplyFAQSView::getQuestion);
        Screens.addColumn(faqTV, "Status", 105, ReplyFAQSView::getStatus);
        faqTV.setItems(GenericFileManager.readAll(ReplyFAQSView.class, "FAQ.bin"));
        faqTV.getSelectionModel().selectedItemProperty().addListener((obs, oldQuestion, question) -> {
            questionTA.setText(question.getQuestion());
            answerTA.setText(question.getAnswer());
        });
        questionTA.setEditable(false);
    }

    @FXML
    public void submitButtonOnAction(ActionEvent actionEvent) {
        ReplyFAQSView selected = faqTV.getSelectionModel().getSelectedItem();
        if (selected == null || answerTA.getText() == null || answerTA.getText().isBlank()) {
            messageLabel.setText("Please select a question and enter an answer");
            return;
        }
        selected.setAnswer(answerTA.getText().trim());
        selected.setStatus("Answered");
        GenericFileManager.writeAll(faqTV.getItems(), "FAQ.bin");
        faqTV.refresh();
        messageLabel.setText("Answer saved. Everyone can see it now.");
    }
}
