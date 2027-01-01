package project_ecocycle.pertemuan_13.model;

import java.time.LocalDateTime;

// Satu baris riwayat saldo: uang masuk dari setoran atau keluar dari penarikan.
// saldoBerjalan adalah saldo setelah transaksi tersebut.
public record TransaksiSaldo(
        LocalDateTime tanggal, String keterangan,
        long masuk, long keluar, long saldoBerjalan) {
}
