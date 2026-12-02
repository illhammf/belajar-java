package pertemuan_09.kuis.soal1;

public class Lecturer extends Employee {

    private double benefit;

    public Lecturer(double salary, double benefit) {
        super(salary);
        this.benefit = benefit;
    }

    public void tampilkanInformasi() {
        System.out.println("=== DATA LECTURER ===");
        System.out.println("Salary  : Rp" + salary);
        System.out.println("Benefit : Rp" + benefit);
    }
}
