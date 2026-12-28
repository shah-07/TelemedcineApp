package mainpackage.telemedicineapp.Tasfia.GuestUser;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class GetPrivacyInfoController {

    @FXML
    private TextArea privacyDocTextArea;

    // Sample privacy policy text
    private final String privacyPolicyText = "Privacy Policy:\n\n" +
            "1. We value your privacy and do not share your personal information.\n" +
            "2. Passwords are stored as hashes. Data stays on this computer.\n" +
            "3. Transactions and medical records are confidential.\n" +
            "4. You can ask the IT Admin to turn off your account at any time.";

    @FXML
    public void initialize() {

        privacyDocTextArea.setText("Click the 'Privacy Policy' button to view details.");
    }

    @FXML
    public void privacyPolicyButtonOnAction(ActionEvent actionEvent) {
        // Display the privacy policy in the TextArea
        privacyDocTextArea.setText(privacyPolicyText);
    }
}

