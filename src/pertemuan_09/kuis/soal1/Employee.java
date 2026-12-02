package pertemuan_09.kuis.soal1;

public class Employee {

    protected double salary;

    public Employee(double salary) {
        this.salary = salary;
    }

    public void tampilkanSalary() {
        System.out.println("Salary: Rp" + salary);
    }
}
