package pertemuan_12.kuis.soal_2;

public class Motor extends Kendaraan {

    public Motor() {
        super("Motor", 2000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }

}
