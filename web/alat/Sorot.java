import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Memberi warna pada kode Java. Hasilnya satu potong HTML untuk setiap baris. */
class Sorot {

    private static final Set<String> KATA_KUNCI = Set.of(
            "abstract", "boolean", "break", "byte", "case", "catch", "char", "class", "continue", "default",
            "do", "double", "else", "enum", "extends", "final", "finally", "float", "for", "if", "implements",
            "import", "instanceof", "int", "interface", "long", "new", "null", "package", "private", "protected",
            "public", "record", "return", "short", "static", "super", "switch", "this", "throw", "throws", "true",
            "false", "try", "var", "void", "while", "yield");

    // Urutan pilihannya penting: komentar dan teks diperiksa sebelum kata biasa.
    private static final Pattern TOKEN = Pattern.compile(
            "(?<komentar>//[^\\n]*|/\\*.*?\\*/)"
            + "|(?<teks>\"\"\".*?\"\"\"|\"(?:\\\\.|[^\"\\\\\\n])*\"|'(?:\\\\.|[^'\\\\\\n])+')"
            + "|(?<anotasi>@\\w+)"
            + "|(?<angka>\\b\\d[\\d_]*(?:\\.\\d+)?[fFdDlL]?\\b)"
            + "|(?<kata>[A-Za-z_]\\w*)", Pattern.DOTALL);

    static String aman(String teks) {
        return teks.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    static List<String> baris(String kode) {
        StringBuilder html = new StringBuilder();
        Matcher m = TOKEN.matcher(kode);
        int akhir = 0;
        while (m.find()) {
            html.append(aman(kode.substring(akhir, m.start())));
            html.append(bungkus(jenis(m, kode), m.group()));
            akhir = m.end();
        }
        html.append(aman(kode.substring(akhir)));
        return new ArrayList<>(List.of(html.toString().split("\n", -1)));
    }

    private static String jenis(Matcher m, String kode) {
        if (m.group("komentar") != null) return "c";
        if (m.group("teks") != null) return "s";
        if (m.group("anotasi") != null) return "a";
        if (m.group("angka") != null) return "n";
        String kata = m.group();
        if (KATA_KUNCI.contains(kata)) return "k";
        if (m.end() < kode.length() && kode.charAt(m.end()) == '(' && !Character.isUpperCase(kata.charAt(0))) return "m";
        return Character.isUpperCase(kata.charAt(0)) ? "t" : null;
    }

    /** Token yang lebih dari satu baris dipecah agar setiap baris tetap HTML yang utuh. */
    private static String bungkus(String kelas, String teks) {
        if (kelas == null) return aman(teks);
        String buka = "<i class=\"" + kelas + "\">";
        return buka + aman(teks).replace("\n", "</i>\n" + buka) + "</i>";
    }

    static String blok(String kode) {
        return String.join("\n", baris(kode));
    }
}
