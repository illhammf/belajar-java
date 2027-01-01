package project_ecocycle.pertemuan_13.model;

import java.util.Locale;

// Data nasabah. Dua nasabah dianggap sama jika namanya sama
// tanpa membedakan huruf besar dan kecil.
public class Nasabah {

    private String nama;
    private String noHp;
    private String alamat;

    public Nasabah(String nama, String noHp, String alamat) {
        setNama(nama);
        setNoHp(noHp);
        setAlamat(alamat);
    }

    public String getNama() {
        return nama;
    }

    // Nama menentukan hashCode. Jika objek sudah ada di HashSet, keluarkan
    // dulu sebelum namanya diubah (lihat BankSampah.ubahNasabah).
    public final void setNama(String nama) {

        String hasil = rapikan(nama);

        if (hasil.isEmpty()) {
            throw new IllegalArgumentException("Nama nasabah tidak boleh kosong.");
        }

        if (hasil.length() > 100) {
            throw new IllegalArgumentException("Nama nasabah maksimal 100 karakter.");
        }

        this.nama = hasil;
    }

    public String getNoHp() {
        return noHp;
    }

    // Nomor HP boleh dikosongkan. Spasi dan tanda hubung dibuang.
    public final void setNoHp(String noHp) {

        String nomor = noHp == null ? "" : noHp.replaceAll("[\\s-]", "");

        if (!nomor.isEmpty() && !nomor.matches("\\+?\\d{8,15}")) {
            throw new IllegalArgumentException("Nomor HP harus terdiri dari 8-15 angka.");
        }

        this.noHp = nomor;
    }

    public String getAlamat() {
        return alamat;
    }

    // Alamat boleh dikosongkan
    public final void setAlamat(String alamat) {

        String hasil = rapikan(alamat);

        if (hasil.length() > 255) {
            throw new IllegalArgumentException("Alamat maksimal 255 karakter.");
        }

        this.alamat = hasil;
    }

    // Menghapus spasi di awal, akhir, dan spasi ganda di tengah
    private static String rapikan(String teks) {
        return teks == null ? "" : teks.trim().replaceAll("\\s+", " ");
    }

    // equals() dan hashCode() dipakai HashSet untuk mencegah duplikasi
    @Override
    public boolean equals(Object objek) {
        return objek instanceof Nasabah lain && nama.equalsIgnoreCase(lain.nama);
    }

    @Override
    public int hashCode() {
        return nama.toLowerCase(Locale.ROOT).hashCode();
    }

    // Teks yang tampil di JComboBox
    @Override
    public String toString() {
        return nama;
    }
}
