public class Luas {
    static int hitungLuas(int panjang, int lebar) {
        int luas = panjang * lebar;   //# Di dalam method: {panjang} × {lebar} = {luas}.
        return luas;   //# Nilai {luas} dikirim kembali ke pemanggil. Kotak `hitungLuas` dibuang.
    }

    public static void main(String[] args) {
        int p = 8;   //# `main` memiliki variabel `p` berisi {p}.
        int hasil = hitungLuas(p, 3);   //# Memanggil `hitungLuas`. Nilai 8 dan 3 disalin ke parameter `panjang` dan `lebar`. >> Nilai yang dikirim kembali disimpan ke `hasil`, yaitu {hasil}.
        System.out.println("Luas: " + hasil);   //# Program memakai hasilnya.
    }
}
