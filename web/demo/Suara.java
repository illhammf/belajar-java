abstract class Hewan {   //-
    abstract String suara();
}

class Kucing extends Hewan {   //-
    @Override
    String suara() { return "Meong"; }   //# Object-nya `Kucing`, jadi versi `Kucing` yang dijalankan.
}

class Sapi extends Hewan {   //-
    @Override
    String suara() { return "Moo"; }   //# Object-nya `Sapi`, jadi versi `Sapi` yang dijalankan.
}

public class Suara {
    public static void main(String[] args) {
        Hewan[] kandang = { new Kucing(), new Sapi(), new Kucing() };   //# Array bertipe `Hewan`, tetapi isinya object dengan jenis berbeda.

        for (Hewan h : kandang) {   //# Ambil hewan berikutnya. Tipe variabelnya `Hewan`, object aslinya {h}. ## Semua hewan sudah dipanggil.
            System.out.println(h.suara());   //# Kode yang sama untuk semua hewan. Java melihat object aslinya untuk memilih method. >> Hasilnya dicetak.
        }
    }
}
