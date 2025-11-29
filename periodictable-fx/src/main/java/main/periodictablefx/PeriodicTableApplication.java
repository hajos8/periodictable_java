package main.periodictablefx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class PeriodicTableApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PeriodicTableApplication.class.getResource("PeriodicTable-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1200, 550);
        stage.setTitle("Periodic Table");
        stage.setScene(scene);
        stage.show();
    }
}
