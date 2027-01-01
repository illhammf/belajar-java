package pertemuan_04.contoh;

import java.util.Scanner;

public class ArrayInput {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int jumlah;

        // Ukuran array tidak boleh negatif, sehingga diperiksa lebih dulu
        do {
            System.out.print("Banyaknya nilai: ");
            jumlah = input.nextInt();

            if (jumlah < 1) {
                System.out.println("Minimal 1 nilai, coba lagi.");
            }
        } while (jumlah < 1);

        // Ukuran array mengikuti jumlah yang dimasukkan pengguna
        int[] nilai = new int[jumlah];

        // Setiap putaran mengisi satu index
        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Nilai ke-" + (i + 1) + ": ");
            nilai[i] = input.nextInt();
        }

        System.out.println("Nilai yang disimpan:");
        for (int n : nilai) {
            System.out.println("- " + n);
        }

        input.close();
    }
}
