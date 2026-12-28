package mainpackage.telemedicineapp.Imtia.Patient;

import mainpackage.telemedicineapp.telemedicineapp.Screens;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MessagesController {

    @FXML
    private TableView<Message> messagesTV;
    @FXML
    private TextArea textTA;

    @FXML
    public void initialize() {
        Screens.addColumn(messagesTV, "Date", 95, Message::getDate);
        Screens.addColumn(messagesTV, "From", 140, Message::getFromName);
        Screens.addColumn(messagesTV, "Message", 300, Message::getText);
        messagesTV.setPlaceholder(new Label("You have no messages"));
        messagesTV.setItems(FXCollections.observableArrayList(Messages.forUser(Session.getUser().getId())));
        messagesTV.getSelectionModel().selectedItemProperty().addListener((obs, oldMessage, message) -> textTA.setText(message.getText()));
        textTA.setEditable(false);
    }
}
