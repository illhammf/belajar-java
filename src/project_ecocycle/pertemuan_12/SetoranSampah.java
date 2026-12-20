package project_ecocycle.pertemuan_12;

public class SetoranSampah {

    private final Nasabah nasabah;
    private double berat;
    private double hargaPerKg;

    public SetoranSampah(
            Nasabah nasabah,
            double berat,
            double hargaPerKg) {

        if (nasabah == null) {
            throw new IllegalArgumentException(
                    "Data nasabah tidak boleh kosong."
            );
        }

        this.nasabah = nasabah;
        setBerat(berat);
        setHargaPerKg(hargaPerKg);
    }

    public Nasabah getNasabah() {
        return nasabah;
    }

    // Nama diambil dari objek Nasabah, sehingga setoran selalu
    // menampilkan nama terbaru setelah data nasabah diedit.
    public String getNamaNasabah() {
        return nasabah.getNama();
    }

    public double getBerat() {
        return berat;
    }

    public void setBerat(double berat) {
        if (!Double.isFinite(berat) || berat <= 0) {
            throw new IllegalArgumentException(
                    "Berat sampah harus lebih dari 0."
            );
        }

        this.berat = berat;
    }

    public double getHargaPerKg() {
        return hargaPerKg;
    }

    public void setHargaPerKg(double hargaPerKg) {
        if (!Double.isFinite(hargaPerKg) || hargaPerKg < 0) {
            throw new IllegalArgumentException(
                    "Harga per kilogram tidak boleh negatif."
            );
        }

        this.hargaPerKg = hargaPerKg;
    }

    public double hitungNilaiSetoran() {
        return berat * hargaPerKg;
    }

    public void tampilkanInformasi() {
        System.out.println("Nama Nasabah : " + getNamaNasabah());
        System.out.println("Berat Sampah : " + berat + " kg");
        System.out.println("Harga per Kg : Rp" + formatRupiah(hargaPerKg));
        System.out.println("Nilai Setoran: Rp" +
                formatRupiah(hitungNilaiSetoran()));
    }

    protected String formatRupiah(double nilai) {
        return String.format("%,.0f", nilai).replace(',', '.');
    }
}

/*
- throw new IllegalArgumentException(...) melempar exception ketika nilai tidak sesuai aturan.
- Double.isFinite() mencegah nilai khusus seperti NaN dan Infinity.
- Setoran menyimpan referensi ke objek Nasabah, bukan salinan namanya.
- Constructor tetap menggunakan setter, sehingga validasi otomatis dijalankan saat objek dibuat.
*/