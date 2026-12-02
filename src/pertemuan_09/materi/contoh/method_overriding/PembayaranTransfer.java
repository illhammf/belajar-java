package pertemuan_09.materi.contoh.method_overriding;

public class PembayaranTransfer extends Pembayaran {

    private String namaBank;

    public PembayaranTransfer(double jumlah, String namaBank) {
        super(jumlah);
        this.namaBank = namaBank;
    }

    /*
    @Override merupakan annotation yang memberi tahu compiler bahwa method tersebut dimaksudkan 
    untuk meng-override method dari superclass atau mengimplementasikan method dari interface.
    */
    @Override
    public void prosesPembayaran() {
        System.out.println("=== PEMBAYARAN TRANSFER ===");
        System.out.println("Jumlah pembayaran: Rp" + jumlah);
        System.out.println("Bank tujuan: " + namaBank);
        System.out.println("Pembayaran dilakukan melalui transfer.");
    }
}

/*
Penjelasan:
- namaBank      : atribut tambahan khusus pembayaran transfer.
- super(jumlah) : memanggil constructor superclass.
- @Override     : mendefinisikan ulang method prosesPembayaran().
- Implementasinya menampilkan informasi bank yang digunakan.
*/