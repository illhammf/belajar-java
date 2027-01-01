package _01_hello_javafx;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloJavaFX extends Application {

    @Override
    public void start(Stage stage) {

        // 1. Membuat komponen Label
        Label titleLabel = new Label("Hello, JavaFX!");

        Label descriptionLabel = new Label(
            "Selamat datang di pembelajaran JavaFX."
        );

        // 2. Membuat komponen Button
        Button button = new Button("Klik Saya");

        // 3. Menangani event ketika tombol diklik
        button.setOnAction(event -> {
            titleLabel.setText("Selamat Belajar JavaFX!");
            descriptionLabel.setText(
                "Kamu berhasil menjalankan aplikasi JavaFX."
            );
        });

        // 4. Membuat layout VBox
        VBox root = new VBox(15);

        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(
            titleLabel,
            descriptionLabel,
            button
        );

        // 5. Membuat Scene
        Scene scene = new Scene(root, 500, 300);

        // 6. Mengatur Stage
        stage.setTitle("Belajar JavaFX - Hello JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
