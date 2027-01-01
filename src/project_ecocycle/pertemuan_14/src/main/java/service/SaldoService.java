package service;

import java.math.BigDecimal;
import java.util.List;

import database.Database;
import exception.ValidasiException;
import model.Nasabah;
import model.RincianSaldo;
import model.TransaksiSaldo;
import repository.SaldoRepository;
import util.FormatData;

// Aturan untuk saldo nasabah, terutama penarikan uang
public class SaldoService {

    private final Database database;
    private final SaldoRepository repository = new SaldoRepository();

    public SaldoService(Database database) {
        this.database = database;
    }

    public RincianSaldo ambilRincian(Nasabah nasabah) {
        return database.jalankan(
            koneksi -> repository.ambilRincian(koneksi, nasabah.getId())
        );
    }

    public List<TransaksiSaldo> ambilRiwayat(Nasabah nasabah) {
        return database.jalankan(
            koneksi -> repository.ambilRiwayat(koneksi, nasabah.getId())
        );
    }

    // Empat langkah ini berada di dalam satu transaksi, sehingga saldo yang
    // diperiksa pasti sama dengan saldo ketika uangnya dicatat keluar.
    public void tarik(Nasabah nasabah, BigDecimal jumlah, String keterangan) {

        if (nasabah == null) {
            throw new ValidasiException("Pilih nasabah terlebih dahulu.");
        }

        if (jumlah.signum() <= 0) {
            throw new ValidasiException("Jumlah penarikan harus lebih dari 0.");
        }

        String catatan = keterangan == null ? "" : keterangan.trim();

        if (catatan.length() > 100) {
            throw new ValidasiException("Keterangan maksimal 100 karakter.");
        }

        database.jalankan(koneksi -> {
            // 1. Mengunci nasabah agar tidak ada penarikan lain bersamaan
            repository.kunciNasabah(koneksi, nasabah.getId());

            // 2. Membaca saldo terbaru
            BigDecimal saldo =
                repository.ambilRincian(koneksi, nasabah.getId()).saldo();

            // 3. Memeriksa kecukupan saldo
            if (jumlah.compareTo(saldo) > 0) {
                throw new ValidasiException(
                    "Saldo tidak cukup. Saldo " + nasabah.getNama()
                    + " saat ini " + FormatData.rupiah(saldo) + "."
                );
            }

            // 4. Mencatat penarikan
            repository.simpanPenarikan(koneksi, nasabah.getId(), jumlah, catatan);
            return null;
        });
    }
}
