package mainpackage.telemedicineapp.Ashik.ITAdmin;

import mainpackage.telemedicineapp.telemedicineapp.Accounts;
import mainpackage.telemedicineapp.telemedicineapp.Logs;
import mainpackage.telemedicineapp.telemedicineapp.Session;
import mainpackage.telemedicineapp.telemedicineapp.User;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ManageUserAccountViewController {
    private static final String ALL_ROLES = "All roles";

    @FXML
    private ComboBox<String> roleComboBox;
    @FXML
    private TextField searchTextField;
    @FXML
    private TableView<User> userManagementTableView;
    @FXML
    private TableColumn<User, Integer> idCol;
    @FXML
    private TableColumn<User, String> nameCol;
    @FXML
    private TableColumn<User, String> roleCol;
    @FXML
    private TableColumn<User, String> statusCol;
    @FXML
    private Label successMessageLabel;
    @FXML
    private Label errorMessageLabel;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        roleCol.setCellValueFactory(cell -> new SimpleStringProperty(roleOf(cell.getValue())));
        statusCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().isTurnedOff() ? "Turned off" : "Active"));
        userManagementTableView.setPlaceholder(new Label("No accounts found"));

        roleComboBox.getItems().add(ALL_ROLES);
        for (Accounts.Role role : Accounts.Role.values()) {
            roleComboBox.getItems().add(role.toString());
        }
        roleComboBox.setValue(ALL_ROLES);
        roleComboBox.valueProperty().addListener((obs, oldValue, newValue) -> showUsers());
        searchTextField.textProperty().addListener((obs, oldValue, newValue) -> showUsers());
        showUsers();
    }

    private static String roleOf(User user) {
        return Accounts.Role.of(user.getId()).toString();
    }

    private void showUsers() {
        String role = roleComboBox.getValue();
        String search = searchTextField.getText().trim().toLowerCase();
        userManagementTableView.setItems(FXCollections.observableArrayList(Accounts.all().stream()
                .filter(u -> role.equals(ALL_ROLES) || role.equals(roleOf(u)))
                .filter(u -> u.getName().toLowerCase().contains(search) || Integer.toString(u.getId()).contains(search))
                .toList()));
    }

    // Returns the selected account, or null after asking the admin to choose one
    private User selectedUser() {
        successMessageLabel.setText("");
        errorMessageLabel.setText("");
        User user = userManagementTableView.getSelectionModel().getSelectedItem();
        if (user == null) {
            errorMessageLabel.setText("Please select an account first");
        }
        return user;
    }

    private boolean confirmed(String header, String question) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, question, ButtonType.YES, ButtonType.NO);
        alert.setHeaderText(header);
        return alert.showAndWait().filter(b -> b == ButtonType.YES).isPresent();
    }

    @FXML
    public void resetPasswordButtonOnAction(ActionEvent actionEvent) {
        User user = selectedUser();
        if (user == null || !confirmed("Reset password", "Reset the password of " + user.getName() + "? The current password will stop working.")) return;

        ProfileCreateForUserViewController.showNewPassword("Password reset for " + user.getName(), Accounts.resetPassword(user.getId()));
        Logs.add("Account", "Password reset for " + user.getName());
        successMessageLabel.setText("Password reset for " + user.getName());
        showUsers();
    }

    @FXML
    public void toggleUserStatus(ActionEvent actionEvent) {
        User user = selectedUser();
        if (user == null) return;
        boolean turnOff = !user.isTurnedOff();
        if (turnOff && !confirmed("Turn off account", "Turn off the account of " + user.getName() + "? They will not be able to log in.")) return;

        try {
            Accounts.setTurnedOff(user.getId(), turnOff, Session.getAdmin().getId());
            Logs.add("Account", user.getName() + (turnOff ? " turned off" : " turned on"));
            successMessageLabel.setText(user.getName() + (turnOff ? " is now turned off" : " is now active"));
        } catch (IllegalArgumentException e) {
            errorMessageLabel.setText(e.getMessage());
        }
        showUsers();
    }
}
