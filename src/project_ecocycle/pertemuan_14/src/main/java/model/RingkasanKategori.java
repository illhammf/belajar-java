package model;

import java.math.BigDecimal;

// Jumlah, berat, dan nilai setoran untuk satu kategori sampah
public record RingkasanKategori(
        KategoriSampah kategori,
        int jumlahSetoran,
        BigDecimal totalBerat,
        BigDecimal totalNilai) {
}
