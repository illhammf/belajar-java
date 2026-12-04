package pertemuan_09.kuis.soal3;

public class Person {

    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void tampilkanInformasi() {
        System.out.println("Nama : " + name);
        System.out.println("Usia : " + age + " tahun");
    }

    public void perkenalan() {
        System.out.println("Halo, nama saya " + name + ".");
    }
}

/*
Penjelasan:
- name: menyimpan nama seseorang.
- age: menyimpan usia seseorang.
- Person(): constructor untuk menginisialisasi nama dan usia.
- tampilkanInformasi(): menampilkan informasi umum.
- perkenalan(): menampilkan kalimat perkenalan.
*/