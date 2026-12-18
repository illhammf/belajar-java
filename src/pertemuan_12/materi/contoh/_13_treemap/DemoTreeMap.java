package pertemuan_12.materi.contoh._13_treemap;

import java.util.Map;
import java.util.TreeMap;

public class DemoTreeMap {
    public static void main(String[] args) {

        Map<Integer, String> mahasiswa = new TreeMap<>();

        System.out.println("=== MENAMBAHKAN DATA MAHASISWA ===");

        mahasiswa.put(2026004, "Angga");
        mahasiswa.put(2026002, "Adelia");
        mahasiswa.put(2026001, "Ilham");
        mahasiswa.put(2026003, "Dafa");

        System.out.println("Data mahasiswa: " + mahasiswa);

        System.out.println("\n=== MENAMPILKAN DATA ===");

        for (Map.Entry<Integer, String> data : mahasiswa.entrySet()) {
            System.out.println(
                    "NIM: " + data.getKey()
                    + " | Nama: " + data.getValue()
            );
        }

        System.out.println("\n=== MENGAKSES DATA ===");

        System.out.println("Mahasiswa dengan NIM 2026002: "
                + mahasiswa.get(2026002));

        System.out.println("\n=== MEMERIKSA DATA ===");

        System.out.println("Apakah NIM 2026001 tersedia? "
                + mahasiswa.containsKey(2026001));

        System.out.println("Apakah nama Ilham tersedia? "
                + mahasiswa.containsValue("Ilham"));

        System.out.println("\n=== MENAMBAHKAN DATA BARU ===");

        mahasiswa.put(2026005, "Budi");

        System.out.println("Data setelah penambahan: " + mahasiswa);

        System.out.println("\n=== MENGHAPUS DATA ===");

        mahasiswa.remove(2026003);

        System.out.println("Data setelah penghapusan: " + mahasiswa);

        System.out.println("\n=== INFORMASI TREE MAP ===");

        System.out.println("Jumlah mahasiswa: " + mahasiswa.size());
        System.out.println("Key terkecil: "
                + ((TreeMap<Integer, String>) mahasiswa).firstKey());
        System.out.println("Key terbesar: "
                + ((TreeMap<Integer, String>) mahasiswa).lastKey());

        System.out.println("\n=== MENGHAPUS SELURUH DATA ===");

        mahasiswa.clear();

        System.out.println("Data mahasiswa: " + mahasiswa);
        System.out.println("Apakah Map kosong? " + mahasiswa.isEmpty());
    }
}
