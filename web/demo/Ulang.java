public class Ulang {
    public static void main(String[] args) {
        int total = 0;   //# Siapkan wadah `total` yang masih kosong, yaitu {total}.

        for (int i = 1; i <= 5; i++) {   //# `i` bernilai {i}. Syarat `i <= 5` benar, jadi isi perulangan dijalankan. ## `i` sudah menjadi 6. Syarat `i <= 5` salah, perulangan berhenti.
            total += i;   //# {i} ditambahkan ke `total`. Dari {lama:total} menjadi {total}.
        }

        System.out.println("Total: " + total);   //# Hasil akhirnya dicetak. Variabel `i` sudah tidak ada karena hanya hidup di dalam perulangan.
    }
}
