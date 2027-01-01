package service;

import java.math.BigDecimal;
import java.util.List;

import database.Database;
import exception.ValidasiException;
import model.JenisSampah;
import model.KategoriSampah;
import repository.JenisSampahRepository;

// Aturan untuk katalog jenis sampah dan harganya
public class JenisSampahService {

    private final Database database;
    private final JenisSampahRepository repository = new JenisSampahRepository();

    public JenisSampahService(Database database) {
        this.database = database;
    }

    public List<JenisSampah> ambilSemua() {
        return database.jalankan(repository::ambilSemua);
    }

    // lama bernilai null ketika menambah jenis baru
    public JenisSampah simpan(JenisSampah lama, KategoriSampah kategori,
                              String nama, BigDecimal harga, boolean aktif) {

        int id = lama == null ? 0 : lama.getId();
        JenisSampah jenis = new JenisSampah(id, kategori, nama, harga, aktif);

        return database.jalankan(koneksi -> {

            if (lama == null) {
                repository.simpan(koneksi, jenis);
                return jenis;
            }

            // Mengganti kategori akan mengubah arti setoran yang sudah tercatat
            if (lama.getKategori() != kategori
                    && repository.sudahDipakai(koneksi, id)) {
                throw new ValidasiException(
                    "Kategori tidak dapat diganti karena jenis ini sudah dipakai "
                    + "pada setoran."
                );
            }

            repository.ubah(koneksi, jenis);
            return jenis;
        });
    }

    public void hapus(JenisSampah jenis) {
        database.jalankan(koneksi -> {
            repository.hapus(koneksi, jenis.getId());
            return null;
        });
    }
}
