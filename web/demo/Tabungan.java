class Rekening {   //-
    private int saldo;   //-

    void setor(int jumlah) {
        if (jumlah <= 0) {   //# {jumlah} tidak lebih dari 0. Aturannya dilanggar. ## {jumlah} lolos pemeriksaan.
            System.out.println("Ditolak: " + jumlah);   //# Object menolak dan memberi tahu alasannya.
            return;   //# Keluar dari method sebelum `saldo` sempat disentuh.
        }
        saldo += jumlah;   //# Hanya method ini yang boleh mengubah `saldo`. Sekarang isinya {saldo}.
    }

    int getSaldo() {
        return saldo;   //# Mengirim salinan nilai `saldo`. Pemanggil bisa membaca, tetapi tidak bisa mengubah aslinya.
    }
}

public class Tabungan {
    public static void main(String[] args) {
        Rekening r = new Rekening();   //# Object `Rekening` dibuat. Atribut `saldo` bersifat `private`, jadi `main` tidak bisa menyentuhnya langsung.
        r.setor(50000);   //# Meminta object menambah 50000.
        r.setor(-20000);   //# Mencoba mengakali dengan angka negatif.
        System.out.println("Saldo: " + r.getSaldo());   //# Membaca saldo lewat getter. >> Saldo tetap benar karena dijaga oleh class-nya sendiri.
    }
}
