package pertemuan_12.materi.contoh._04_array_vs_arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class DemoArrayVsArrayList {

    public static void main(String[] args) {

        // =====================================
        // 1. PENGGUNAAN ARRAY
        // =====================================

        System.out.println("=== PENGGUNAAN ARRAY ===");

        String[] daftarArray = {
            "Ilham", "Adelia", "Dafa"
        };

        System.out.println("Daftar mahasiswa:");

        for (int i = 0; i < daftarArray.length; i++) {
            System.out.println((i + 1) + ". " + daftarArray[i]);
        }

        System.out.println("Jumlah data: " + daftarArray.length);

        // Array memiliki ukuran tetap.
        // Untuk menambahkan data, kita perlu membuat array baru.
        daftarArray = Arrays.copyOf(daftarArray, daftarArray.length + 1);
        daftarArray[3] = "Angga";

        System.out.println("\nSetelah menambahkan data:");

        for (String nama : daftarArray) {
            System.out.println("- " + nama);
        }

        // =====================================
        // 2. PENGGUNAAN ARRAYLIST
        // =====================================

        System.out.println("\n=== PENGGUNAAN ARRAYLIST ===");

        ArrayList<String> daftarList = new ArrayList<>();

        daftarList.add("Ilham");
        daftarList.add("Adelia");
        daftarList.add("Dafa");

        System.out.println("Daftar mahasiswa:");

        for (int i = 0; i < daftarList.size(); i++) {
            System.out.println((i + 1) + ". " + daftarList.get(i));
        }

        System.out.println("Jumlah data: " + daftarList.size());

        // ArrayList dapat menambah data secara dinamis.
        daftarList.add("Angga");

        System.out.println("\nSetelah menambahkan data:");

        for (String nama : daftarList) {
            System.out.println("- " + nama);
        }

        // Menghapus data berdasarkan objek.
        daftarList.remove("Adelia");

        System.out.println("\nSetelah menghapus Adelia:");

        for (String nama : daftarList) {
            System.out.println("- " + nama);
        }

        System.out.println("Jumlah data akhir: " + daftarList.size());

        // =====================================
        // 3. PERBANDINGAN
        // =====================================

        System.out.println("\n=== PERBANDINGAN ===");
        System.out.println("Jumlah elemen Array     : " + daftarArray.length);
        System.out.println("Jumlah elemen ArrayList : " + daftarList.size());
    }
}
