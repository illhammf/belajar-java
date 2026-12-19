package pertemuan_12.kuis.soal_2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        boolean berhasil = false;

        System.out.println("===== PROGRAM BIAYA PARKIR =====");

        while (!berhasil) {

            try {

                System.out.println("\n1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");

                System.out.print("Pilih jenis kendaraan : ");
                int pilihan = input.nextInt();

                // Referensi superclass untuk polymorphism
                Kendaraan kendaraan;

                switch (pilihan) {
                    case 1:
                        kendaraan = new Motor();
                        break;

                    case 2:
                        kendaraan = new Mobil();
                        break;

                    case 3:
                        kendaraan = new Bus();
                        break;

                    default:
                        throw new IllegalArgumentException(
                            "Pilihan kendaraan tidak tersedia."
                        );
                }

                System.out.print("Masukkan lama parkir : ");
                int jam = input.nextInt();

                // Validasi lama parkir
                if (jam <= 0) {
                    throw new IllegalArgumentException(
                        "Lama parkir harus lebih dari 0."
                    );
                }

                // Perhitungan biaya melalui polymorphism
                int totalBiaya = kendaraan.hitungBiaya(jam);

                // Menampilkan struk parkir
                System.out.println("\n===== STRUK PARKIR =====");
                System.out.println(
                    "Jenis kendaraan : " + kendaraan.getNamaKendaraan()
                );
                System.out.println(
                    "Tarif per jam : Rp" + kendaraan.getTarifPerJam()
                );
                System.out.println(
                    "Lama parkir : " + jam + " jam"
                );
                System.out.println(
                    "Total biaya : Rp" + totalBiaya
                );

                berhasil = true;

            } catch (InputMismatchException e) {

                System.out.println("Input harus berupa angka.");

                // Menghapus input yang tidak valid
                input.next();

            } catch (IllegalArgumentException e) {

                System.out.println(e.getMessage());

            } finally {

                System.out.println(
                    "Proses pengecekan parkir selesai."
                );

            }

            if (!berhasil) {
                System.out.println("Silakan masukkan kembali data.");
            }
        }

        input.close();
    }
}
