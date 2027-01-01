package pertemuan_03.quiz;

import java.util.Scanner;

public class TebakAngka {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Math.random() menghasilkan 0.0 sampai kurang dari 1.0.
        // Setelah dikali 10 dan ditambah 1, hasilnya menjadi angka 1 sampai 10.
        int angkaRahasia = (int) (Math.random() * 10) + 1;
        int tebakan = 0;
        int percobaan = 0;

        System.out.println("=== TEBAK ANGKA 1 SAMPAI 10 ===");

        // Diulang sampai tebakannya benar
        while (tebakan != angkaRahasia) {

            System.out.print("Tebakan kamu: ");
            tebakan = input.nextInt();
            percobaan++;

            if (tebakan < angkaRahasia) {
                System.out.println("Terlalu kecil.");
            } else if (tebakan > angkaRahasia) {
                System.out.println("Terlalu besar.");
            }
        }

        System.out.println("Benar! Kamu menebak dalam " + percobaan + " percobaan.");

        input.close();
    }
}
