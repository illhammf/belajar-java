package pertemuan_12.kuis.soal_2;

public class Motor extends Kendaraan {

    public Motor() {
        super("Motor", 2000); // Tarif motor adalah Rp2.000 per jam.
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }

}
