package pertemuan_03.contoh;

public class BreakContinue1 {

    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {

            // continue melewati sisa putaran ini, lalu lanjut ke i berikutnya
            if (i == 3) {
                continue;
            }

            // break menghentikan seluruh perulangan
            if (i == 6) {
                break;
            }

            System.out.println("Nilai i: " + i);
        }

        System.out.println("Perulangan selesai.");
    }
}
