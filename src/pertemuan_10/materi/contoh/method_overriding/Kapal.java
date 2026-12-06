package pertemuan_10.materi.contoh.method_overriding;

public class Kapal extends Transportasi {

    public Kapal(String nama) {
        super(nama);
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " bergerak mengarungi perairan.");
    }
}
