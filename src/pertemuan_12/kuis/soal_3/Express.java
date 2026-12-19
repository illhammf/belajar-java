package pertemuan_12.kuis.soal_3;

public class Express extends Pengiriman {

    public Express() {
        super("Express", 20000, 5000);
        // Layanan Express dengan tarif Rp20.000 per kilogram dan biaya tambahan Rp5.000.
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
