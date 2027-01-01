package service;

import database.Database;

// Kumpulan semua service. Dibuat satu kali setelah database terhubung,
// lalu diberikan ke setiap halaman.
public record Layanan(
        Database database,
        NasabahService nasabah,
        JenisSampahService jenisSampah,
        SetoranService setoran,
        SaldoService saldo,
        PenjemputanService penjemputan,
        LaporanService laporan) {

    public static Layanan buat(Database database) {
        return new Layanan(
            database,
            new NasabahService(database),
            new JenisSampahService(database),
            new SetoranService(database),
            new SaldoService(database),
            new PenjemputanService(database),
            new LaporanService(database)
        );
    }
}
