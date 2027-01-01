package model;

import java.util.Collection;
import java.util.List;

// Semua data halaman Beranda, diambil dalam satu kali pemuatan
public record DataBeranda(
        StatistikBeranda statistik,
        List<RingkasanBulanan> bulanan,
        Collection<RingkasanKategori> perKategori,
        List<SetoranSampah> setoranTerbaru,
        List<Penjemputan> jadwalTerdekat) {
}
