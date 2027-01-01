package pertemuan_04.quiz;

import java.util.Scanner;

public class BalikArray {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] angka = new int[5];

        for (int i = 0; i < angka.length; i++) {
            System.out.print("Angka ke-" + (i + 1) + ": ");
            angka[i] = input.nextInt();
        }

        System.out.print("Urutan terbalik: ");

        // Mulai dari index terakhir, lalu mundur sampai index 0
        for (int i = angka.length - 1; i >= 0; i--) {
            System.out.print(angka[i] + " ");
        }

        System.out.println();

        input.close();
    }
}
