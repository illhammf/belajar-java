package pertemuan_08.materi.contoh._02_employee;

public class DemoEmployee {

    public static void main(String[] args) {

        Lecturer dosen = new Lecturer();

        System.out.println("=== DATA DOSEN ===");

        // salary berasal dari Employee
        System.out.println("Gaji      : Rp" + dosen.salary);

        // benefits berasal dari Lecturer
        System.out.println("Tunjangan : Rp" + dosen.benefits);

        System.out.println("Total     : Rp" + (dosen.salary + dosen.benefits));
    }
}
