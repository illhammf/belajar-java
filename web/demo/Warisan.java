class Hewan {   //-
    String nama;

    void makan() {
        System.out.println(nama + " sedang makan");   //# Method ini ditulis di `Hewan`, tetapi dijalankan oleh object `Kucing`.
    }
}

class Kucing extends Hewan {   //-
    String warna;

    void mengeong() {
        System.out.println(nama + ": Meong!");   //# `Kucing` bebas memakai `nama` walaupun atribut itu ditulis di `Hewan`.
    }
}

public class Warisan {
    public static void main(String[] args) {
        Kucing k = new Kucing();   //# Satu object dibuat. Isinya gabungan atribut dari `Hewan` dan `Kucing`.
        k.nama = "Mochi";   //# Mengisi atribut warisan dari `Hewan`.
        k.warna = "oranye";   //# Mengisi atribut milik `Kucing` sendiri.
        k.makan();   //# Java mencari `makan()` di `Kucing`. Tidak ada, jadi naik ke `Hewan` dan ketemu.
        k.mengeong();   //# `mengeong()` ditemukan langsung di `Kucing`.
    }
}
