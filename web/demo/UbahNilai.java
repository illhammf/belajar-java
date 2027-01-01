public class UbahNilai {
    static void ubah(int angka, int[] data) {
        angka = 99;   //# Yang berubah hanya salinan milik method ini. `x` di `main` tetap.
        data[0] = 99;   //# `data` menunjuk array yang sama dengan `y`, jadi array aslinya ikut berubah.
    }

    public static void main(String[] args) {
        int x = 5;   //# `x` menyimpan nilainya langsung di stack.
        int[] y = {5, 6};   //# `y` menyimpan alamat array yang berada di heap.
        ubah(x, y);   //# Kedua isi variabel disalin ke parameter: angka 5 dan alamat array.
        System.out.println(x + " dan " + y[0]);   //# `x` tetap 5, sedangkan isi array menjadi 99.
    }
}
