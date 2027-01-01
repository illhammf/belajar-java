package _05_tableview;

// Satu objek SetoranSampah mewakili satu baris pada tabel
public class SetoranSampah {

    private final String nama;
    private final String jenis;
    private final double berat;

    public SetoranSampah(String nama, String jenis, double berat) {

        if (nama == null || nama.isBlank()) {
            throw new IllegalArgumentException(
                "Nama nasabah tidak boleh kosong!"
            );
        }

        if (!Double.isFinite(berat) || berat <= 0) {
            throw new IllegalArgumentException(
                "Berat harus berupa angka lebih dari 0!"
            );
        }

        this.nama = nama;
        this.jenis = jenis;
        this.berat = berat;
    }

    public String getNama() {
        return nama;
    }

    public String getJenis() {
        return jenis;
    }

    public double getBerat() {
        return berat;
    }

    // Harga acuan per kilogram berdasarkan jenis sampah
    public double getHargaPerKg() {

        return switch (jenis) {
            case "Kertas" -> 1000;
            case "Plastik" -> 1200;
            case "Botol PET" -> 2500;
            default -> 0;
        };
    }

    // Total tidak disimpan sebagai atribut karena dapat dihitung
    public double getTotal() {
        return berat * getHargaPerKg();
    }
}
