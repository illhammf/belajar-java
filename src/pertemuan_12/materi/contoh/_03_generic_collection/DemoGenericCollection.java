package pertemuan_12.materi.contoh._03_generic_collection;

import java.util.ArrayList;

public class DemoGenericCollection {

    public static void main(String[] args) {

        // ArrayList dengan tipe data String.
        ArrayList<String> daftarMahasiswa = new ArrayList<>();

        daftarMahasiswa.add("Ilham");
        daftarMahasiswa.add("Adelia");
        daftarMahasiswa.add("Dafa");

        System.out.println("=== DAFTAR MAHASISWA ===");

        for (String nama : daftarMahasiswa) {
            System.out.println(nama);
        }

        // ArrayList dengan tipe data Integer.
        ArrayList<Integer> daftarNilai = new ArrayList<>();

        daftarNilai.add(85);
        daftarNilai.add(90);
        daftarNilai.add(78);

        System.out.println("\n=== DAFTAR NILAI ===");

        for (Integer nilai : daftarNilai) {
            System.out.println(nilai);
        }

        // Menghitung rata-rata nilai.
        int total = 0;

        for (Integer nilai : daftarNilai) {
            total += nilai;
        }

        double rataRata = (double) total / daftarNilai.size();

        System.out.println("\nJumlah nilai : " + daftarNilai.size());
        System.out.println("Total nilai  : " + total);
        System.out.println("Rata-rata    : " + rataRata);

        // Contoh pengambilan data berdasarkan indeks.
        System.out.println("\nMahasiswa pertama: " + daftarMahasiswa.get(0));
        System.out.println("Nilai pertama    : " + daftarNilai.get(0));
    }
}
