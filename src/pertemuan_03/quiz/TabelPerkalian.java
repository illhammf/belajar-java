package pertemuan_03.quiz;

import java.util.Scanner;

public class TabelPerkalian {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan: ");
        int bilangan = input.nextInt();

        System.out.println("=== TABEL PERKALIAN " + bilangan + " ===");

        // Pengalinya selalu 1 sampai 10
        for (int i = 1; i <= 10; i++) {
            System.out.println(bilangan + " x " + i + " = " + (bilangan * i));
        }

        input.close();
    }
}
