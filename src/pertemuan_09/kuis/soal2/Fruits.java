package pertemuan_09.kuis.soal2;

public class Fruits {

    protected String name;
    protected String color;

    public Fruits(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public void tampilkanInformasi() {
        System.out.println("Nama buah  : " + name);
        System.out.println("Warna      : " + color);
    }

    public void tumbuh() {
        System.out.println(name + " sedang tumbuh.");
    }
}

/*
Penjelasan:
- name: menyimpan nama buah.
- color: menyimpan warna buah.
- Fruits(): constructor untuk menginisialisasi nama dan warna.
- tampilkanInformasi(): menampilkan informasi umum buah.
- tumbuh(): method yang menggambarkan proses pertumbuhan buah.
 */