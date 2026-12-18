package pertemuan_12.materi.contoh._10_deque;

import java.util.ArrayDeque;
import java.util.Deque;

public class DemoDeque {
    public static void main(String[] args) {

        Deque<String> antrean = new ArrayDeque<>();

        System.out.println("=== MENAMBAHKAN DATA ===");

        antrean.addFirst("Ilham");
        antrean.addLast("Adelia");
        antrean.addLast("Dafa");
        antrean.addFirst("Angga");

        System.out.println("Isi Deque: " + antrean);

        System.out.println("\n=== MELIHAT DATA ===");

        System.out.println("Elemen depan: " + antrean.peekFirst());
        System.out.println("Elemen belakang: " + antrean.peekLast());
        System.out.println("Jumlah elemen: " + antrean.size());

        System.out.println("\n=== MENGHAPUS DATA ===");

        System.out.println("Dihapus dari depan: "
                + antrean.removeFirst());

        System.out.println("Dihapus dari belakang: "
                + antrean.removeLast());

        System.out.println("Isi Deque sekarang: " + antrean);

        System.out.println("\n=== MENAMBAHKAN DATA KEMBALI ===");

        antrean.offerFirst("Budi");
        antrean.offerLast("Citra");

        System.out.println("Isi Deque: " + antrean);

        System.out.println("\n=== MENGAMBIL SELURUH DATA ===");

        while (!antrean.isEmpty()) {
            System.out.println("Mengambil: " + antrean.pollFirst());
        }

        System.out.println("\n=== KONDISI AKHIR ===");

        System.out.println("Isi Deque: " + antrean);
        System.out.println("Apakah kosong? " + antrean.isEmpty());
    }
}
