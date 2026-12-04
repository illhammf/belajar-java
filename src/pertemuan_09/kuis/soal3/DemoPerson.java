package pertemuan_09.kuis.soal3;

public class DemoPerson {

    public static void main(String[] args) {

        Student student = new Student(
                "Ilham Firmansyah",
                20,
                "20260801001",
                "Teknik Informatika"
        );

        Teacher teacher = new Teacher(
                "Dewi Setiowati",
                35,
                "Pemrograman Berorientasi Objek",
                8000000
        );

        student.tampilkanDetail();
        student.perkenalan();
        student.belajar();

        System.out.println();

        teacher.tampilkanDetail();
        teacher.perkenalan();
        teacher.mengajar();
    }
}
