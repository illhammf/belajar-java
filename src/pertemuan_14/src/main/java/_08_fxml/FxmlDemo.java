package _08_fxml;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FxmlDemo extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        // FXMLLoader membaca file FXML, lalu membuat komponen dan controller-nya
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/fxml/setoran.fxml")
        );
        Parent root = loader.load();

        stage.setTitle("Belajar JavaFX - FXML");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
