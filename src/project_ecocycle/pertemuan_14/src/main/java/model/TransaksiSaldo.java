package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// Satu baris riwayat saldo. Salah satu dari masuk atau keluar bernilai 0.
public record TransaksiSaldo(
        LocalDateTime tanggal,
        String keterangan,
        BigDecimal masuk,
        BigDecimal keluar,
        BigDecimal saldoBerjalan) {
}
