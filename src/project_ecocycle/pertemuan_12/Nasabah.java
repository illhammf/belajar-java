package project_ecocycle.pertemuan_12;

import java.util.Locale;

// Data nasabah. Dua nasabah dianggap sama jika namanya sama
// tanpa membedakan huruf besar dan kecil.
public class Nasabah {

    private static final String KOSONG = "-";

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

    // Nama menentukan hashCode. Jika objek sudah ada di HashSet,
    // keluarkan dulu sebelum namanya diubah, lalu masukkan kembali.
    public void setNama(String nama) {
        if (nama == null || nama.isBlank()) {
            throw new IllegalArgumentException(
                    "Nama nasabah tidak boleh kosong."
            );
        }

        this.nama = rapikan(nama);
    }

    public String getNoHp() {
        return noHp;
    }

    // Nomor HP boleh dikosongkan.
    public void setNoHp(String noHp) {
        if (noHp == null || noHp.isBlank() || noHp.trim().equals(KOSONG)) {
            this.noHp = KOSONG;
            return;
        }

        String nomor = noHp.replaceAll("[\\s-]", "");

        if (!nomor.matches("\\+?\\d{8,15}")) {
            throw new IllegalArgumentException(
                    "Nomor HP harus terdiri dari 8-15 angka."
            );
        }

        this.noHp = nomor;
    }

    public String getAlamat() {
        return alamat;
    }

    // Alamat boleh dikosongkan.
    public void setAlamat(String alamat) {
        this.alamat = alamat == null || alamat.isBlank()
                ? KOSONG
                : rapikan(alamat);
    }

    public boolean bernama(String namaLain) {
        return nama.equalsIgnoreCase(rapikan(namaLain));
    }

    public void tampilkanInformasi() {
        System.out.println("Nama   : " + nama);
        System.out.println("No. HP : " + noHp);
        System.out.println("Alamat : " + alamat);
    }

    // Menghapus spasi di awal, akhir, dan spasi ganda di tengah.
    private static String rapikan(String teks) {
        return teks.trim().replaceAll("\\s+", " ");
    }

    // equals() dan hashCode() dipakai HashSet untuk mencegah duplikasi.
    @Override
    public boolean equals(Object objek) {
        return objek instanceof Nasabah lain
                && nama.equalsIgnoreCase(lain.nama);
    }

    @Override
    public int hashCode() {
        return nama.toLowerCase(Locale.ROOT).hashCode();
    }
}
