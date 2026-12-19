package pertemuan_12.kuis.soal_3;

public class ExpressPremium extends Express {

    public ExpressPremium() {
        super();

        this.namaLayanan = "Express Premium";
        this.biayaTambahan = 15000;
        // Layanan Express Premium merupakan turunan dari Express, sehingga menerapkan multilevel inheritance.
        // Biaya tambahannya Rp15.000.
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
