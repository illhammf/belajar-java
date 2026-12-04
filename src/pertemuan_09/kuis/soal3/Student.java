package pertemuan_09.kuis.soal3;

public class Student extends Person {

    private String studentId;
    private String major;

    public Student(String name, int age,
                   String studentId, String major) {

        super(name, age);
        this.studentId = studentId;
        this.major = major;
    }

    public void tampilkanDetail() {
        System.out.println("=== DATA STUDENT ===");
        tampilkanInformasi();
        System.out.println("NIM  : " + studentId);
        System.out.println("Prodi: " + major);
    }

    public void belajar() {
        System.out.println(name + " sedang belajar.");
    }
}

/*
Penjelasan:
- extends Person: menjadikan Student sebagai subclass dari Person.
- super(name, age): memanggil constructor superclass.
- studentId: menyimpan nomor induk mahasiswa.
- major: menyimpan program studi.
- tampilkanDetail(): menampilkan informasi umum dan informasi khusus mahasiswa.
- belajar(): method tambahan khusus mahasiswa.
*/