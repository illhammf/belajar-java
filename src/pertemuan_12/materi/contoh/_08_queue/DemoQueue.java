package pertemuan_12.materi.contoh._08_queue;

import java.util.LinkedList;
import java.util.Queue;

public class DemoQueue {
    public static void main(String[] args) {

        Queue<String> antrean = new LinkedList<>();

        System.out.println("=== MENAMBAHKAN ANTREAN ===");

        antrean.offer("Ilham");
        antrean.offer("Adelia");
        antrean.offer("Dafa");
        antrean.offer("Angga");

        System.out.println("Daftar antrean: " + antrean);

        System.out.println("\n=== INFORMASI ANTREAN ===");

        System.out.println("Jumlah antrean: " + antrean.size());
        System.out.println("Antrean terdepan: " + antrean.peek());
        System.out.println("Apakah Budi mengantre? "
                + antrean.contains("Budi"));

        System.out.println("\n=== MELAYANI ANTREAN ===");

        String pelangganDilayani = antrean.poll();

        System.out.println("Pelanggan yang dilayani: "
                + pelangganDilayani);

        System.out.println("Sisa antrean: " + antrean);

        System.out.println("\n=== MENAMBAHKAN ANTREAN BARU ===");

        antrean.offer("Budi");

        System.out.println("Daftar antrean: " + antrean);

        System.out.println("\n=== MELAYANI SELURUH ANTREAN ===");

        while (!antrean.isEmpty()) {
            String pelanggan = antrean.poll();

            System.out.println("Melayani: " + pelanggan);
        }

        System.out.println("\n=== KONDISI ANTREAN ===");

        System.out.println("Daftar antrean: " + antrean);
        System.out.println("Apakah antrean kosong? "
                + antrean.isEmpty());
    }
}
