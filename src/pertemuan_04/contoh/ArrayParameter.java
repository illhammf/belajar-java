package pertemuan_04.contoh;

import java.util.Arrays;

public class ArrayParameter {

    // Menerima array, lalu mengembalikan jumlah seluruh isinya
    public static int hitungTotal(int[] data) {
        int total = 0;

        for (int angka : data) {
            total = total + angka;
        }

        return total;
    }

    // Mengubah isi array yang dikirim oleh pemanggil
    public static void tambahBonus(int[] data, int bonus) {
        for (int i = 0; i < data.length; i++) {
            data[i] = data[i] + bonus;
        }
    }

    // Membuat array baru, lalu mengembalikannya
    public static int[] buatKelipatan(int angka, int jumlah) {
        int[] hasil = new int[jumlah];

        for (int i = 0; i < hasil.length; i++) {
            hasil[i] = angka * (i + 1);
        }

        return hasil;
    }

    public static void main(String[] args) {

        int[] nilai = {80, 75, 90};

        // Arrays.toString() mengubah isi array menjadi teks yang dapat dibaca
        System.out.println("Nilai awal       : " + Arrays.toString(nilai));
        System.out.println("Total            : " + hitungTotal(nilai));

        // Array asli ikut berubah, berbeda dengan parameter bertipe int biasa
        tambahBonus(nilai, 5);
        System.out.println("Setelah bonus 5  : " + Arrays.toString(nilai));

        int[] kelipatan = buatKelipatan(3, 4);
        System.out.println("Kelipatan 3      : " + Arrays.toString(kelipatan));
    }
}
