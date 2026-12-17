package pertemuan_12.materi.contoh._01_arraylist;

import java.util.ArrayList;

public class DemoArrayList {

    public static void main(String[] args) {

        // Membuat ArrayList untuk menyimpan nama mahasiswa.
        ArrayList<String> daftarMahasiswa = new ArrayList<>();

        // Menambahkan data ke dalam ArrayList.
        daftarMahasiswa.add("Ilham");
        daftarMahasiswa.add("Adelia");
        daftarMahasiswa.add("Dafa");
        daftarMahasiswa.add("Angga");

        System.out.println("=== DAFTAR MAHASISWA ===");

        // Menampilkan seluruh data menggunakan perulangan.
        for (int i = 0; i < daftarMahasiswa.size(); i++) {
            System.out.println(
                    (i + 1) + ". " + daftarMahasiswa.get(i)
            );
        }

        // Menampilkan jumlah data.
        System.out.println("\nJumlah mahasiswa: "
                + daftarMahasiswa.size());

        // Mengambil data berdasarkan indeks.
        System.out.println("Mahasiswa indeks ke-0: "
                + daftarMahasiswa.get(0));
    }
}
