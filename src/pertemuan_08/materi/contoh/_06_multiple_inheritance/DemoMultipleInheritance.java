package pertemuan_08.materi.contoh._06_multiple_inheritance;

public class DemoMultipleInheritance {

    public static void main(String[] args) {

        Language java = new Language();

        // Method yang ditentukan oleh interface Backend
        java.connectServer();

        // Method yang diwarisi dari class Frontend
        java.responsive(java.language);
    }
}
