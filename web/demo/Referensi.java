class Mahasiswa {
    String nama;

    Mahasiswa(String nama) {   //-
        this.nama = nama;   //-
    }   //-
}

public class Referensi {
    public static void main(String[] args) {
        Mahasiswa a = new Mahasiswa("Ilham");   //# Object dibuat di heap. Variabel `a` di stack hanya menyimpan alamatnya, digambarkan sebagai panah.
        Mahasiswa b = a;   //# Yang disalin adalah alamatnya, bukan object-nya. Sekarang `a` dan `b` menunjuk object yang sama.
        b.nama = "Rina";   //# Nama diubah lewat `b`.
        System.out.println(a.nama);   //# Dibaca lewat `a`, hasilnya ikut berubah karena object-nya memang hanya satu.

        a = new Mahasiswa("Siti");   //# `a` dipindahkan ke object baru. `b` tetap menunjuk object lama.
        b = null;   //# `b` dikosongkan. Object lama tidak lagi ditunjuk siapa pun, jadi boleh dibersihkan oleh garbage collector.
        System.out.println(a.nama);   //# Object yang masih ditunjuk tetap aman dipakai.
    }
}
