package pertemuan_10.kuis.polymorphism_hewan;

public abstract class Hewan {

    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public void tampilkanNama() {
        System.out.println("Nama Hewan : " + nama);
    }

    public abstract void makan();

    public abstract void bergerak();

    public abstract void berkembangBiak();

    public abstract void bersuara();
}
