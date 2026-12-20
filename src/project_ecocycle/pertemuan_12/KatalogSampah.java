package project_ecocycle.pertemuan_12;

import java.util.List;

// Daftar pilihan jenis sampah.
// Untuk menambah jenis atau mengubah harga, cukup edit daftar di bawah.
// Harga hanya contoh, sesuaikan dengan harga bank sampah setempat.
public class KatalogSampah {

    // Pilihan untuk mengetik sendiri jenis yang belum terdaftar.
    public static final JenisSampah LAINNYA =
            new JenisSampah("Lainnya (ketik sendiri)", null);

    private static final List<JenisSampah> KERTAS = List.of(
            new JenisSampah("HVS / Kertas Putih", 2500.0),
            new JenisSampah("Kardus", 2000.0),
            new JenisSampah("Koran", 2500.0),
            new JenisSampah("Majalah", 1500.0),
            new JenisSampah("Buku Bekas", 1800.0),
            new JenisSampah("Duplex (Kotak Kemasan)", 800.0),
            new JenisSampah("Kertas Campur", 1000.0),
            LAINNYA
    );

    private static final List<JenisSampah> PLASTIK = List.of(
            new JenisSampah("HDPE - Botol Sampo, Jeriken", 3500.0),
            new JenisSampah("PVC - Pipa, Talang", 1000.0),
            new JenisSampah("LDPE - Kantong Plastik", 1000.0),
            new JenisSampah("PP - Gelas Plastik, Tutup Botol", 3000.0),
            new JenisSampah("PS - Styrofoam, Sendok Plastik", 500.0),
            new JenisSampah("Plastik Campur", 1200.0),
            LAINNYA
    );

    private static final List<JenisSampah> BOTOL_PET = List.of(
            new JenisSampah("Bening", 5000.0),
            new JenisSampah("Biru Muda", 4000.0),
            new JenisSampah("Hijau", 3000.0),
            new JenisSampah("Warna Lain", 2000.0),
            new JenisSampah("Campur", 2500.0)
    );

    private KatalogSampah() {
        // Class ini hanya menyediakan data, tidak perlu dibuat objeknya.
    }

    public static List<JenisSampah> ambilDaftar(String kategori) {
        return switch (kategori) {
            case "Kertas" -> KERTAS;
            case "Plastik" -> PLASTIK;
            case "Botol PET" -> BOTOL_PET;
            default -> throw new IllegalArgumentException(
                    "Kategori sampah tidak dikenal."
            );
        };
    }
}
