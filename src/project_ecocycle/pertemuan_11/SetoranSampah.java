
package project_ecocycle.pertemuan_11;

public class SetoranSampah {

    private String namaNasabah;
    private double berat;
    private double hargaPerKg;

    public SetoranSampah(
            String namaNasabah,
            double berat,
            double hargaPerKg) {

        setNamaNasabah(namaNasabah);
        setBerat(berat);
        setHargaPerKg(hargaPerKg);
    }

    public String getNamaNasabah() {
        return namaNasabah;
    }

    public void setNamaNasabah(String namaNasabah) {
        if (namaNasabah == null || namaNasabah.isBlank()) {
            throw new IllegalArgumentException(
                    "Nama nasabah tidak boleh kosong."
            );
        }

        this.namaNasabah = namaNasabah.trim();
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
        System.out.println("Nama Nasabah : " + namaNasabah);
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
- trim() menghilangkan spasi di awal dan akhir nama.
- Constructor tetap menggunakan setter, sehingga validasi otomatis dijalankan saat objek dibuat.
*/