package pertemuan_03.contoh;

public class For2 {

    public static void main(String[] args) {

        // Dibuat di luar perulangan agar nilainya tidak kembali ke 0
        int total = 0;

        for (int i = 1; i <= 10; i++) {

            // Hanya bilangan genap yang dijumlahkan
            if (i % 2 == 0) {
                total = total + i;
                System.out.println("Ditambah " + i + ", total = " + total);
            }
        }

        System.out.println("Jumlah bilangan genap 1-10: " + total);
    }
}
