package util;

import java.util.Optional;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.Region;
import javafx.stage.Window;

// Dialog untuk pesan kesalahan dan konfirmasi
public final class KotakPesan {

    private KotakPesan() {
    }

    public static void kesalahan(Window pemilik, String judul, String isi) {
        siapkan(AlertType.ERROR, pemilik, judul, isi,
            new ButtonType("Tutup", ButtonData.CANCEL_CLOSE)).showAndWait();
    }

    // Tombol setuju diberi nama sesuai tindakannya, misalnya "Hapus",
    // sehingga pengguna tahu persis apa yang akan terjadi.
    public static boolean konfirmasi(Window pemilik, String judul, String isi,
                                     String namaTindakan) {

        ButtonType setuju = new ButtonType(namaTindakan, ButtonData.OK_DONE);
        ButtonType batal = new ButtonType("Batal", ButtonData.CANCEL_CLOSE);

        Alert alert = siapkan(
            AlertType.CONFIRMATION, pemilik, judul, isi, setuju, batal
        );
        alert.getDialogPane().lookupButton(setuju).getStyleClass().add("tombol-utama");

        Optional<ButtonType> jawaban = alert.showAndWait();

        return jawaban.isPresent() && jawaban.get() == setuju;
    }

    private static Alert siapkan(AlertType jenis, Window pemilik, String judul,
                                 String isi, ButtonType... tombol) {

        Alert alert = new Alert(jenis, isi, tombol);
        alert.initOwner(pemilik);
        alert.setTitle("EcoCycle");
        alert.setHeaderText(judul);
        alert.setGraphic(null);  // Judulnya sudah jelas tanpa ikon bawaan
        alert.getDialogPane().setPrefWidth(440);

        // Tinggi dialog mengikuti isinya, sehingga pesan panjang tidak terpotong
        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        Tema.terapkan(alert.getDialogPane());

        return alert;
    }
}
