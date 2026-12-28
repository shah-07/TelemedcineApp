package mainpackage.telemedicineapp.telemedicineapp;

import mainpackage.telemedicineapp.Doctor.DummyObjectCreator;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplicationClass extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        //FXMLLoader fxmlLoader = new FXMLLoader(MainApplicationClass.class.getResource("/mainpackage/telemedicineapp/LabTechnician/labTechnicianDashboardView.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplicationClass.class.getResource("/mainpackage.telemedicineapp/loginView.fxml"));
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