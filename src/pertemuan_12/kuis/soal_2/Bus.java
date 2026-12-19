package pertemuan_12.kuis.soal_2;

public class Bus extends Kendaraan {

    public Bus() {
        super("Bus", 10000); // Tarif bus adalah Rp10.000 per jam.
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }

}
