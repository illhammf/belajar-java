package pertemuan_08.materi.contoh._06_multiple_inheritance;

// Mewarisi satu class (Frontend) dan mengimplementasikan satu interface (Backend)
public class Language extends Frontend implements Backend {

    protected String language = "Java";

    // Wajib dibuat karena ditentukan oleh interface Backend
    @Override
    public void connectServer() {
        System.out.println(language + " dapat digunakan sebagai backend.");
    }
}
