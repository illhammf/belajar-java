package model;

import java.math.BigDecimal;

import exception.ValidasiException;

// Data nasabah bank sampah.
// Semua atribut bersifat final: untuk mengubah data, dibuat objek baru yang
// sudah diperiksa, lalu objek tersebut disimpan ke database.
public class Nasabah {

    private final int id;  // 0 berarti belum disimpan ke database
    private final String nama;
    private final String noHp;
    private final String alamat;

    // Hasil perhitungan database, bukan data yang diisi pengguna
    private final BigDecimal saldo;
    private final int jumlahSetoran;

    public Nasabah(int id, String nama, String noHp, String alamat) {
        this(id, nama, noHp, alamat, BigDecimal.ZERO, 0);
    }

    public Nasabah(int id, String nama, String noHp, String alamat,
                   BigDecimal saldo, int jumlahSetoran) {

        this.id = id;
        this.nama = periksaNama(nama);
        this.noHp = periksaNoHp(noHp);
        this.alamat = periksaAlamat(alamat);
        this.saldo = saldo;
        this.jumlahSetoran = jumlahSetoran;
    }

    private static String periksaNama(String nama) {

        String hasil = rapikan(nama);

        if (hasil.isEmpty()) {
            throw new ValidasiException("Nama nasabah tidak boleh kosong.");
        }

        if (hasil.length() > 100) {
            throw new ValidasiException("Nama nasabah maksimal 100 karakter.");
        }

        return hasil;
    }

    // Nomor HP boleh dikosongkan. Spasi dan tanda hubung dibuang.
    private static String periksaNoHp(String noHp) {

        String nomor = noHp == null ? "" : noHp.replaceAll("[\\s-]", "");

        if (!nomor.isEmpty() && !nomor.matches("\\+?\\d{8,15}")) {
            throw new ValidasiException("Nomor HP harus terdiri dari 8-15 angka.");
        }

        return nomor;
    }

    // Alamat boleh dikosongkan
    private static String periksaAlamat(String alamat) {

        String hasil = rapikan(alamat);

        if (hasil.length() > 255) {
            throw new ValidasiException("Alamat maksimal 255 karakter.");
        }

        return hasil;
    }

    // Menghapus spasi di awal, akhir, dan spasi ganda di tengah
    private static String rapikan(String teks) {
        return teks == null ? "" : teks.trim().replaceAll("\\s+", " ");
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getNoHp() {
        return noHp;
    }

    public String getAlamat() {
        return alamat;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public int getJumlahSetoran() {
        return jumlahSetoran;
    }

    // Dua objek mewakili nasabah yang sama jika id-nya sama. Ini membuat
    // pilihan di ComboBox tetap cocok setelah data dimuat ulang.
    @Override
    public boolean equals(Object objek) {
        return this == objek
            || objek instanceof Nasabah lain && id != 0 && id == lain.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return nama;
    }
}
