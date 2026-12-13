package pertemuan_11.materi.contoh.contoh_03_exception_catch;

import java.util.Scanner;

public class DemoExceptionCatch {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] mahasiswa = { // membuat array mahasiswa
            "Ilham",
            "Adelia",
            "Dafa",
            "Angga",
            "Muhammad"
        };

        System.out.println("================================");
        System.out.println("     DEMO EXCEPTION CATCH JAVA");
        System.out.println("================================");

        System.out.println("\nDaftar Mahasiswa:");

        for (int i = 0; i < mahasiswa.length; i++) {
            System.out.println(
                "Index " + i + " : " + mahasiswa[i]
            );
        }

        try { // blok try berisi operasi yang berpotensi menimbulkan exception

            System.out.print("\nMasukkan indeks mahasiswa: ");
            int index = Integer.parseInt(input.nextLine());

            System.out.println("\n=== DATA MAHASISWA ===");
            System.out.println("Nama: " + mahasiswa[index]);

        } catch (Exception e) { // blok catch menangkap exception yang terjadi pada blok try

            System.out.println("\nTerjadi kesalahan!");

            System.out.println(
                "Jenis Exception: " + e.getClass().getSimpleName()
            );

            System.out.println(
                "Pesan Exception: " + e.getMessage()
            );

            System.out.println(
                "Pastikan indeks yang dimasukkan tersedia dan berupa angka."
            );
        }

        System.out.println("\nProgram selesai.");

        input.close();
    }
}
