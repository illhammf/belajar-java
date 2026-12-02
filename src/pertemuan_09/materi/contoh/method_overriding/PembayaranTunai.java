package pertemuan_09.materi.contoh.method_overriding;

public class PembayaranTunai extends Pembayaran {

    public PembayaranTunai(double jumlah) {
        super(jumlah);
    }

    @Override
    public void prosesPembayaran() {
        System.out.println("=== PEMBAYARAN TUNAI ===");
        System.out.println("Jumlah pembayaran: Rp" + jumlah);
        System.out.println("Pembayaran dilakukan secara tunai.");
    }
}
