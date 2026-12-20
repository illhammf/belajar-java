package project_ecocycle.pertemuan_12;

public class SetoranBotolPET extends SetoranPlastik {

    // Semua plastik PET memakai kode resin 1.
    public static final String KODE_RESIN = "1";

    private String warnaBotol;

    public SetoranBotolPET(
            Nasabah nasabah,
            double berat,
            double hargaPerKg,
            String warnaBotol) {

        super(nasabah, berat, hargaPerKg, "Botol PET");
        setWarnaBotol(warnaBotol);
    }

    public String getWarnaBotol() {
        return warnaBotol;
    }

    public void setWarnaBotol(String warnaBotol) {
        if (warnaBotol == null || warnaBotol.isBlank()) {
            throw new IllegalArgumentException(
                    "Warna botol tidak boleh kosong."
            );
        }

        this.warnaBotol = warnaBotol.trim();
    }

    @Override
    public void tampilkanInformasi() {
        System.out.println("=== SETORAN BOTOL PET ===");
        super.tampilkanInformasi();
        System.out.println("Warna Botol: " + warnaBotol);
        System.out.println("Kode Resin: " + KODE_RESIN);
    }

    @Override
    public void prosesDaurUlang() {
        System.out.println(
                "Botol PET dipilah, dibersihkan, dan diproses menjadi serpihan plastik untuk didaur ulang."
        );
    }
}
