
package pertemuan_09.materi.contoh.method_overriding;

public class Pembayaran {

    protected double jumlah;

    public Pembayaran(double jumlah) {
        this.jumlah = jumlah;
    }

    public void prosesPembayaran() {
        System.out.println("Memproses pembayaran...");
        System.out.println("Jumlah: Rp" + jumlah);
    }
}

/*
Penjelasan:
- protected double jumlah   : menyimpan jumlah pembayaran dan dapat diakses subclass.
- Pembayaran(double jumlah) : constructor untuk menginisialisasi jumlah pembayaran.
- prosesPembayaran()        : method yang nantinya akan di-override oleh subclass.
 */