package pertemuan_03.contoh;

public class For1 {

    public static void main(String[] args) {

        // Dimulai dari 1, diulang selama i <= 5, lalu i bertambah 1
        for (int i = 1; i <= 5; i++) {
            System.out.println("Perulangan ke-" + i);
        }

        // i-- mengurangi nilai i, sehingga hitungannya mundur
        for (int i = 3; i >= 1; i--) {
            System.out.println("Hitung mundur: " + i);
        }

        // Baris ini dijalankan setelah kedua perulangan selesai
        System.out.println("Selesai!");
    }
}
