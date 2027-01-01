package pertemuan_08.materi.contoh._08_method_overriding;

// Subclass (Kelas Anak)
public class Language extends Backend {

    // Menggantikan isi method connectServer() milik Backend
    @Override
    public void connectServer() {
        System.out.println("Java berhasil terhubung ke server");
    }
}
