package pertemuan_12.kuis.soal_3;

public class Reguler extends Pengiriman {

    public Reguler() {
        super("Reguler", 10000, 0);
        // Layanan pengiriman reguler dengan tarif Rp10.000 per kilogram dan tanpa biaya tambahan.
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {

        if (berat < 1 || berat > 50) {
            throw new Exception(
                "Berat barang harus antara 1 sampai 50 kg."
            );
        }

        return (berat * tarifPerKg) + biayaTambahan;
    }

}
