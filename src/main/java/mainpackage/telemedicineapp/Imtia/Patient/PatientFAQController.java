package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.Ashik.ITAdmin.ReplyFAQSView;
import mainpackage.telemedicineapp.SahParan.Doctor.GenericFileManager;
import mainpackage.telemedicineapp.telemedicineapp.Screens;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;

public class PatientFAQController {

    @FXML
    private TableView<ReplyFAQSView> faqTV;
    @FXML
    private TextArea answerTA;
    @FXML
    private TextField questionTF;
    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        Screens.addColumn(faqTV, "Question (click one to see the answer)", 590, ReplyFAQSView::getQuestion);
        faqTV.setItems(GenericFileManager.readAll(ReplyFAQSView.class, "FAQ.bin").filtered(q -> q.getStatus().equals("Answered")));
        faqTV.getSelectionModel().selectedItemProperty().addListener((obs, oldQuestion, question) ->
                answerTA.setText(question == null ? "" : question.getAnswer()));
        answerTA.setEditable(false);
    }

    @FXML
    public void sendButtonOA(ActionEvent actionEvent) {
        if (questionTF.getText().isBlank()) {
            messageLabel.setText("Please enter a question");
            return;
        }
        ObservableList<ReplyFAQSView> questions = GenericFileManager.readAll(ReplyFAQSView.class, "FAQ.bin");
        questions.add(new ReplyFAQSView(questionTF.getText().trim(), LocalDate.now(), "Pending", null));
        GenericFileManager.writeAll(questions, "FAQ.bin");
        questionTF.clear();
        messageLabel.setText("Question sent. It appears in the list when it is answered.");
    }
}
