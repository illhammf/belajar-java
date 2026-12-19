package pertemuan_12.kuis.soal_2;

public abstract class Kendaraan {

    protected String namaKendaraan;
    protected int tarifPerJam;

    public Kendaraan(String namaKendaraan, int tarifPerJam) {
        this.namaKendaraan = namaKendaraan;
        this.tarifPerJam = tarifPerJam;
    }

    public String getNamaKendaraan() {
        return namaKendaraan;
    }

    public int getTarifPerJam() {
        return tarifPerJam;
    }

    public abstract int hitungBiaya(int jam); // Metode abstrak untuk menghitung biaya berdasarkan jumlah jam

}

/*
Penjelasan:
- Kendaraan menjadi superclass.
- namaKendaraan dan tarifPerJam merupakan atribut umum.
- Constructor digunakan untuk mengisi informasi kendaraan.
- Method hitungBiaya(int jam) wajib diimplementasikan oleh setiap subclass.
*/