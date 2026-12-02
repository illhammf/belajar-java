package pertemuan_09.kuis.soal1;

public class DemoEmployee {

    public static void main(String[] args) {

        Lecturer lecturer = new Lecturer(
                8000000,
                5000000
        );

        Manager manager = new Manager(
                12000000,
                7000000
        );

        lecturer.tampilkanInformasi();

        System.out.println();

        manager.tampilkanInformasi();
    }
}
