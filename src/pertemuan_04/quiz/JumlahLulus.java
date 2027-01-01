package pertemuan_04.quiz;

import java.util.Scanner;

public class JumlahLulus {

    // Menghitung banyaknya nilai yang mencapai batas lulus
    public static int hitungLulus(int[] nilai, int batas) {
        int jumlah = 0;

        for (int n : nilai) {
            if (n >= batas) {
                jumlah++;
            }
        }

        return jumlah;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Index yang sama pada kedua array menunjuk mahasiswa yang sama
        String[] nama = {"Ilham", "Adelia", "Dafa", "Angga"};
        int[] nilai = {85, 90, 60, 75};

        System.out.print("Batas nilai lulus: ");
        int batas = input.nextInt();

        for (int i = 0; i < nama.length; i++) {
            if (nilai[i] >= batas) {
                System.out.println(nama[i] + " (" + nilai[i] + "): Lulus");
            } else {
                System.out.println(nama[i] + " (" + nilai[i] + "): Tidak lulus");
            }
        }

        System.out.println("Jumlah yang lulus: " + hitungLulus(nilai, batas));

        input.close();
    }
}
