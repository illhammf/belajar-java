package model;

import java.util.Collection;
import java.util.List;

// Semua data halaman Laporan untuk satu periode
public record DataLaporan(
        Collection<RingkasanKategori> perKategori,
        List<RingkasanNasabah> perNasabah) {
}
