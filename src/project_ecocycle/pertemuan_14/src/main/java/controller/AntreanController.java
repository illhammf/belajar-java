package controller;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import model.SetoranSampah;
import util.FormatData;
import util.KolomTabel;

// Halaman Antrean daur ulang: memproses setoran dengan urutan FIFO
public class AntreanController extends HalamanController {

    @FXML private VBox panelGiliran;
    @FXML private Label labelNasabah;
    @FXML private Label labelKategori;
    @FXML private Label labelRincian;
    @FXML private Label labelBerat;
    @FXML private Label labelWaktu;
    @FXML private VBox daftarLangkah;

    @FXML private VBox panelKosong;
    @FXML private Label labelJumlah;
    @FXML private VBox daftarAntrean;
    @FXML private Button tombolProsesSemua;

    private int jumlahMenunggu;

    @Override
    public void muatData() {
        muat(layanan.setoran()::ambilAntrean, this::tampilkan);
    }

    private void tampilkan(Queue<SetoranSampah> antrean) {

        jumlahMenunggu = antrean.size();

        // peek() melihat elemen terdepan tanpa mengeluarkannya dari antrean
        SetoranSampah terdepan = antrean.peek();

        panelGiliran.setVisible(terdepan != null);
        panelGiliran.setManaged(terdepan != null);
        panelKosong.setVisible(terdepan == null);
        panelKosong.setManaged(terdepan == null);
        tombolProsesSemua.setDisable(terdepan == null);

        if (terdepan != null) {
            tampilkanGiliran(terdepan);
        }

        tampilkanSisanya(new ArrayDeque<>(antrean));
    }

    private void tampilkanGiliran(SetoranSampah setoran) {

        labelNasabah.setText(setoran.getNasabah().getNama());
        labelKategori.setText(setoran.getKategori().toString());
        labelKategori.setGraphic(KolomTabel.kotakWarna(setoran.getKategori()));
        labelRincian.setText(setoran.getRincian());
        labelBerat.setText(FormatData.berat(setoran.getBerat()));
        labelWaktu.setText("Masuk " + FormatData.waktu(setoran.getTanggal()));

        // Polymorphism: method yang sama menghasilkan langkah berbeda sesuai
        // class objeknya (SetoranKertas, SetoranPlastik, atau SetoranBotolPET).
        List<String> langkah = setoran.prosesDaurUlang();
        daftarLangkah.getChildren().clear();

        for (int i = 0; i < langkah.size(); i++) {
            daftarLangkah.getChildren().add(
                buatBaris(i + 1, langkah.get(i), null, null)
            );
        }
    }

    private void tampilkanSisanya(Queue<SetoranSampah> antrean) {

        antrean.poll();  // Yang terdepan sudah tampil di panel kiri

        labelJumlah.setText(
            antrean.isEmpty() ? "Tidak ada setoran lain yang menunggu."
                              : antrean.size() + " setoran menunggu setelahnya."
        );

        daftarAntrean.getChildren().clear();
        int posisi = 2;

        while (!antrean.isEmpty()) {
            SetoranSampah setoran = antrean.poll();

            daftarAntrean.getChildren().add(buatBaris(
                posisi++,
                setoran.getNasabah().getNama(),
                setoran.getKategori() + ", " + setoran.getJenis().getNama(),
                FormatData.berat(setoran.getBerat())
            ));
        }
    }

    // rincian dan nilai boleh null jika barisnya hanya berisi satu teks
    private HBox buatBaris(int nomor, String judul, String rincian, String nilai) {

        Label labelNomor = new Label(String.valueOf(nomor));
        labelNomor.getStyleClass().add("nomor-urut");

        Label labelJudul = new Label(judul);
        labelJudul.setWrapText(true);

        VBox isi = new VBox(2, labelJudul);
        isi.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(isi, Priority.ALWAYS);

        HBox baris = new HBox(12, labelNomor, isi);
        baris.setAlignment(Pos.CENTER_LEFT);
        baris.getStyleClass().add("baris-daftar");

        if (rincian != null) {
            labelJudul.getStyleClass().add("teks-tebal");

            Label labelRincianBaris = new Label(rincian);
            labelRincianBaris.getStyleClass().add("teks-redup");
            isi.getChildren().add(labelRincianBaris);
        }

        if (nilai != null) {
            Label labelNilai = new Label(nilai);
            labelNilai.setMinWidth(Region.USE_PREF_SIZE);
            baris.getChildren().add(labelNilai);
        }

        return baris;
    }

    // ==========================================
    // TOMBOL
    // ==========================================

    @FXML
    private void prosesTerdepan() {
        simpan(
            layanan.setoran()::prosesTerdepan,
            setoran -> {
                utama.beriTahu(
                    "Setoran " + setoran.getNasabah().getNama() + " selesai diproses."
                );
                muatData();
            },
            null
        );
    }

    @FXML
    private void prosesSemua() {

        boolean setuju = konfirmasi(
            "Proses " + jumlahMenunggu + " setoran sekaligus?",
            "Setoran yang sudah diproses dikunci, sehingga berat dan harganya "
                + "tidak dapat diubah lagi.",
            "Proses semua"
        );

        if (setuju) {
            simpan(
                layanan.setoran()::prosesSemua,
                jumlah -> {
                    utama.beriTahu(jumlah + " setoran selesai diproses.");
                    muatData();
                },
                null
            );
        }
    }

    @FXML
    private void catatSetoran() {
        utama.buka("setoran");
    }
}
