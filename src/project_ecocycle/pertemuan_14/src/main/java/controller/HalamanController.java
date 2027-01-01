package controller;

import java.util.concurrent.Callable;
import java.util.function.Consumer;

import exception.ValidasiException;
import javafx.beans.value.ObservableValue;
import javafx.css.PseudoClass;
import javafx.scene.control.Label;
import javafx.stage.Window;
import service.Layanan;
import util.KotakPesan;
import util.TugasLatar;

// Class induk semua halaman di dalam tampilan utama.
// Bagian yang sama di setiap halaman cukup ditulis satu kali di sini,
// lalu diwariskan (inheritance).
public abstract class HalamanController {

    private static final PseudoClass SALAH = PseudoClass.getPseudoClass("salah");

    protected Layanan layanan;
    protected UtamaController utama;

    private boolean sedangMenyimpan;

    void hubungkan(Layanan layanan, UtamaController utama) {
        this.layanan = layanan;
        this.utama = utama;
    }

    // Dipanggil setiap kali halaman dibuka, sehingga datanya selalu terbaru.
    // abstract berarti setiap halaman wajib menulis isinya sendiri.
    public abstract void muatData();

    // Membaca data dari database tanpa membuat tampilan macet
    protected <T> void muat(Callable<T> pekerjaan, Consumer<T> berhasil) {
        muat(pekerjaan, berhasil, null);
    }

    // Overloading: nama method sama, tetapi parameternya berbeda.
    // Kesalahan input ditampilkan di labelPesan, kesalahan lain di dialog.
    protected <T> void muat(Callable<T> pekerjaan, Consumer<T> berhasil,
                            Label labelPesan) {
        aturPesan(labelPesan, "", false);
        TugasLatar.jalankan(
            pekerjaan, berhasil, e -> laporkan(e, labelPesan)
        );
    }

    // Menyimpan perubahan. Klik kedua diabaikan selama penyimpanan pertama
    // belum selesai, sehingga data tidak tersimpan dua kali.
    protected <T> void simpan(Callable<T> pekerjaan, Consumer<T> berhasil,
                              Label labelPesan) {

        if (sedangMenyimpan) {
            return;
        }

        sedangMenyimpan = true;
        aturPesan(labelPesan, "", false);

        TugasLatar.jalankan(
            pekerjaan,
            hasil -> {
                sedangMenyimpan = false;
                berhasil.accept(hasil);
            },
            e -> {
                sedangMenyimpan = false;
                laporkan(e, labelPesan);
            }
        );
    }

    private void laporkan(Throwable e, Label labelPesan) {

        if (e instanceof ValidasiException && labelPesan != null) {
            aturPesan(labelPesan, e.getMessage(), true);
            return;
        }

        // Kesalahan program dicatat lengkap di terminal agar mudah ditelusuri
        if (!(e instanceof ValidasiException)) {
            e.printStackTrace();
        }

        KotakPesan.kesalahan(jendela(), "Permintaan tidak dapat diproses", e.getMessage());
    }

    protected boolean konfirmasi(String judul, String isi, String namaTindakan) {
        return KotakPesan.konfirmasi(jendela(), judul, isi, namaTindakan);
    }

    protected Window jendela() {
        return utama.jendela();
    }

    // Pesan kesalahan dihapus begitu isiannya mulai diperbaiki.
    // Tanda ... berarti jumlah isiannya boleh berapa saja (varargs).
    protected static void hapusPesanSaatDiisi(Label labelPesan,
                                              ObservableValue<?>... daftarIsian) {
        for (ObservableValue<?> isian : daftarIsian) {
            isian.addListener((nilai, lama, baru) -> aturPesan(labelPesan, "", false));
        }
    }

    // Pesan kosong disembunyikan agar tidak menyisakan ruang di form.
    // Warnanya ditentukan oleh pseudo-class :salah di ecocycle.css.
    static void aturPesan(Label label, String pesan, boolean salah) {

        if (label == null) {
            return;
        }

        label.setText(pesan);
        label.setVisible(!pesan.isEmpty());
        label.setManaged(!pesan.isEmpty());
        label.pseudoClassStateChanged(SALAH, salah);
    }
}
