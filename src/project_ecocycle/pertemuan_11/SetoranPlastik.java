package project_ecocycle.pertemuan_11;

public class SetoranPlastik extends SetoranSampah
        implements DapatDidaurUlang {

    private String jenisPlastik;

    public SetoranPlastik(
            String namaNasabah,
            double berat,
            double hargaPerKg,
            String jenisPlastik) {

        super(namaNasabah, berat, hargaPerKg);
        setJenisPlastik(jenisPlastik);
    }

    public String getJenisPlastik() {
        return jenisPlastik;
    }

    public void setJenisPlastik(String jenisPlastik) {
        if (jenisPlastik == null || jenisPlastik.isBlank()) {
            throw new IllegalArgumentException(
                    "Jenis plastik tidak boleh kosong."
            );
        }

        this.jenisPlastik = jenisPlastik.trim();
    }

    @Override
    public void tampilkanInformasi() {
        System.out.println("=== SETORAN SAMPAH PLASTIK ===");
        super.tampilkanInformasi();
        System.out.println("Jenis Plastik: " + jenisPlastik);
    }

    @Override
    public void prosesDaurUlang() {
        System.out.println(
                "Plastik dipilah, dibersihkan, dan diolah menjadi bahan baku plastik."
        );
    }
}
