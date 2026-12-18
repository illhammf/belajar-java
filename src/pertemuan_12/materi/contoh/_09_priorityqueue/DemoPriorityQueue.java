package pertemuan_12.materi.contoh._09_priorityqueue;

import java.util.PriorityQueue;

public class DemoPriorityQueue {
    public static void main(String[] args) {

        PriorityQueue<Integer> antreanPrioritas = new PriorityQueue<>();

        System.out.println("=== MENAMBAHKAN PRIORITAS ===");

        antreanPrioritas.offer(4);
        antreanPrioritas.offer(2);
        antreanPrioritas.offer(5);
        antreanPrioritas.offer(1);
        antreanPrioritas.offer(3);

        System.out.println("PriorityQueue: " + antreanPrioritas);

        System.out.println("\n=== INFORMASI ANTREAN ===");

        System.out.println("Jumlah elemen: " + antreanPrioritas.size());
        System.out.println("Prioritas tertinggi: " + antreanPrioritas.peek());

        System.out.println("\n=== MEMPROSES ANTREAN ===");

        while (!antreanPrioritas.isEmpty()) {
            Integer prioritas = antreanPrioritas.poll();

            System.out.println("Memproses prioritas: " + prioritas);
        }

        System.out.println("\n=== KONDISI ANTREAN ===");

        System.out.println("Jumlah elemen: " + antreanPrioritas.size());
        System.out.println("Apakah antrean kosong? "
                + antreanPrioritas.isEmpty());
    }
}
