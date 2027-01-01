class Organisme {
    String nama;

    Organisme(String nama) {   //# Sampai di class paling atas.
        this.nama = nama;   //# Bagian `Organisme` diisi lebih dulu. `nama` menjadi {nama}.
    }   //# Selesai, kembali ke bawah.
}

class Hewan extends Organisme {
    int kaki;

    Hewan(String nama, int kaki) {
        super(nama);   //# `Hewan` juga menyerahkan `nama` ke atasnya, yaitu `Organisme`.
        this.kaki = kaki;   //# Sekarang giliran bagian `Hewan`. `kaki` diisi {kaki}.
    }   //# Selesai, kembali ke bawah.
}

class Kucing extends Hewan {
    String warna;

    Kucing(String nama, String warna) {
        super(nama, 4);   //# Sebelum mengurus dirinya sendiri, `Kucing` memanggil constructor `Hewan`.
        this.warna = warna;   //# Terakhir, bagian `Kucing`. `warna` diisi {warna}.
    }   //# Object sudah lengkap.
}

public class RantaiConstructor {
    public static void main(String[] args) {
        Kucing k = new Kucing("Mochi", "oranye");   //# Membuat satu object `Kucing`. Perhatikan constructor mana yang selesai lebih dulu.
        System.out.println(k.nama + ", " + k.kaki + " kaki, " + k.warna);   //# Semua atribut terisi, dari yang paling atas sampai paling bawah.
    }
}
