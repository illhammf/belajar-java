package pertemuan_12.materi.contoh._12_linkedhashmap;

import java.util.LinkedHashMap;
import java.util.Map;

public class DemoLinkedHashMap {
    public static void main(String[] args) {

        Map<String, String> mahasiswa = new LinkedHashMap<>();

        System.out.println("=== MENAMBAHKAN DATA MAHASISWA ===");

        mahasiswa.put("2026001", "Ilham");
        mahasiswa.put("2026002", "Adelia");
        mahasiswa.put("2026003", "Dafa");
        mahasiswa.put("2026004", "Angga");

        System.out.println("Data mahasiswa: " + mahasiswa);

        System.out.println("\n=== MENAMPILKAN DATA ===");

        for (Map.Entry<String, String> data : mahasiswa.entrySet()) {
            System.out.println(
                    "NIM: " + data.getKey()
                    + " | Nama: " + data.getValue()
            );
        }

        System.out.println("\n=== MENGAKSES DATA ===");

        System.out.println("Nama mahasiswa 2026002: "
                + mahasiswa.get("2026002"));

        System.out.println("\n=== MEMPERBARUI DATA ===");

        mahasiswa.put("2026002", "Adelia Rizky");

        System.out.println("Setelah diperbarui: " + mahasiswa);

        System.out.println("\n=== MENAMBAHKAN DATA BARU ===");

        mahasiswa.put("2026005", "Budi");

        System.out.println("Setelah menambahkan Budi: " + mahasiswa);

        System.out.println("\n=== MENGHAPUS DATA ===");

        mahasiswa.remove("2026003");

        System.out.println("Setelah menghapus Dafa: " + mahasiswa);

        System.out.println("\n=== INFORMASI MAP ===");

        System.out.println("Jumlah mahasiswa: " + mahasiswa.size());
        System.out.println("Daftar NIM: " + mahasiswa.keySet());
        System.out.println("Daftar nama: " + mahasiswa.values());

        System.out.println("\n=== MEMERIKSA DATA ===");

        System.out.println("Apakah NIM 2026001 tersedia? "
                + mahasiswa.containsKey("2026001"));

        System.out.println("Apakah nama Ilham tersedia? "
                + mahasiswa.containsValue("Ilham"));

        System.out.println("\n=== MENGHAPUS SELURUH DATA ===");

        mahasiswa.clear();

        System.out.println("Data mahasiswa: " + mahasiswa);
        System.out.println("Apakah Map kosong? " + mahasiswa.isEmpty());
    }
}
