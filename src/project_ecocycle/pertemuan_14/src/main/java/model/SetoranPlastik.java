package model;

import java.math.BigDecimal;
import java.util.List;

// Setoran kategori plastik. Class ini juga menjadi induk SetoranBotolPET,
// karena botol PET adalah salah satu jenis plastik.
public class SetoranPlastik extends SetoranSampah {

    public SetoranPlastik(int id, Nasabah nasabah, JenisSampah jenis,
                          BigDecimal berat, BigDecimal hargaPerKg) {
        super(id, nasabah, jenis, berat, hargaPerKg);
    }

    @Override
    public String getRincian() {
        return "Jenis plastik: " + getJenis().getNama();
    }

    @Override
    public List<String> prosesDaurUlang() {
        return List.of(
            "Dipilah menurut jenis plastik",
            "Dibersihkan dari sisa isi dan label",
            "Diolah menjadi bahan baku plastik"
        );
    }
}
