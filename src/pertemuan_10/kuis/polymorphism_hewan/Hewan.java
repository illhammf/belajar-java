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

/*
Penjelasan penting:
- abstract class Hewan: class induk yang tidak dibuat objeknya secara langsung.
- protected String nama: atribut yang dapat digunakan subclass.
- abstract void makan(): method abstrak yang harus diimplementasikan subclass.
- Method abstrak lainnya mewakili perilaku hewan yang berbeda-beda.
*/