package project_ecocycle.pertemuan_13.data;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;
import java.util.List;

import project_ecocycle.pertemuan_13.model.SetoranSampah;

// Menulis rincian setoran ke file CSV yang dapat dibuka di Excel.
// Karena aplikasi belum memakai database, file ini menjadi cara untuk
// menyimpan catatan setoran sebelum aplikasi ditutup.
public final class EksporCsv {

    private static final DateTimeFormatter WAKTU =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private EksporCsv() {
        // Hanya berisi method static, tidak perlu dibuat objeknya
    }

    public static void tulis(Path tujuan, List<SetoranSampah> data) throws IOException {

        // try-with-resources menutup file secara otomatis
        try (BufferedWriter penulis =
                 Files.newBufferedWriter(tujuan, StandardCharsets.UTF_8)) {

            penulis.write('\uFEFF');  // Penanda UTF-8 agar Excel membaca dengan benar
            tulisBaris(penulis, "Tanggal", "Nasabah", "Kategori", "Jenis",
                "Berat (kg)", "Harga per kg", "Nilai", "Status");

            for (SetoranSampah setoran : data) {
                tulisBaris(
                    penulis,
                    setoran.getTanggal().format(WAKTU),
                    setoran.getNasabah().getNama(),
                    setoran.getKategori().toString(),
                    setoran.getJenis().getNama(),
                    FormatData.beratUntukForm(setoran.getBerat()),
                    String.valueOf(setoran.getHargaPerKg()),
                    String.valueOf(setoran.hitungNilaiSetoran()),
                    setoran.getStatus()
                );
            }
        }
    }

    // Pemisah titik koma dipakai Excel dengan pengaturan wilayah Indonesia
    private static void tulisBaris(BufferedWriter penulis, String... kolom)
            throws IOException {

        for (int i = 0; i < kolom.length; i++) {
            if (i > 0) {
                penulis.write(';');
            }

            penulis.write(amankan(kolom[i]));
        }

        penulis.write("\r\n");
    }

    // Tanda kutip membuat titik koma di dalam teks tidak dianggap pemisah.
    // Teks berawalan = + - @ diberi tanda ' agar Excel tidak menjalankannya
    // sebagai rumus.
    private static String amankan(String teks) {

        String hasil = teks.matches("[=+\\-@].*") ? "'" + teks : teks;

        return "\"" + hasil.replace("\"", "\"\"") + "\"";
    }
}
