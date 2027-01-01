public class Bintang {
    public static void main(String[] args) {
        for (int baris = 1; baris <= 3; baris++) {   //# Perulangan luar: sekarang `baris` ke-{baris}. ## `baris` sudah 4. Perulangan luar berhenti.
            for (int i = 1; i <= baris; i++) {   //# Perulangan dalam: `i` = {i}, masih ≤ {baris}. ## Bintang untuk baris ini sudah cukup.
                System.out.print("* ");   //# Satu bintang dicetak tanpa pindah baris.
            }
            System.out.println();   //# Pindah ke baris baru, lalu kembali ke perulangan luar.
        }
    }
}
