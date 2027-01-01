package database;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

// Menyimpan pengaturan koneksi di file database.properties agar pengguna
// tidak perlu mengisinya setiap kali aplikasi dibuka.
// File ini berisi password, sehingga didaftarkan di .gitignore
// dan tidak boleh diunggah ke GitHub.
public class BerkasPengaturan {

    private static final Path BERKAS = Path.of("database.properties");

    // Jika file belum ada atau isinya rusak, dipakai pengaturan bawaan
    public PengaturanDatabase baca() {

        PengaturanDatabase bawaan = PengaturanDatabase.bawaan();

        if (!Files.exists(BERKAS)) {
            return bawaan;
        }

        Properties isi = new Properties();

        try (Reader pembaca = Files.newBufferedReader(BERKAS, StandardCharsets.UTF_8)) {
            isi.load(pembaca);

            return new PengaturanDatabase(
                isi.getProperty("host", bawaan.host()),
                Integer.parseInt(
                    isi.getProperty("port", String.valueOf(bawaan.port())).trim()
                ),
                isi.getProperty("database", bawaan.namaDatabase()),
                isi.getProperty("pengguna", bawaan.pengguna()),
                isi.getProperty("password", "")
            );

        } catch (IOException | IllegalArgumentException e) {
            // IllegalArgumentException juga mencakup NumberFormatException dan
            // ValidasiException, karena keduanya adalah turunannya.
            return bawaan;
        }
    }

    public void simpan(PengaturanDatabase pengaturan) throws IOException {

        Properties isi = new Properties();
        isi.setProperty("host", pengaturan.host());
        isi.setProperty("port", String.valueOf(pengaturan.port()));
        isi.setProperty("database", pengaturan.namaDatabase());
        isi.setProperty("pengguna", pengaturan.pengguna());
        isi.setProperty("password", pengaturan.password());

        try (Writer penulis = Files.newBufferedWriter(BERKAS, StandardCharsets.UTF_8)) {
            isi.store(penulis, "Koneksi EcoCycle - jangan diunggah ke GitHub");
        }
    }
}
