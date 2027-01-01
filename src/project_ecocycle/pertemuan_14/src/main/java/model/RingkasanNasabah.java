package model;

import java.math.BigDecimal;

// Jumlah, berat, dan nilai setoran untuk satu nasabah pada halaman Laporan
public record RingkasanNasabah(
        String nama,
        int jumlahSetoran,
        BigDecimal totalBerat,
        BigDecimal totalNilai) {
}
