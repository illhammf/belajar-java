public class Hitung {
    public static void main(String[] args) {
        String jenis = "Botol PET";   //# Variabel `jenis` menyimpan teks.
        int harga = 3000;   //# `int` menyimpan bilangan bulat. Isinya {harga}.
        double berat = 2.5;   //# `double` menyimpan bilangan desimal. Isinya {berat}.

        double total = harga * berat;   //# Sisi kanan dihitung dulu: 3000 × 2.5. Hasilnya {total} disimpan ke `total`.
        total += 500;   //# Singkatan dari `total = total + 500`. Dari {lama:total} menjadi {total}.

        int bulat = (int) berat;   //# `(int)` membuang angka di belakang koma. 2.5 menjadi {bulat}, tidak dibulatkan ke atas.
        int sisa = 17 % 5;   //# `%` memberi sisa pembagian. 17 dibagi 5 bersisa {sisa}.
        boolean banyak = berat > 5;   //# Perbandingan menghasilkan `true` atau `false`. Karena 2.5 tidak lebih dari 5, hasilnya {banyak}.

        System.out.println(jenis + ": Rp" + total);   //# Teks dan angka digabung dengan `+`, lalu dicetak ke layar.
    }
}
