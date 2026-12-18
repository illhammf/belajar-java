package pertemuan_12.materi.contoh._05_hashset;

import java.util.HashSet;

public class DemoHashSet {

    public static void main(String[] args) {

        // Membuat HashSet untuk menyimpan nama mahasiswa.
        HashSet<String> daftarMahasiswa = new HashSet<>();

        System.out.println("=== MENAMBAHKAN DATA ===");

        daftarMahasiswa.add("Ilham");
        daftarMahasiswa.add("Adelia");
        daftarMahasiswa.add("Dafa");
        daftarMahasiswa.add("Angga");

        // Mencoba menambahkan data duplikat.
        boolean hasilTambah = daftarMahasiswa.add("Ilham");

        System.out.println("Berhasil menambahkan Ilham kembali? " + hasilTambah);

        System.out.println("\n=== DAFTAR MAHASISWA ===");

        for (String nama : daftarMahasiswa) {
            System.out.println("- " + nama);
        }

        System.out.println("\nJumlah mahasiswa: " + daftarMahasiswa.size());

        // Memeriksa keberadaan elemen.
        System.out.println("\n=== PENCARIAN DATA ===");

        System.out.println(
                "Apakah Adelia terdaftar? " +
                daftarMahasiswa.contains("Adelia")
        );

        System.out.println(
                "Apakah Budi terdaftar? " +
                daftarMahasiswa.contains("Budi")
        );

        // Menghapus elemen.
        System.out.println("\n=== MENGHAPUS DATA ===");

        daftarMahasiswa.remove("Dafa");

        for (String nama : daftarMahasiswa) {
            System.out.println("- " + nama);
        }

        System.out.println("Jumlah mahasiswa setelah penghapusan: "
                + daftarMahasiswa.size());

        // Menghapus seluruh elemen.
        daftarMahasiswa.clear();

        System.out.println("\nApakah HashSet kosong? "
                + daftarMahasiswa.isEmpty());
    }
}
