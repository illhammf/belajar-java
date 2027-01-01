package project_ecocycle.pertemuan_13.model;

import java.time.LocalDateTime;
import java.util.List;

// Setoran kategori kertas. Atribut dan perhitungan nilainya diwarisi dari
// SetoranSampah, sehingga di sini cukup ditulis hal yang berbeda saja.
public class SetoranKertas extends SetoranSampah {

    public SetoranKertas(Nasabah nasabah, JenisSampah jenis, double berat,
                         long hargaPerKg, LocalDateTime tanggal) {
        super(nasabah, jenis, berat, hargaPerKg, tanggal);
    }

    @Override
    public String getRincian() {
        return "Jenis kertas: " + getJenis().getNama();
    }

    @Override
    public List<String> prosesDaurUlang() {
        return List.of(
            "Dipilah dari bahan selain kertas",
            "Dihancurkan menjadi bubur kertas",
            "Diproses menjadi bahan kertas baru"
        );
    }
}
