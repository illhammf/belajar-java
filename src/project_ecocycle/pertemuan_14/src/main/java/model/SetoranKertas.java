package model;

import java.math.BigDecimal;
import java.util.List;

// Setoran kategori kertas. Atribut dan perhitungan nilainya diwarisi dari
// SetoranSampah, sehingga di sini cukup ditulis hal yang berbeda saja.
public class SetoranKertas extends SetoranSampah {

    public SetoranKertas(int id, Nasabah nasabah, JenisSampah jenis,
                         BigDecimal berat, BigDecimal hargaPerKg) {
        super(id, nasabah, jenis, berat, hargaPerKg);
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
