package controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.stage.Window;
import javafx.util.Duration;
import service.Layanan;
import util.Tema;

// Mengatur menu samping dan perpindahan halaman (utama.fxml)
public class UtamaController {

    @FXML private BorderPane akar;
    @FXML private ToggleGroup grupMenu;
    @FXML private Label labelJudul;
    @FXML private Label labelKeterangan;
    @FXML private Label labelDatabase;
    @FXML private Label labelNotifikasi;
    @FXML private CheckBox checkGelap;
    @FXML private BorderPane tempatHalaman;

    // Halaman yang sudah pernah dibuka disimpan di Map agar FXML-nya tidak
    // dibaca ulang dan isian form tidak hilang ketika berpindah halaman.
    private final Map<String, Halaman> daftarHalaman = new HashMap<>();

    private Layanan layanan;
    private Runnable saatGantiKoneksi;
    private SequentialTransition animasiNotifikasi;

    private record Halaman(Node tampilan, HalamanController controller) {
    }

    public void mulai(Layanan layanan, Runnable saatGantiKoneksi) {

        this.layanan = layanan;
        this.saatGantiKoneksi = saatGantiKoneksi;

        labelDatabase.setText(
            layanan.database().getPengaturan().namaDatabase() + " di "
            + layanan.database().getPengaturan().host()
        );
        checkGelap.setSelected(Tema.isGelap());

        siapkanNotifikasi();

        // Menu yang sedang aktif tidak boleh dilepas ketika diklik lagi
        grupMenu.selectedToggleProperty().addListener((nilai, lama, baru) -> {
            if (baru == null) {
                lama.setSelected(true);
            }
        });

        buka("beranda");
    }

    // ==========================================
    // PERPINDAHAN HALAMAN
    // ==========================================

    // Semua tombol menu memakai method ini. Nama file FXML yang dibuka
    // diambil dari userData, misalnya userData="nasabah".
    @FXML
    private void bukaMenu() {
        Toggle menu = grupMenu.getSelectedToggle();

        if (menu != null) {
            buka((String) menu.getUserData());
        }
    }

    public void buka(String nama) {
        buka(nama, controller -> { });
    }

    // persiapan dijalankan sebelum data dimuat, misalnya untuk memilih
    // nasabah tertentu pada halaman Saldo.
    public void buka(String nama, Consumer<HalamanController> persiapan) {

        Halaman halaman = daftarHalaman.computeIfAbsent(nama, this::muatHalaman);

        for (Toggle menu : grupMenu.getToggles()) {
            if (nama.equals(menu.getUserData())) {
                menu.setSelected(true);
                labelJudul.setText(((ToggleButton) menu).getText());
                labelKeterangan.setText(((ToggleButton) menu).getAccessibleText());
            }
        }

        tempatHalaman.setCenter(halaman.tampilan());
        persiapan.accept(halaman.controller());
        halaman.controller().muatData();
    }

    private Halaman muatHalaman(String nama) {

        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/" + nama + ".fxml")
            );
            Parent tampilan = loader.load();

            HalamanController controller = loader.getController();
            controller.hubungkan(layanan, this);

            return new Halaman(tampilan, controller);

        } catch (IOException e) {
            throw new IllegalStateException("Halaman " + nama + " gagal dibuka.", e);
        }
    }

    // ==========================================
    // NOTIFIKASI, TEMA, DAN KONEKSI
    // ==========================================

    private void siapkanNotifikasi() {

        PauseTransition tampil = new PauseTransition(Duration.seconds(2.5));
        FadeTransition memudar =
            new FadeTransition(Duration.millis(300), labelNotifikasi);
        memudar.setFromValue(1);
        memudar.setToValue(0);

        animasiNotifikasi = new SequentialTransition(tampil, memudar);
        animasiNotifikasi.setOnFinished(event -> labelNotifikasi.setVisible(false));
    }

    // Pesan singkat setelah data berhasil disimpan. Hilang dengan sendirinya,
    // sehingga petugas tidak perlu menutup dialog setiap kali mencatat.
    public void beriTahu(String pesan) {
        animasiNotifikasi.stop();
        labelNotifikasi.setText(pesan);
        labelNotifikasi.setOpacity(1);
        labelNotifikasi.setVisible(true);
        animasiNotifikasi.playFromStart();
    }

    @FXML
    private void ubahTema() {
        Tema.setGelap(checkGelap.isSelected());
        Tema.terapkan(akar);
    }

    @FXML
    private void gantiKoneksi() {
        saatGantiKoneksi.run();
    }

    Window jendela() {
        return akar.getScene() == null ? null : akar.getScene().getWindow();
    }
}
