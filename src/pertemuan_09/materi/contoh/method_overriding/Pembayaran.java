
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
