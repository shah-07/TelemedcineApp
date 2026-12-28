package mainpackage.telemedicineapp.telemedicineapp;

import mainpackage.telemedicineapp.SahParan.Doctor.DummyObjectCreator;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplicationClass extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Any mistake a screen does not catch itself, such as a badly typed time, ends up here
        Thread.currentThread().setUncaughtExceptionHandler((thread, error) -> {
            error.printStackTrace();
            Platform.runLater(() -> new Alert(Alert.AlertType.ERROR,
                    "Please check what you entered. Times should look like 09:00 and numbers should have digits only.").showAndWait());
        });
        //FXMLLoader fxmlLoader = new FXMLLoader(MainApplicationClass.class.getResource("/mainpackage/telemedicineapp/SahParan/LabTechnician/labTechnicianDashboardView.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplicationClass.class.getResource("/mainpackage/telemedicineapp/telemedicineapp/loginView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Telemedicine App");
        stage.setScene(scene);
        stage.show();
        DummyObjectCreator d = new DummyObjectCreator();
        d.createDummyObjects();
        Accounts.hashPlainPasswords();
    }

    public static void main(String[] args) {launch();
    }
}