package pertemuan_03.quiz;

import java.util.Scanner;

public class JumlahBilangan {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan terakhir: ");
        int batas = input.nextInt();

        int total = 0;

        // Menjumlahkan 1 + 2 + 3 + ... sampai batas
        for (int i = 1; i <= batas; i++) {
            total = total + i;
        }

        System.out.println(
            "Jumlah bilangan 1 sampai " + batas + " adalah " + total
        );

        input.close();
    }
}
