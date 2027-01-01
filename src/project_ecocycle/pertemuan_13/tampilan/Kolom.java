package project_ecocycle.pertemuan_13.tampilan;

import java.util.Comparator;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;

import project_ecocycle.pertemuan_13.model.KategoriSampah;

// Pengaturan satu kolom pada Tabel. T adalah jenis objek setiap barisnya,
// misalnya Kolom<Nasabah>. Method pengaturannya mengembalikan this agar dapat
// dipanggil berantai: new Kolom<>(...).barisKedua(...).tetap()
class Kolom<T> {

    final String judul;
    final int lebar;
    final Function<T, String> isi;

    Function<T, String> keterangan;       // Baris kedua, boleh null
    Function<T, KategoriSampah> kategori;  // Kotak warna, boleh null
    Comparator<T> urutan;
    boolean lebarTetap;
    boolean rataKanan;
    boolean lencana;

    Kolom(String judul, int lebar, Function<T, String> isi) {
        this.judul = judul;
        this.lebar = lebar;
        this.isi = isi;
        this.urutan = Comparator.comparing(isi, String.CASE_INSENSITIVE_ORDER);
    }

    // Dua baris teks dalam satu sel, sehingga tabel tidak terlalu banyak kolom
    Kolom<T> barisKedua(Function<T, String> keterangan) {
        this.keterangan = keterangan;
        return this;
    }

    Kolom<T> denganWarna(Function<T, KategoriSampah> kategori) {
        this.kategori = kategori;
        return this;
    }

    // Angka rata kanan dan diurutkan menurut nilainya, bukan menurut teksnya.
    // Sebagai teks, "Rp9.000" dianggap lebih besar daripada "Rp10.000".
    Kolom<T> angka(ToDoubleFunction<T> nilai) {
        this.urutan = Comparator.comparingDouble(nilai);
        this.rataKanan = true;
        return tetap();
    }

    Kolom<T> urutkan(Comparator<T> urutan) {
        this.urutan = urutan;
        return this;
    }

    Kolom<T> sebagaiLencana() {
        this.lencana = true;
        return tetap();
    }

    // Lebarnya tidak ikut berubah ketika jendela diperbesar
    Kolom<T> tetap() {
        this.lebarTetap = true;
        return this;
    }
}
