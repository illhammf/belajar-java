package pertemuan_12.materi.contoh._06_treeset;

import java.util.TreeSet;

public class DemoTreeSet {

    public static void main(String[] args) {

        // Membuat TreeSet untuk menyimpan nilai mahasiswa.
        TreeSet<Integer> daftarNilai = new TreeSet<>();

        System.out.println("=== MENAMBAHKAN NILAI ===");

        daftarNilai.add(85);
        daftarNilai.add(70);
        daftarNilai.add(95);
        daftarNilai.add(80);
        daftarNilai.add(70);

        System.out.println("Daftar nilai: " + daftarNilai);

        System.out.println("\n=== INFORMASI COLLECTION ===");

        System.out.println("Jumlah nilai: " + daftarNilai.size());
        System.out.println("Nilai terkecil: " + daftarNilai.first());
        System.out.println("Nilai terbesar: " + daftarNilai.last());

        System.out.println("\n=== PENCARIAN NILAI ===");

        System.out.println("Apakah nilai 85 tersedia? "
                + daftarNilai.contains(85));

        System.out.println("Apakah nilai 60 tersedia? "
                + daftarNilai.contains(60));

        System.out.println("\n=== NILAI BERDASARKAN BATAS ===");

        System.out.println("Nilai di bawah 85: "
                + daftarNilai.headSet(85));

        System.out.println("Nilai mulai dari 80: "
                + daftarNilai.tailSet(80));

        System.out.println("Nilai antara 70 dan 95: "
                + daftarNilai.subSet(70, 95));

        System.out.println("\n=== MENGHAPUS NILAI ===");

        daftarNilai.remove(80);

        System.out.println("Setelah menghapus 80: " + daftarNilai);

        System.out.println("\n=== MENAMPILKAN SELURUH NILAI ===");

        for (Integer nilai : daftarNilai) {
            System.out.println("- " + nilai);
        }

        daftarNilai.clear();

        System.out.println("\nApakah TreeSet kosong? "
                + daftarNilai.isEmpty());
    }
}
