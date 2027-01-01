package pertemuan_03.contoh;

import java.util.Scanner;

public class DoWhile1 {

    public static void main(String[] args) {

        Scanner ctk = new Scanner(System.in);

        // Dibuat di luar do agar dapat diperiksa oleh while
        int nilai;

        // Pertanyaan selalu muncul minimal satu kali
        do {
            System.out.print("Masukkan nilai (0-100): ");
            nilai = ctk.nextInt();

            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai tidak valid, coba lagi.");
            }

        } while (nilai < 0 || nilai > 100);

        System.out.println("Nilai yang disimpan: " + nilai);

        ctk.close();
    }
}
