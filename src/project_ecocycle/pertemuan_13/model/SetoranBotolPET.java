package project_ecocycle.pertemuan_13.model;

import java.time.LocalDateTime;
import java.util.List;

// Botol PET mewarisi SetoranPlastik
// (multilevel inheritance: SetoranSampah -> SetoranPlastik -> SetoranBotolPET).
public class SetoranBotolPET extends SetoranPlastik {

    // Semua plastik PET memakai kode resin 1
    public static final String KODE_RESIN = "1";

    public SetoranBotolPET(Nasabah nasabah, JenisSampah jenis, double berat,
                           long hargaPerKg, LocalDateTime tanggal) {
        super(nasabah, jenis, berat, hargaPerKg, tanggal);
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
