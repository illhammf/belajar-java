package pertemuan_12.kuis.soal_1;

public class Kucing extends Hewan {

    @Override
    public void suara() {
        System.out.println("Meong meong");
    }

}

/*
Penjelasan:
- extends Hewan menerapkan inheritance.
- @Override menunjukkan bahwa method suara() mengimplementasikan method dari superclass.
- Kucing memiliki perilaku suara "Meong meong".
*/