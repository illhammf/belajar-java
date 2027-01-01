package model;

import java.math.BigDecimal;

// Angka-angka utama pada halaman Beranda
public record StatistikBeranda(
        int jumlahNasabah,
        BigDecimal beratBulanIni,
        BigDecimal nilaiBulanIni,
        int setoranBulanIni,
        int setoranMenunggu,
        int penjemputanHariIni,
        int penjemputanTerlambat,
        BigDecimal totalSaldo) {
}
