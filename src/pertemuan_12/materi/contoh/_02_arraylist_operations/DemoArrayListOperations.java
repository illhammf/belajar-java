package pertemuan_12.materi.contoh._02_arraylist_operations;

import java.util.ArrayList;

public class DemoArrayListOperations {

    public static void main(String[] args) {

        // Membuat ArrayList untuk menyimpan nama mahasiswa.
        ArrayList<String> daftarMahasiswa = new ArrayList<>();

        System.out.println("====================================");
        System.out.println("       DEMO ARRAYLIST OPERATIONS");
        System.out.println("====================================");

        // 1. add() - Menambahkan elemen.
        System.out.println("\n1. MENAMBAHKAN DATA");

        daftarMahasiswa.add("Ilham");
        daftarMahasiswa.add("Adelia");
        daftarMahasiswa.add("Dafa");
        daftarMahasiswa.add("Angga");

        System.out.println("Daftar mahasiswa: " + daftarMahasiswa);

        // 2. get() - Mengambil elemen berdasarkan indeks.
        System.out.println("\n2. MENGAMBIL DATA");

        String mahasiswaPertama = daftarMahasiswa.get(0);

        System.out.println("Mahasiswa indeks 0: " + mahasiswaPertama);

        // 3. set() - Mengubah elemen berdasarkan indeks.
        System.out.println("\n3. MENGUBAH DATA");

        daftarMahasiswa.set(2, "Muhammad Dafa");

        System.out.println("Setelah perubahan: " + daftarMahasiswa);

        // 4. remove() - Menghapus elemen.
        System.out.println("\n4. MENGHAPUS DATA");

        daftarMahasiswa.remove(3);

        System.out.println("Setelah menghapus indeks 3: " + daftarMahasiswa);

        daftarMahasiswa.remove("Adelia");

        System.out.println("Setelah menghapus Adelia: " + daftarMahasiswa);

        // 5. contains() - Memeriksa keberadaan elemen.
        System.out.println("\n5. MEMERIKSA DATA");

        boolean adaIlham = daftarMahasiswa.contains("Ilham");
        boolean adaAdelia = daftarMahasiswa.contains("Adelia");

        System.out.println("Apakah Ilham terdaftar? " + adaIlham);
        System.out.println("Apakah Adelia terdaftar? " + adaAdelia);

        // 6. indexOf() - Mencari indeks elemen.
        System.out.println("\n6. MENCARI INDEKS");

        int indeksDafa = daftarMahasiswa.indexOf("Muhammad Dafa");

        System.out.println("Indeks Muhammad Dafa: " + indeksDafa);

        // 7. size() - Menghitung jumlah elemen.
        System.out.println("\n7. MENGHITUNG JUMLAH DATA");

        System.out.println("Jumlah mahasiswa: " + daftarMahasiswa.size());

        // 8. isEmpty() - Memeriksa apakah ArrayList kosong.
        System.out.println("\n8. MEMERIKSA COLLECTION");

        System.out.println("Apakah daftar kosong? " + daftarMahasiswa.isEmpty());

        // 9. clear() - Menghapus seluruh elemen.
        System.out.println("\n9. MENGHAPUS SELURUH DATA");

        daftarMahasiswa.clear();

        System.out.println("Daftar setelah clear(): " + daftarMahasiswa);
        System.out.println("Apakah daftar kosong sekarang? " + daftarMahasiswa.isEmpty());

        System.out.println("\n====================================");
        System.out.println("       DEMO SELESAI");
        System.out.println("====================================");
    }
}

/*
Method:	                        Penjelasan:
"add(""Ilham"")"	            Menambahkan data ke dalam ArrayList
get(0)	                        Mengambil data pada indeks 0
"set(2, ""Muhammad Dafa"")"	    Mengubah data pada indeks 2
remove(3)	                    Menghapus data berdasarkan indeks 3
"remove(""Adelia"")"	        Menghapus data berdasarkan nilai
"contains(""Ilham"")"	        Memeriksa apakah data tersedia
"indexOf(""Muhammad Dafa"")"	Mengembalikan indeks data
size()	                        Menghitung jumlah elemen
isEmpty()	                    Memeriksa apakah ArrayList kosong
clear()	                        Menghapus seluruh elemen

Perhatikan perbedaan remove(3) dan remove("Adelia"):
- remove(3) menghapus elemen berdasarkan indeks.
- remove("Adelia") menghapus elemen berdasarkan nilai.

Ini penting dipahami agar tidak salah ketika mengelola data.
*/