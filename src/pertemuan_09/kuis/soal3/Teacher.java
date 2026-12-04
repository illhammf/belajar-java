package pertemuan_09.kuis.soal3;

public class Teacher extends Person {

    private String subject;
    private double salary;

    public Teacher(String name, int age,
                   String subject, double salary) {

        super(name, age);
        this.subject = subject;
        this.salary = salary;
    }

    public void tampilkanDetail() {
        System.out.println("=== DATA TEACHER ===");
        tampilkanInformasi();
        System.out.println("Mata Kuliah: " + subject);
        System.out.println("Gaji       : Rp" + salary);
    }

    public void mengajar() {
        System.out.println(name + " sedang mengajar " + subject + ".");
    }
}
