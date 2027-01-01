package model;

import java.math.BigDecimal;
import java.util.List;

// Botol PET adalah salah satu jenis plastik, sehingga mewarisi SetoranPlastik
// (multilevel inheritance: SetoranSampah -> SetoranPlastik -> SetoranBotolPET).
public class SetoranBotolPET extends SetoranPlastik {

    // Semua plastik PET memakai kode resin 1
    public static final String KODE_RESIN = "1";

    public SetoranBotolPET(int id, Nasabah nasabah, JenisSampah jenis,
                           BigDecimal berat, BigDecimal hargaPerKg) {
        super(id, nasabah, jenis, berat, hargaPerKg);
    }

    @Override
    public String getRincian() {
        return "Warna botol: " + getJenis().getNama() + ", kode resin " + KODE_RESIN;
    }

    // Langkahnya berbeda dengan plastik biasa (method overriding)
    @Override
    public List<String> prosesDaurUlang() {
        return List.of(
            "Dipilah menurut warna botol",
            "Dibersihkan, lalu tutup dan labelnya dilepas",
            "Dicacah menjadi serpihan untuk didaur ulang"
        );
    }
}
