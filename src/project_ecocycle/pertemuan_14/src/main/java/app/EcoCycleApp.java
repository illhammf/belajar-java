package app;

import java.io.IOException;
import java.util.Locale;

import controller.KoneksiController;
import controller.UtamaController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Screen;
import javafx.stage.Stage;
import service.Layanan;
import util.FormatData;
import util.Tema;

// Class utama. Aplikasi memiliki dua tampilan besar:
//   1. koneksi.fxml : menghubungkan aplikasi dengan PostgreSQL
//   2. utama.fxml   : menu samping dan seluruh halaman EcoCycle
public class EcoCycleApp extends Application {

    private Scene scene;

    @Override
    public void start(Stage stage) throws IOException {

        // Membuat DatePicker memakai nama bulan dan hari berbahasa Indonesia
        Locale.setDefault(FormatData.INDONESIA);

        // Ukuran jendela menyesuaikan layar, agar tidak melebihi layar laptop
        Rectangle2D layar = Screen.getPrimary().getVisualBounds();

        scene = new Scene(new StackPane());
        tampilkanKoneksi(true);

        stage.setTitle("EcoCycle - Bank Sampah");
        stage.setWidth(Math.min(1280, layar.getWidth()));
        stage.setHeight(Math.min(800, layar.getHeight()));
        stage.setMinWidth(1180);
        stage.setMinHeight(660);
        stage.setScene(scene);
        stage.show();
    }

    // otomatis bernilai true ketika aplikasi baru dibuka: jika password sudah
    // tersimpan, aplikasi langsung terhubung tanpa menunggu tombol diklik.
    private void tampilkanKoneksi(boolean otomatis) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/koneksi.fxml"));
        gantiTampilan(loader.load());

        KoneksiController controller = loader.getController();
        controller.mulai(this::tampilkanUtama, otomatis);
    }

    private void tampilkanUtama(Layanan layanan) {

        try {
            FXMLLoader loader =
                new FXMLLoader(getClass().getResource("/fxml/utama.fxml"));
            gantiTampilan(loader.load());

            UtamaController controller = loader.getController();
            controller.mulai(layanan, this::gantiKoneksi);

        } catch (IOException e) {
            throw new IllegalStateException("Tampilan utama gagal dibuka.", e);
        }
    }

    private void gantiKoneksi() {

        try {
            tampilkanKoneksi(false);
        } catch (IOException e) {
            throw new IllegalStateException("Tampilan koneksi gagal dibuka.", e);
        }
    }

    // Jendelanya tetap sama, hanya isinya yang diganti
    private void gantiTampilan(Parent akar) {
        Tema.terapkan(akar);
        scene.setRoot(akar);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
