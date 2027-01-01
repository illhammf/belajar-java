import java.io.DataInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;
import java.util.stream.Stream;

/**
 * Membuat web Belajar Java. Jalankan dari direktori utama repository:
 *
 *     java web/alat/Bangun.java
 *
 * Hasilnya ada di folder web/hasil. Folder itu boleh dihapus kapan saja karena selalu dibuat ulang.
 */
public class Bangun {

    static final Path WEB = Path.of("web");
    static final Path HASIL = WEB.resolve("hasil");
    static final String GITHUB = "https://github.com/illhammf/belajar-java";
    static final String[] TAHAP = {"Dasar Java", "Berpikir dengan object", "Menjaga program dan data", "Membuat aplikasi desktop"};

    record Kota(String nama, double x, double y, String posisi) {}

    // Letak kota pada peta.svg, dari barat ke timur. Posisi menentukan letak tulisannya.
    static final List<Kota> KOTA = List.of(
            new Kota("Merak", 212.1, 115.2, "kiri"), new Kota("Tangerang", 305.3, 151.2, "atas"), new Kota("Jakarta", 336.1, 152.7, "kanan-atas"),
            new Kota("Bandung", 449.2, 258.3, "bawah"), new Kota("Cirebon", 587.2, 231.9, "atas"), new Kota("Purwokerto", 688.4, 333.2, "bawah"),
            new Kota("Semarang", 861.7, 270.1, "atas"), new Kota("Yogyakarta", 854.3, 387.5, "bawah"), new Kota("Solo", 921.8, 353.8, "kanan-atas"),
            new Kota("Madiun", 1023.1, 364.0, "atas"), new Kota("Surabaya", 1202.2, 311.2, "atas"), new Kota("Malang", 1186.1, 415.4, "bawah"),
            new Kota("Jember", 1343.1, 443.3, "atas"), new Kota("Banyuwangi", 1440.0, 447.7, "bawah"));

    record Materi(String nomor, Map<String, String> info, Markdown isi) {
        int urutan() { return Integer.parseInt(nomor); }
        Kota kota() { return KOTA.get(urutan() - 1); }
        String halaman() { return "pertemuan-" + nomor + ".html"; }
        int tahap() { int n = urutan(); return n <= 4 ? 1 : n <= 10 ? 2 : n <= 12 ? 3 : 4; }
    }

    public static void main(String[] args) throws Exception {
        if (!Files.isDirectory(WEB.resolve("materi"))) {
            System.err.println("Jalankan dari direktori utama repository.");
            System.exit(1);
        }
        long mulai = System.currentTimeMillis();
        List<String> masalah = Collections.synchronizedList(new ArrayList<>());
        List<Materi> materi = bacaMateri();

        siapkanFolder();
        Map<String, String> cadangan = rekamDemo(masalah);
        periksaKode(materi, masalah);

        for (Materi m : materi) tulisHalaman(m, materi, cadangan, masalah);
        tulisBeranda(materi, cadangan);
        salinAset(materi, masalah);

        System.out.printf("%d halaman materi, %d demo, %.1f detik%n", materi.size(), cadangan.size(), (System.currentTimeMillis() - mulai) / 1000.0);
        if (!masalah.isEmpty()) {
            masalah.forEach(x -> System.err.println("PERLU DIPERBAIKI  " + x));
            System.exit(1);
        }
        if (args.length > 0 && args[0].equals("rinci")) Periksa.alasanGagal.forEach(x -> System.out.println("sengaja gagal: " + x.replace("\n", " ")));
        System.out.println("Buka web/hasil/index.html di browser.");
    }

    // ---------- Membaca materi ----------

    static List<Materi> bacaMateri() throws IOException {
        List<Materi> hasil = new ArrayList<>();
        try (Stream<Path> file = Files.list(WEB.resolve("materi"))) {
            for (Path p : file.filter(f -> f.toString().endsWith(".md")).sorted().toList()) {
                String teks = baca(p);
                Map<String, String> info = new LinkedHashMap<>();
                int akhir = teks.indexOf("\n---\n", 4);
                for (String b : teks.substring(4, akhir).split("\n")) info.put(b.substring(0, b.indexOf(':')).strip(), b.substring(b.indexOf(':') + 1).strip());
                String nomor = p.getFileName().toString().substring(0, 2);
                hasil.add(new Materi(nomor, info, new Markdown(nomor, teks.substring(akhir + 5))));
            }
        }
        return hasil;
    }

    static String baca(Path p) throws IOException {
        return Files.readString(p).replace("\r\n", "\n");
    }

    // ---------- Merekam demo ----------

    /** Merekam semua demo secara bersamaan. Demo yang tidak berubah memakai rekaman sebelumnya. */
    static Map<String, String> rekamDemo(List<String> masalah) throws Exception {
        Map<String, String> cadangan = new ConcurrentSkipListMap<>();
        String perekam = baca(WEB.resolve("alat/Perekam.java")) + baca(WEB.resolve("alat/Sorot.java")) + baca(WEB.resolve("alat/Markdown.java"));
        List<Path> demo;
        try (Stream<Path> file = Files.list(WEB.resolve("demo"))) { demo = file.filter(f -> f.toString().endsWith(".java")).sorted().toList(); }
        int pekerja = Math.clamp(Runtime.getRuntime().availableProcessors() / 2, 1, 4);
        try (ExecutorService kolam = Executors.newFixedThreadPool(pekerja)) {
            for (Path p : demo) kolam.submit(() -> {
                String nama = p.getFileName().toString().replace(".java", "");
                try {
                    Path tujuan = HASIL.resolve("demo/" + nama + ".js");
                    String sidik = "// " + HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest((perekam + baca(p)).getBytes(StandardCharsets.UTF_8))).substring(0, 20);
                    if (!Files.exists(tujuan) || !Files.readString(tujuan).startsWith(sidik)) {
                        Perekam r = new Perekam(p);
                        String json = r.rekam();
                        masalah.addAll(r.peringatan);
                        if (r.peringatan.isEmpty()) tulis(tujuan, sidik + "\n(window.REKAMAN??={})[" + Perekam.kutip(nama) + "]=" + json + ";\n");
                    }
                    // Kode biasa untuk pembaca yang mematikan JavaScript.
                    String kode = baca(p).replaceAll("(?m)[ \\t]*//[#-].*$", "").strip();
                    cadangan.put(nama, "<noscript><pre class=\"kode\"><code>" + Sorot.blok(kode) + "</code></pre></noscript>");
                } catch (Exception e) {
                    masalah.add("Demo " + nama + ": " + e);
                }
            });
        }
        return cadangan;
    }

    static void periksaKode(List<Materi> materi, List<String> masalah) throws Exception {
        for (Materi m : materi) for (Markdown.BlokKode b : m.isi.kode) {
            String pesan = Periksa.periksa(b);
            if (pesan != null) masalah.add("Pertemuan " + m.nomor + ": " + pesan + "\n" + b.kode().indent(6));
        }
    }

    // ---------- Menulis halaman ----------

    static void tulisHalaman(Materi m, List<Materi> semua, Map<String, String> cadangan, List<String> masalah) throws IOException {
        int n = m.urutan();
        Materi sebelum = n > 1 ? semua.get(n - 2) : null, sesudah = n < semua.size() ? semua.get(n) : null;
        String isi = m.isi.isi.toString();
        StringBuilder skrip = new StringBuilder();
        for (String d : new LinkedHashSet<>(m.isi.demo)) {
            if (!cadangan.containsKey(d)) { masalah.add("Pertemuan " + m.nomor + ": demo " + d + " tidak ada di web/demo"); continue; }
            isi = isi.replace("{{demo:" + d + "}}", cadangan.get(d));
            skrip.append("<script defer src=\"demo/").append(d).append(".js\"></script>\n");
        }
        StringBuilder daftar = new StringBuilder();
        for (Markdown.Judul j : m.isi.judul) daftar.append("<li><a href=\"#").append(j.id()).append("\">").append(Markdown.sebaris(j.teks())).append("</a></li>");

        Map<String, String> ganti = new HashMap<>();
        ganti.put("nomor", m.nomor);
        ganti.put("n", "" + n);
        ganti.put("judul", m.info.get("judul"));
        ganti.put("judulPolos", m.info.get("judul").replace("`", ""));
        ganti.put("ringkas", m.info.get("ringkas"));
        ganti.put("tahap", TAHAP[m.tahap() - 1]);
        ganti.put("kota", m.kota().nama);
        ganti.put("kotaSebelum", sebelum == null ? "<span></span>" : "<a rel=\"prev\" href=\"" + sebelum.halaman() + "\" title=\"" + Sorot.aman(sebelum.info.get("judul")) + "\">" + sebelum.kota().nama + "</a>");
        ganti.put("kotaSesudah", sesudah == null ? "<span></span>" : "<a rel=\"next\" href=\"" + sesudah.halaman() + "\" title=\"" + Sorot.aman(sesudah.info.get("judul")) + "\">" + sesudah.kota().nama + "</a>");
        ganti.put("tujuan", sesudah == null ? "Akhir rute" : sesudah.kota().nama);
        ganti.put("berikutnya", sesudah == null
                ? "<a class=\"tombol utama\" href=\"index.html#ecocycle\">Lihat project EcoCycle</a>"
                : "<a class=\"tombol utama\" href=\"" + sesudah.halaman() + "\">Lanjut ke " + sesudah.kota().nama + "</a><p>Pertemuan " + sesudah.urutan() + ": " + Markdown.sebaris(sesudah.info.get("judul")) + "</p>");
        ganti.put("daftarIsi", daftar.toString());
        ganti.put("isi", isi);
        ganti.put("kuis", m.isi.kuis.toString());
        ganti.put("jumlahSoal", "" + m.isi.jumlahSoal);
        ganti.put("readme", GITHUB + "/blob/main/src/pertemuan_" + m.nomor + "/README.md");
        ganti.put("skrip", skrip.toString());
        ganti.put("rute", rute(semua));
        tulis(HASIL.resolve(m.halaman()), isiTemplat("materi.html", ganti));
        tulisKode(m);
    }

    static void tulisBeranda(List<Materi> materi, Map<String, String> cadangan) throws IOException {
        StringBuilder kota = new StringBuilder(), jadwal = new StringBuilder();
        int tahap = 0;
        for (Materi m : materi) {
            Kota k = m.kota();
            kota.append("<a class=\"kota ").append(k.posisi).append("\" href=\"").append(m.halaman()).append("\" data-no=\"").append(m.urutan()).append("\" transform=\"translate(").append(k.x).append(' ').append(k.y)
                    .append(")\" aria-label=\"Pertemuan ").append(m.urutan()).append(", ").append(Sorot.aman(m.info.get("judul"))).append(", ").append(k.nama)
                    .append("\"><circle class=\"sentuh\" r=\"26\"/><circle class=\"titik\" r=\"9\"/><text>").append(k.nama).append("</text></a>\n");
            if (m.tahap() != tahap) {
                if (tahap > 0) jadwal.append("</ol></section>\n");
                tahap = m.tahap();
                jadwal.append("<section class=\"tahap\"><h3>").append(TAHAP[tahap - 1]).append("</h3><ol>");
            }
            jadwal.append("<li data-no=\"").append(m.urutan()).append("\"><a href=\"").append(m.halaman()).append("\"><span class=\"no\">").append(m.urutan()).append("</span><span class=\"apa\"><strong>").append(Markdown.sebaris(m.info.get("judul")))
                    .append("</strong><span>").append(Markdown.sebaris(m.info.get("ringkas"))).append("</span></span><span class=\"di\">").append(k.nama).append("</span><span class=\"cap-kecil\"></span></a></li>\n");
        }
        jadwal.append("</ol></section>\n");
        Map<String, String> ganti = new HashMap<>();
        ganti.put("peta", baca(WEB.resolve("aset/peta.svg")).replace("{{kota}}", kota));
        ganti.put("jadwal", jadwal.toString());
        ganti.put("demoContoh", cadangan.getOrDefault("Ulang", ""));
        ganti.put("rute", rute(materi));
        tulis(HASIL.resolve("index.html"), isiTemplat("index.html", ganti));
    }

    static String rute(List<Materi> materi) {
        return "[" + String.join(",", materi.stream().map(m -> "{no:" + m.urutan() + ",kota:" + Perekam.kutip(m.kota().nama) + ",judul:" + Perekam.kutip(m.info.get("judul").replace("`", "")) + ",url:" + Perekam.kutip(m.halaman()) + "}").toList()) + "]";
    }

    static String isiTemplat(String nama, Map<String, String> ganti) throws IOException {
        String hasil = Pattern.compile("\\{\\{(\\w+)}}").matcher(baca(WEB.resolve(nama))).replaceAll(x -> {
            if (!ganti.containsKey(x.group(1))) throw new IllegalStateException(nama + ": {{" + x.group(1) + "}} tidak dikenal");
            return Matcher.quoteReplacement(ganti.get(x.group(1)));
        });
        // Versi pada alamat aset berubah bersama isinya, sehingga browser tidak memakai file lama.
        return hasil.replace("{versi}", versiAset());
    }

    private static String versi;

    static String versiAset() throws IOException {
        if (versi == null) {
            int s = 1;
            try (Stream<Path> f = Files.list(WEB.resolve("aset"))) {
                for (Path p : f.filter(Files::isRegularFile).sorted().toList()) s = 31 * s + Arrays.hashCode(Files.readAllBytes(p));
            }
            versi = Integer.toHexString(s);
        }
        return versi;
    }

    // ---------- Kode lengkap dari folder src ----------

    static void tulisKode(Materi m) throws IOException {
        Path akar = Path.of("src", "pertemuan_" + m.nomor);
        List<String> daftar = new ArrayList<>();
        try (Stream<Path> isi = Files.walk(akar)) {
            List<Path> file = isi.filter(f -> f.toString().matches(".*\\.(java|fxml|css)") && !f.toString().contains("target"))
                    .sorted(Comparator.comparing((Path f) -> f.getParent().toString()).thenComparing(f -> f.getFileName().toString())).toList();
            for (Path f : file) {
                String kode = baca(f).stripTrailing(), jalur = f.toString().replace('\\', '/');
                boolean java = jalur.endsWith(".java");
                Matcher paket = Pattern.compile("(?m)^package ([\\w.]+);").matcher(kode);
                String perintah = "";
                if (java && kode.contains("static void main(") && paket.find()) {
                    String kelas = paket.group(1) + "." + f.getFileName().toString().replace(".java", "");
                    perintah = m.nomor.equals("14")
                            ? "cd src/pertemuan_14\nmvn javafx:run \"-Dmain.class=" + kelas + "\""
                            : "javac -d out -sourcepath src " + jalur + "\njava -cp out " + kelas;
                }
                daftar.add("{p:" + Perekam.kutip(akar.relativize(f).toString().replace('\\', '/')) + ",u:" + Perekam.kutip(GITHUB + "/blob/main/" + jalur) + ",j:" + Perekam.kutip(perintah) + ",k:" + Perekam.kutip(java ? Sorot.blok(kode) : Sorot.aman(kode)) + "}");
            }
        }
        tulis(HASIL.resolve("kode/" + m.nomor + ".js"), "window.KODE=[\n" + String.join(",\n", daftar) + "];\n");
    }

    // ---------- File ----------

    static void siapkanFolder() throws IOException {
        for (String f : List.of("demo", "kode", "aset/font", "gambar")) Files.createDirectories(HASIL.resolve(f));
    }

    static void salinAset(List<Materi> materi, List<String> masalah) throws IOException {
        try (Stream<Path> isi = Files.walk(WEB.resolve("aset"))) {
            for (Path p : isi.filter(Files::isRegularFile).filter(f -> !f.endsWith("peta.svg")).toList()) {
                Files.copy(p, HASIL.resolve("aset").resolve(WEB.resolve("aset").relativize(p)), StandardCopyOption.REPLACE_EXISTING);
            }
        }
        Set<String> gambar = new TreeSet<>();
        for (Materi m : materi) gambar.addAll(m.isi.gambar);
        Matcher g = Pattern.compile("data-asal=\"([^\"]+)\"").matcher(baca(WEB.resolve("index.html")));
        while (g.find()) gambar.add(g.group(1));
        for (String s : gambar) {
            if (Files.exists(Path.of(s))) Files.copy(Path.of(s), HASIL.resolve(alamatGambar(s)), StandardCopyOption.REPLACE_EXISTING);
            else masalah.add("Gambar tidak ditemukan: " + s);
        }
    }

    /** Lebar dan tinggi dari awal file PNG. Dengan ukuran ini, browser menyediakan tempat sebelum gambarnya selesai dimuat. */
    static String ukuranGambar(String asal) {
        try (DataInputStream d = new DataInputStream(Files.newInputStream(Path.of(asal)))) {
            d.skipNBytes(16);
            return " width=\"" + d.readInt() + "\" height=\"" + d.readInt() + "\"";
        } catch (IOException e) {
            return "";
        }
    }

    /** src/pertemuan_14/.../01-TampilanAwal.png menjadi gambar/pertemuan_14-...-01-TampilanAwal.png. */
    static String alamatGambar(String asal) {
        return "gambar/" + asal.replaceFirst("^src/", "").replace("src/main/java/", "").replace('/', '-');
    }

    static void tulis(Path p, String isi) throws IOException {
        Files.writeString(p, isi);
    }
}
