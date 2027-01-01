package controller;

import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.function.Consumer;

import database.BerkasPengaturan;
import database.Database;
import database.PengaturanDatabase;
import exception.DatabaseException;
import exception.ValidasiException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import service.Layanan;
import util.TugasLatar;

// Mengatur halaman koneksi ke PostgreSQL (koneksi.fxml)
public class KoneksiController {

    // Kode PostgreSQL ketika database yang dituju belum dibuat
    private static final String DATABASE_TIDAK_ADA = "3D000";

    @FXML private TextField fieldHost;
    @FXML private TextField fieldPort;
    @FXML private TextField fieldDatabase;
    @FXML private TextField fieldPengguna;
    @FXML private PasswordField fieldPassword;
    @FXML private CheckBox checkIngat;
    @FXML private Label labelPesan;
    @FXML private Button tombolHubungkan;
    @FXML private Button tombolBuatDatabase;

    private final BerkasPengaturan berkas = new BerkasPengaturan();
    private Consumer<Layanan> saatTerhubung;

    // saatTerhubung adalah aksi yang dijalankan setelah koneksi berhasil
    public void mulai(Consumer<Layanan> saatTerhubung, boolean otomatis) {

        this.saatTerhubung = saatTerhubung;

        PengaturanDatabase tersimpan = berkas.baca();
        fieldHost.setText(tersimpan.host());
        fieldPort.setText(String.valueOf(tersimpan.port()));
        fieldDatabase.setText(tersimpan.namaDatabase());
        fieldPengguna.setText(tersimpan.pengguna());
        fieldPassword.setText(tersimpan.password());

        if (otomatis && !tersimpan.password().isEmpty()) {
            hubungkan();
        } else {
            fieldPassword.requestFocus();
        }
    }

    @FXML
    private void hubungkan() {
        proses("Menghubungkan ke PostgreSQL...", false);
    }

    @FXML
    private void buatDatabase() {
        proses("Membuat database...", true);
    }

    private void proses(String pesan, boolean buatDulu) {

        PengaturanDatabase pengaturan;

        try {
            pengaturan = bacaForm();
        } catch (ValidasiException e) {
            tampilkanPesan(e.getMessage(), true);
            return;
        }

        Callable<Layanan> pekerjaan = () -> {
            Database database = new Database(pengaturan);

            if (buatDulu) {
                database.buatDatabase();
            }

            // Sekaligus menguji koneksi: gagal di sini berarti belum terhubung
            database.siapkanTabel();
            return Layanan.buat(database);
        };

        aturSibuk(true);
        tampilkanPesan(pesan, false);

        TugasLatar.jalankan(
            pekerjaan,
            layanan -> {
                simpanPengaturan(pengaturan);
                saatTerhubung.accept(layanan);
            },
            this::tampilkanGagal
        );
    }

    private PengaturanDatabase bacaForm() {

        int port;

        try {
            port = Integer.parseInt(fieldPort.getText().trim());
        } catch (NumberFormatException e) {
            throw new ValidasiException("Port harus berupa angka, biasanya 5432.");
        }

        return new PengaturanDatabase(
            fieldHost.getText().trim(),
            port,
            fieldDatabase.getText().trim(),
            fieldPengguna.getText().trim(),
            fieldPassword.getText()
        );
    }

    private void simpanPengaturan(PengaturanDatabase pengaturan) {

        try {
            berkas.simpan(
                checkIngat.isSelected() ? pengaturan : pengaturan.tanpaPassword()
            );
        } catch (IOException e) {
            // Koneksi tetap berhasil. Pengguna hanya perlu mengisi ulang nanti.
            System.err.println("Pengaturan koneksi gagal disimpan: " + e.getMessage());
        }
    }

    private void tampilkanGagal(Throwable e) {

        aturSibuk(false);

        boolean belumAda = e instanceof DatabaseException kesalahan
            && DATABASE_TIDAK_ADA.equals(kesalahan.getSqlState());

        // Tombol ini hanya muncul ketika memang dibutuhkan
        tombolBuatDatabase.setVisible(belumAda);
        tombolBuatDatabase.setManaged(belumAda);

        tampilkanPesan(
            belumAda
                ? e.getMessage() + " Buat di pgAdmin, atau klik Buat database."
                : e.getMessage(),
            true
        );
    }

    private void aturSibuk(boolean sibuk) {
        tombolHubungkan.setDisable(sibuk);
        tombolBuatDatabase.setDisable(sibuk);
    }

    private void tampilkanPesan(String pesan, boolean salah) {
        HalamanController.aturPesan(labelPesan, pesan, salah);
    }
}
