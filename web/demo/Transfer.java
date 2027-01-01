class Rekening {
    private final String pemilik;
    private int saldo;

    Rekening(String pemilik, int saldo) {   //# Constructor dimulai. Object-nya sudah ada, tetapi atributnya belum diisi.
        this.pemilik = pemilik;   //# `this.pemilik` adalah atribut, sedangkan `pemilik` adalah parameter. Atribut diisi {pemilik}.
        this.saldo = saldo;   //# Atribut `saldo` diisi {saldo}.
    }

    void transfer(Rekening tujuan, int jumlah) {
        if (jumlah > saldo) {   //# Saldo tidak cukup. ## Saldo {this.saldo} cukup untuk mengirim {jumlah}.
            return;
        }
        saldo -= jumlah;   //# Saldo pengirim berkurang menjadi {this.saldo}.
        tujuan.saldo += jumlah;   //# Saldo penerima bertambah menjadi {tujuan.saldo}. Ini boleh karena kodenya masih di dalam class `Rekening`.
    }
}

public class Transfer {
    public static void main(String[] args) {
        Rekening ilham = new Rekening("Ilham", 100000);   //# Membuat rekening pertama dan langsung mengirim data awalnya.
        Rekening rina = new Rekening("Rina", 25000);   //# Membuat rekening kedua.
        ilham.transfer(rina, 40000);   //# `ilham` menjadi `this` di dalam method, sedangkan `rina` menjadi `tujuan`.
    }
}
