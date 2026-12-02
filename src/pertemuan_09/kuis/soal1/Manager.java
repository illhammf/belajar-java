package pertemuan_09.kuis.soal1;

public class Manager extends Employee {

    private double allowance;

    public Manager(double salary, double allowance) {
        super(salary);
        this.allowance = allowance;
    }

    public void tampilkanInformasi() {
        System.out.println("=== DATA MANAGER ===");
        System.out.println("Salary    : Rp" + salary);
        System.out.println("Allowance : Rp" + allowance);
    }
}
