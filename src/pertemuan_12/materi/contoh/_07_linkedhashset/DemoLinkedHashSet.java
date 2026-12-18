package pertemuan_12.materi.contoh._07_linkedhashset;

import java.util.LinkedHashSet;

public class DemoLinkedHashSet {
    public static void main(String[] args) {

        LinkedHashSet<String> daftarMahasiswa = new LinkedHashSet<>();

        System.out.println("=== MENAMBAHKAN DATA ===");

        daftarMahasiswa.add("Ilham");
        daftarMahasiswa.add("Adelia");
        daftarMahasiswa.add("Dafa");
        daftarMahasiswa.add("Angga");
        daftarMahasiswa.add("Ilham");

        System.out.println("Daftar mahasiswa: " + daftarMahasiswa);

        System.out.println("\n=== INFORMASI COLLECTION ===");

        System.out.println("Jumlah mahasiswa: " + daftarMahasiswa.size());
        System.out.println("Apakah Ilham tersedia? "
                + daftarMahasiswa.contains("Ilham"));
        System.out.println("Apakah Budi tersedia? "
                + daftarMahasiswa.contains("Budi"));

        System.out.println("\n=== MENAMPILKAN DATA ===");

        for (String mahasiswa : daftarMahasiswa) {
            System.out.println("- " + mahasiswa);
        }

        System.out.println("\n=== MENGHAPUS DATA ===");

        daftarMahasiswa.remove("Dafa");

        System.out.println("Setelah menghapus Dafa: "
                + daftarMahasiswa);

        System.out.println("\n=== MENAMBAHKAN DATA BARU ===");

        daftarMahasiswa.add("Budi");

        System.out.println("Setelah menambahkan Budi: "
                + daftarMahasiswa);

        System.out.println("\n=== MENGHAPUS SELURUH DATA ===");

        daftarMahasiswa.clear();

        System.out.println("Daftar mahasiswa: " + daftarMahasiswa);
        System.out.println("Apakah collection kosong? "
                + daftarMahasiswa.isEmpty());
    }
}
