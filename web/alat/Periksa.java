import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;
import javax.tools.*;

/**
 * Memastikan potongan kode di materi benar-benar sah.
 *   java            harus bisa dikompilasi
 *   java keluaran   dijalankan, lalu hasilnya dicocokkan dengan jawaban kuis
 *   java gagal      harus ditolak oleh compiler
 *   java lempar     harus berhenti karena exception yang disebut di jawaban kuis
 *   java potongan   hanya untuk dibaca, tidak diperiksa
 * Baris berisi --- memisahkan deklarasi class (atas) dari isi main (bawah).
 */
class Periksa {

    private static final String IMPOR = "import java.util.*;\nimport javax.swing.*;\n";

    /** Pesan compiler untuk kode yang memang sengaja salah. Berguna untuk memastikan alasannya tepat. */
    static final List<String> alasanGagal = new ArrayList<>();

    /** Mengembalikan pesan kesalahan, atau null jika kodenya sesuai. */
    static String periksa(Markdown.BlokKode blok) throws Exception {
        String jenis = blok.keterangan().replaceFirst("java\\s*", "");
        if (jenis.equals("potongan")) return null;
        Map<String, byte[]> hasil = new HashMap<>();
        String pesan = null;
        List<String> bentuk = kemungkinan(blok.kode());
        // Kode yang harus gagal diperiksa sebagai file utuh. Class di dalam main bisa saling membuka private.
        if (jenis.equals("gagal")) bentuk = bentuk.subList(bentuk.size() - 1, bentuk.size());
        for (String sumber : bentuk) {
            hasil.clear();
            pesan = kompilasi(sumber, hasil);
            if (pesan == null) break;
        }
        if (jenis.equals("gagal")) {
            if (pesan != null) alasanGagal.add(pesan);
            return pesan == null ? "seharusnya ditolak compiler, ternyata bisa dikompilasi" : null;
        }
        if (pesan != null) return pesan;
        if (jenis.isEmpty()) return null;

        String keluar;
        String lemparan = "";
        PrintStream asli = System.out;
        ByteArrayOutputStream tampung = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(tampung, true, StandardCharsets.UTF_8));
            new ClassLoader(Periksa.class.getClassLoader()) {
                @Override
                protected Class<?> findClass(String nama) throws ClassNotFoundException {
                    byte[] b = hasil.get(nama);
                    if (b == null) throw new ClassNotFoundException(nama);
                    return defineClass(nama, b, 0, b.length);
                }
            }.loadClass("Contoh").getMethod("main", String[].class).invoke(null, (Object) new String[0]);
        } catch (java.lang.reflect.InvocationTargetException e) {
            lemparan = e.getCause().getClass().getSimpleName();
        } finally {
            System.setOut(asli);
        }
        keluar = tampung.toString(StandardCharsets.UTF_8).replace("\r", "").strip();
        String jawaban = blok.jawaban().replace("`", "");
        if (jenis.equals("lempar")) return !lemparan.isEmpty() && jawaban.contains(lemparan) ? null : "exception sebenarnya: " + lemparan;
        if (!lemparan.isEmpty()) return "berhenti karena " + lemparan;
        return keluar.replace("\n", " ").equals(jawaban) ? null : "keluaran sebenarnya: " + keluar.replace("\n", " ") + ", jawaban kuis: " + jawaban;
    }

    private static List<String> kemungkinan(String kode) {
        String[] b = kode.split("(?m)^---$", 2);
        if (b.length == 2) return List.of(IMPOR + b[0] + "\npublic class Contoh { public static void main(String[] args) {\n" + b[1] + "\n} }");
        return List.of(
                IMPOR + "public class Contoh { public static void main(String[] args) {\n" + kode + "\n} }",
                IMPOR + "public class Contoh {\n" + kode + "\n}",
                (kode.contains("import ") ? "" : IMPOR) + kode.replaceAll("public (class|interface|abstract class)", "$1"));
    }

    private static String kompilasi(String sumber, Map<String, byte[]> hasil) {
        JavaCompiler c = ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> catatan = new DiagnosticCollector<>();
        JavaFileObject masuk = new SimpleJavaFileObject(URI.create("string:///Contoh.java"), JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean abaikan) { return sumber; }
        };
        var pengelola = new ForwardingJavaFileManager<>(c.getStandardFileManager(catatan, null, StandardCharsets.UTF_8)) {
            @Override public JavaFileObject getJavaFileForOutput(Location l, String nama, JavaFileObject.Kind k, FileObject s) {
                return new SimpleJavaFileObject(URI.create("mem:///" + nama + ".class"), k) {
                    @Override public OutputStream openOutputStream() {
                        return new ByteArrayOutputStream() { @Override public void close() { hasil.put(nama, toByteArray()); } };
                    }
                };
            }
        };
        boolean ok = c.getTask(null, pengelola, catatan, List.of(), null, List.of(masuk)).call();
        return ok ? null : catatan.getDiagnostics().getFirst().getMessage(null);
    }
}
