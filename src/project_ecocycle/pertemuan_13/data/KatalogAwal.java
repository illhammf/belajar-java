package project_ecocycle.pertemuan_13.data;

import java.util.List;

import project_ecocycle.pertemuan_13.model.JenisSampah;
import project_ecocycle.pertemuan_13.model.KategoriSampah;

// Isi katalog ketika aplikasi baru dibuka. Setelah itu, katalog dapat diubah
// melalui halaman Harga sampah. Harganya hanya contoh untuk latihan.
final class KatalogAwal {

    private KatalogAwal() {
        // Hanya berisi method static, tidak perlu dibuat objeknya
    }

    static List<JenisSampah> buat() {
        return List.of(
            kertas("HVS / Kertas Putih", 2500),
            kertas("Kardus", 2000),
            kertas("Koran", 2500),
            kertas("Majalah", 1500),
            kertas("Buku Bekas", 1800),
            kertas("Duplex (Kotak Kemasan)", 800),
            kertas("Kertas Campur", 1000),

            plastik("HDPE - Botol Sampo, Jeriken", 3500),
            plastik("PVC - Pipa, Talang", 1000),
            plastik("LDPE - Kantong Plastik", 1000),
            plastik("PP - Gelas Plastik, Tutup Botol", 3000),
            plastik("PS - Styrofoam, Sendok Plastik", 500),
            plastik("Plastik Campur", 1200),

            botolPet("Bening", 5000),
            botolPet("Biru Muda", 4000),
            botolPet("Hijau", 3000),
            botolPet("Warna Lain", 2000),
            botolPet("Campur", 2500)
        );
    }

    private static JenisSampah kertas(String nama, long harga) {
        return new JenisSampah(KategoriSampah.KERTAS, nama, harga, true);
    }

    private static JenisSampah plastik(String nama, long harga) {
        return new JenisSampah(KategoriSampah.PLASTIK, nama, harga, true);
    }

    private static JenisSampah botolPet(String nama, long harga) {
        return new JenisSampah(KategoriSampah.BOTOL_PET, nama, harga, true);
    }
}
