package pertemuan_08.materi.contoh._08_method_overriding;

public class DemoMethodOverriding {

    public static void main(String[] args) {

        Backend backend = new Backend();
        Language language = new Language();

        // Menjalankan method milik Backend
        backend.connectServer();

        // Nama method-nya sama, tetapi yang dijalankan milik Language
        language.connectServer();
    }
}
