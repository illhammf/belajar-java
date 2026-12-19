package pertemuan_12.kuis.soal_2;

public class Mobil extends Kendaraan {

    public Mobil() {
        super("Mobil", 5000); // Tarif mobil adalah Rp5.000 per jam.
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }

}
