package service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

import database.Database;
import exception.ValidasiException;
import model.JenisSampah;
import model.Nasabah;
import model.SetoranSampah;
import repository.SaldoRepository;
import repository.SetoranRepository;

// Aturan untuk setoran sampah dan antrean daur ulangnya
public class SetoranService {

    private final Database database;
    private final SetoranRepository repository = new SetoranRepository();
    private final SaldoRepository saldoRepository = new SaldoRepository();

    public SetoranService(Database database) {
        this.database = database;
    }

    public List<SetoranSampah> ambilSemua() {
        return database.jalankan(repository::ambilSemua);
    }

    // ==========================================
    // TAMBAH, UBAH, HAPUS
    // ==========================================

    public SetoranSampah tambah(Nasabah nasabah, JenisSampah jenis,
                                BigDecimal berat, BigDecimal harga) {

        SetoranSampah setoran = SetoranSampah.buat(0, nasabah, jenis, berat, harga);

        return database.jalankan(koneksi -> {
            repository.simpan(koneksi, setoran);
            return setoran;
        });
    }

    public SetoranSampah ubah(SetoranSampah lama, JenisSampah jenis,
                              BigDecimal berat, BigDecimal harga) {

        SetoranSampah baru = SetoranSampah.buat(
            lama.getId(), lama.getNasabah(), jenis, berat, harga
        );

        return database.jalankan(koneksi -> {
            saldoRepository.kunciNasabah(koneksi, lama.getNasabah().getId());
            repository.ubah(koneksi, baru);
            pastikanSaldoCukup(koneksi, lama.getNasabah());
            return baru;
        });
    }

    public void hapus(SetoranSampah setoran) {
        database.jalankan(koneksi -> {
            saldoRepository.kunciNasabah(koneksi, setoran.getNasabah().getId());
            repository.hapus(koneksi, setoran.getId());
            pastikanSaldoCukup(koneksi, setoran.getNasabah());
            return null;
        });
    }

    // Nilai setoran bisa saja sudah ditarik oleh nasabah. Jika perubahan
    // membuat saldo minus, exception ini membatalkan seluruh transaksi.
    private void pastikanSaldoCukup(Connection koneksi, Nasabah nasabah)
            throws SQLException {

        BigDecimal saldo =
            saldoRepository.ambilRincian(koneksi, nasabah.getId()).saldo();

        if (saldo.signum() < 0) {
            throw new ValidasiException(
                "Perubahan ditolak karena saldo " + nasabah.getNama()
                + " akan menjadi minus. Sebagian nilainya sudah ditarik."
            );
        }
    }

    // ==========================================
    // ANTREAN DAUR ULANG
    // ==========================================

    // Queue bekerja dengan prinsip FIFO: yang masuk lebih dulu, keluar lebih
    // dulu. Urutannya sudah diatur oleh ORDER BY di repository.
    public Queue<SetoranSampah> ambilAntrean() {
        return database.jalankan(
            koneksi -> new ArrayDeque<>(repository.ambilAntrean(koneksi))
        );
    }

    // Memproses satu setoran paling depan
    public SetoranSampah prosesTerdepan() {

        return database.jalankan(koneksi -> {
            Queue<SetoranSampah> antrean =
                new ArrayDeque<>(repository.ambilAntrean(koneksi));

            // poll() mengambil elemen terdepan, atau null jika antrean kosong
            SetoranSampah setoran = antrean.poll();

            if (setoran == null) {
                throw new ValidasiException("Antrean sudah kosong.");
            }

            repository.tandaiSelesai(koneksi, setoran.getId());
            return setoran;
        });
    }

    // Memproses seluruh antrean dan mengembalikan jumlahnya
    public int prosesSemua() {

        return database.jalankan(koneksi -> {
            Queue<SetoranSampah> antrean =
                new ArrayDeque<>(repository.ambilAntrean(koneksi));
            int jumlah = 0;

            while (!antrean.isEmpty()) {
                repository.tandaiSelesai(koneksi, antrean.poll().getId());
                jumlah++;
            }

            return jumlah;
        });
    }
}
