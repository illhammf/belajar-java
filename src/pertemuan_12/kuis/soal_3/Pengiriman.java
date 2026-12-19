package pertemuan_12.kuis.soal_3;

public abstract class Pengiriman {

    protected String namaLayanan;
    protected int tarifPerKg;
    protected int biayaTambahan;

    public Pengiriman(String namaLayanan, int tarifPerKg, int biayaTambahan) {
        this.namaLayanan = namaLayanan;
        this.tarifPerKg = tarifPerKg;
        this.biayaTambahan = biayaTambahan;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public int getTarifPerKg() {
        return tarifPerKg;
    }

    public int getBiayaTambahan() {
        return biayaTambahan;
    }

    public abstract int hitungBiaya(int berat) throws Exception;

}

/*
Penjelasan:
- Pengiriman merupakan superclass.
- Menyimpan nama layanan, tarif per kilogram, dan biaya tambahan.
- Constructor digunakan oleh subclass melalui super().
- Method hitungBiaya() dibuat abstract agar setiap layanan memiliki implementasi sendiri.
*/