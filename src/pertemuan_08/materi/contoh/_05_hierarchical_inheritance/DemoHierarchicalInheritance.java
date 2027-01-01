package pertemuan_08.materi.contoh._05_hierarchical_inheritance;

public class DemoHierarchicalInheritance {

    public static void main(String[] args) {

        // Ketiga objek dapat memanggil print_PBO() milik superclass yang sama
        ControlStatement controlStatement = new ControlStatement();
        controlStatement.print_PBO();
        controlStatement.print_ControlStatement();

        System.out.println();

        Encapsulation encapsulation = new Encapsulation();
        encapsulation.print_PBO();
        encapsulation.print_Encapsulation();

        System.out.println();

        Inheritance inheritance = new Inheritance();
        inheritance.print_PBO();
        inheritance.print_Inheritance();
    }
}
