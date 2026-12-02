package pertemuan_09.materi.contoh.method_overriding;

public class DemoMethodOverriding {

    public static void main(String[] args) {

        PembayaranTunai tunai = new PembayaranTunai(150000);

        PembayaranTransfer transfer =
                new PembayaranTransfer(250000, "BCA");

        tunai.prosesPembayaran();

        System.out.println();

        transfer.prosesPembayaran();
    }
}
