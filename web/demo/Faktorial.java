public class Faktorial {
    static int faktorial(int n) {
        if (n == 1) {   //# `n` adalah 1. Ini batas berhentinya. ## `n` adalah {n}, belum 1. Lanjut ke bawah.
            return 1;   //# Kembalikan 1. Mulai dari sini kotak di stack selesai satu per satu.
        }
        return n * faktorial(n - 1);   //# {lama:n} × faktorial berikutnya. Karena belum tahu hasilnya, method memanggil dirinya sendiri dan menunggu. >> Jawaban dari kotak di atasnya sudah datang. Dikalikan dengan {n}, lalu dikembalikan.
    }

    public static void main(String[] args) {
        int hasil = faktorial(4);   //# Menghitung 4! = 4 × 3 × 2 × 1. Perhatikan stack-nya bertumpuk. >> Semua kotak sudah selesai. `hasil` berisi {hasil}.
        System.out.println("4! = " + hasil);   //# Hasilnya dicetak.
    }
}
