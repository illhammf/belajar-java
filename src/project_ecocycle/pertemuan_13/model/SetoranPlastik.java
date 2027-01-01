package project_ecocycle.pertemuan_13.model;

import java.time.LocalDateTime;
import java.util.List;

// Setoran kategori plastik. Class ini juga menjadi induk SetoranBotolPET,
// karena botol PET adalah salah satu jenis plastik.
public class SetoranPlastik extends SetoranSampah {

    public SetoranPlastik(Nasabah nasabah, JenisSampah jenis, double berat,
                          long hargaPerKg, LocalDateTime tanggal) {
        super(nasabah, jenis, berat, hargaPerKg, tanggal);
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
