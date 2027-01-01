import com.sun.jdi.*;
import com.sun.jdi.connect.Connector;
import com.sun.jdi.connect.LaunchingConnector;
import com.sun.jdi.event.*;
import com.sun.jdi.request.EventRequest;
import com.sun.jdi.request.StepRequest;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import javax.tools.ToolProvider;

/**
 * Menjalankan satu program di folder demo/ lalu mencatat keadaannya di setiap baris:
 * variabel di stack, object di heap, dan teks yang sudah tercetak.
 *
 * Catatannya ditulis langsung di dalam program demo:
 *   kode;   //# penjelasan
 *   kode;   //# penjelasan ## penjelasan jika isi if/perulangan tidak dijalankan
 *   kode;   //# penjelasan >> penjelasan setelah method yang dipanggil selesai
 *   kode;   //-             baris ini tidak ditampilkan sebagai langkah
 * {nama} diganti dengan nilai variabel, sedangkan {lama:nama} dengan nilai sebelum baris dijalankan.
 */
class Perekam {

    private static final Pattern CATATAN = Pattern.compile("\\s*//([#-])(.*)$");
    private static final Pattern ISIAN = Pattern.compile("\\{(lama:)?([\\w.\\[\\]]+)}");
    private static final int BATAS_LANGKAH = 400;

    /** Nilai yang siap ditampilkan: teks biasa, atau ref ke object di heap. */
    record Nilai(String teks, String jenis, int ref) {}
    record Variabel(String nama, Nilai nilai, String asal) {}
    record Bingkai(String method, String kelas, int baris, List<Variabel> isi) {}
    record Benda(String tipe, String bentuk, List<Variabel> isi) {}
    record Potret(int baris, boolean kembali, List<Bingkai> stack, Map<Integer, Benda> heap, List<Variabel> milikClass, String layar) {}

    // Program pembungkus: menangkap teks yang dicetak agar bisa dibaca dari luar.
    private static final String PEMBUNGKUS = """
            public class Pembungkus {
                public static String teks = "";
                public static void main(String[] args) throws Throwable {
                    System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
                        private final java.io.ByteArrayOutputStream b = new java.io.ByteArrayOutputStream();
                        public void write(int x) { b.write(x); teks = b.toString(java.nio.charset.StandardCharsets.UTF_8); }
                        public void write(byte[] x, int dari, int n) { b.write(x, dari, n); teks = b.toString(java.nio.charset.StandardCharsets.UTF_8); }
                    }, true, "UTF-8"));
                    Class.forName(args[0]).getMethod("main", String[].class).invoke(null, (Object) new String[0]);
                    selesai();
                }
                static void selesai() { }
            }
            """;

    private final String nama;
    private final List<String> kode = new ArrayList<>();
    private final Map<Integer, String> catatan = new HashMap<>();
    private final Set<Integer> dilewati = new HashSet<>();
    private final Set<String> kelasDemo = new HashSet<>();
    private final Map<Long, Integer> nomorBenda = new HashMap<>();
    final List<String> peringatan = new ArrayList<>();
    String layarAkhir = "";

    Perekam(Path file) throws Exception {
        nama = file.getFileName().toString().replace(".java", "");
        for (String baris : Files.readAllLines(file)) {
            Matcher m = CATATAN.matcher(baris);
            if (m.find()) {
                int nomor = kode.size() + 1;
                if (m.group(1).equals("#")) catatan.put(nomor, m.group(2).strip());
                else dilewati.add(nomor);
                baris = baris.substring(0, m.start());
            }
            kode.add(baris);
        }
        while (kode.getLast().isBlank()) kode.removeLast();
    }

    /** Mengembalikan rekaman dalam bentuk JSON. */
    String rekam() throws Exception {
        Path kerja = Files.createTempDirectory("rekam-" + nama);
        try {
            Path sumber = kerja.resolve(nama + ".java");
            Files.write(sumber, kode);
            Path bungkus = Files.writeString(kerja.resolve("Pembungkus.java"), PEMBUNGKUS);
            int gagal = ToolProvider.getSystemJavaCompiler().run(null, null, null,
                    "-g", "-encoding", "UTF-8", "-d", kerja.toString(), sumber.toString(), bungkus.toString());
            if (gagal != 0) throw new IllegalStateException("Demo " + nama + " tidak bisa dikompilasi");
            try (Stream<Path> isi = Files.list(kerja)) {
                isi.map(p -> p.getFileName().toString()).filter(n -> n.endsWith(".class") && !n.startsWith("Pembungkus"))
                        .forEach(n -> kelasDemo.add(n.replace(".class", "")));
            }
            return json(susun(jalankan(kerja)));
        } finally {
            try (Stream<Path> isi = Files.walk(kerja)) {
                isi.sorted(Comparator.reverseOrder()).map(Path::toFile).forEach(File::delete);
            }
        }
    }

    // ---------- Menjalankan program sambil berhenti di setiap baris ----------

    private List<Potret> jalankan(Path kerja) throws Exception {
        LaunchingConnector penghubung = Bootstrap.virtualMachineManager().defaultConnector();
        Map<String, Connector.Argument> opsi = penghubung.defaultArguments();
        opsi.get("main").setValue("Pembungkus " + nama);
        opsi.get("options").setValue("-cp \"" + kerja + "\" -Xshare:auto -XX:TieredStopAtLevel=1");
        VirtualMachine vm = penghubung.launch(opsi);
        alirkan(vm.process());

        for (String kelas : List.of("Pembungkus", nama)) {
            var siap = vm.eventRequestManager().createClassPrepareRequest();
            siap.addClassFilter(kelas);
            siap.enable();
        }

        List<Potret> hasil = new ArrayList<>();
        try {
            boolean jalan = true;
            while (jalan) {
                EventSet kumpulan = vm.eventQueue().remove();
                boolean sudahDipotret = false;
                for (Event e : kumpulan) {
                    if (e instanceof ClassPrepareEvent p && p.referenceType().name().equals("Pembungkus")) {
                        vm.eventRequestManager().createBreakpointRequest(p.referenceType().methodsByName("selesai").getFirst().location()).enable();
                    } else if (e instanceof ClassPrepareEvent p) {
                        Method utama = p.referenceType().methodsByName("main").getFirst();
                        vm.eventRequestManager().createBreakpointRequest(utama.location()).enable();
                        vm.eventRequestManager().createExceptionRequest(null, true, false).enable();
                    } else if (e instanceof ExceptionEvent x) {
                        // Pastikan baris catch selalu menjadi satu langkah, dari mana pun exception-nya dilempar.
                        Location tangkap = x.catchLocation();
                        if (tangkap != null && kelasDemo.contains(tangkap.declaringType().name()) && vm.eventRequestManager().breakpointRequests().stream().noneMatch(b -> b.location().equals(tangkap))) {
                            vm.eventRequestManager().createBreakpointRequest(tangkap).enable();
                        }
                    } else if (!sudahDipotret && e instanceof LocatableEvent l && (e instanceof BreakpointEvent || e instanceof StepEvent)) {
                        sudahDipotret = true;
                        vm.eventRequestManager().deleteEventRequests(List.copyOf(vm.eventRequestManager().stepRequests()));
                        if (l.location().declaringType().name().equals("Pembungkus")) { jalan = false; break; }
                        hasil.add(potret(l.thread(), l.location()));
                        if (hasil.size() > BATAS_LANGKAH) throw new IllegalStateException("Demo " + nama + " terlalu panjang");
                        langkahBerikutnya(vm, l.thread());
                    } else if (e instanceof VMDeathEvent || e instanceof VMDisconnectEvent) {
                        throw new IllegalStateException("Demo " + nama + " berhenti sebelum selesai");
                    }
                }
                if (jalan) kumpulan.resume();
            }
            layarAkhir = bacaLayar(vm);
        } finally {
            try { vm.exit(0); } catch (VMDisconnectedException selesai) { /* program sudah berhenti sendiri */ }
        }
        return hasil;
    }

    private void langkahBerikutnya(VirtualMachine vm, ThreadReference t) {
        StepRequest langkah = vm.eventRequestManager().createStepRequest(t, StepRequest.STEP_LINE, StepRequest.STEP_INTO);
        for (String luar : List.of("java.*", "javax.*", "jdk.*", "sun.*", "com.sun.*", "Pembungkus*")) langkah.addClassExclusionFilter(luar);
        langkah.addCountFilter(1);
        langkah.setSuspendPolicy(EventRequest.SUSPEND_ALL);
        langkah.enable();
    }

    private static void alirkan(Process p) {
        // Pesan kesalahan program diteruskan agar mudah diperiksa saat membuat demo baru.
        Thread.startVirtualThread(() -> {
            try { p.getErrorStream().transferTo(System.err); } catch (Exception diabaikan) { /* proses ditutup */ }
        });
    }

    private boolean milikDemo(StackFrame f) {
        return kelasDemo.contains(f.location().declaringType().name());
    }

    private String bacaLayar(VirtualMachine vm) {
        ReferenceType b = vm.classesByName("Pembungkus").getFirst();
        return ((StringReference) b.getValue(b.fieldByName("teks"))).value();
    }

    // ---------- Memotret stack dan heap ----------

    private Potret potret(ThreadReference t, Location lokasi) throws Exception {
        record Mentah(String method, String kelas, int baris, LinkedHashMap<String, Value> isi) {}
        List<Mentah> mentah = new ArrayList<>();
        for (StackFrame f : t.frames()) {
            if (!milikDemo(f)) continue;
            Method m = f.location().method();
            LinkedHashMap<String, Value> isi = new LinkedHashMap<>();
            if (f.thisObject() != null && !m.isStatic()) isi.put("this", f.thisObject());
            for (LocalVariable v : m.variables().stream().sorted().toList()) {
                if (v.isVisible(f) && !v.name().equals("args")) isi.put(v.name(), f.getValue(v));
            }
            String nm = m.isConstructor() ? f.location().declaringType().name() : m.name();
            if (nm.startsWith("lambda$")) nm = "lambda";
            mentah.addFirst(new Mentah(nm, f.location().declaringType().name(), f.location().lineNumber(), isi));
        }
        Map<Integer, Benda> heap = new LinkedHashMap<>();
        List<Bingkai> stack = new ArrayList<>();
        for (Mentah m : mentah) {
            List<Variabel> isi = new ArrayList<>();
            for (var v : m.isi.entrySet()) isi.add(new Variabel(v.getKey(), nilai(v.getValue(), heap, t), null));
            stack.add(new Bingkai(m.method, m.kelas, m.baris, isi));
        }
        List<Variabel> milikClass = new ArrayList<>();
        for (String k : new TreeSet<>(kelasDemo)) {
            for (ReferenceType r : t.virtualMachine().classesByName(k)) {
                if (!r.isPrepared()) continue;
                for (Field f : r.fields()) {
                    if (f.isStatic() && !f.isFinal() && !f.isSynthetic()) milikClass.add(new Variabel(k + "." + f.name(), nilai(r.getValue(f), heap, t), null));
                }
            }
        }
        boolean diDemo = kelasDemo.contains(lokasi.declaringType().name());
        boolean diAwalBaris = diDemo && lokasi.method().locationsOfLine(lokasi.lineNumber()).stream().anyMatch(l -> l.codeIndex() == lokasi.codeIndex());
        return new Potret(diDemo ? lokasi.lineNumber() : -1, diDemo && !diAwalBaris, stack, heap, milikClass, bacaLayar(t.virtualMachine()));
    }

    private Nilai nilai(Value v, Map<Integer, Benda> heap, ThreadReference t) throws Exception {
        if (v == null) return new Nilai("null", "null", 0);
        if (v instanceof CharValue c) return new Nilai("'" + c.value() + "'", "char", 0);
        if (v instanceof PrimitiveValue p) return new Nilai(p.toString(), p.type().name(), 0);
        if (v instanceof StringReference s) return new Nilai("\"" + s.value() + "\"", "String", 0);
        ObjectReference o = (ObjectReference) v;
        String tipe = o.referenceType().name();
        if (Set.of("java.lang.Integer", "java.lang.Double", "java.lang.Boolean", "java.lang.Long", "java.lang.Character").contains(tipe)) {
            return nilai(o.getValue(o.referenceType().fieldByName("value")), heap, t);
        }
        o.disableCollection();
        int id = nomorBenda.computeIfAbsent(o.uniqueID(), k -> nomorBenda.size() + 1);
        if (heap.containsKey(id)) return new Nilai(null, "ref", id);
        List<Variabel> isi = new ArrayList<>();
        String bentuk = "object";
        heap.put(id, new Benda(tipe, bentuk, isi));
        if (o instanceof ArrayReference a) {
            bentuk = "array";
            for (int i = 0; i < a.length(); i++) isi.add(new Variabel("" + i, nilai(a.getValue(i), heap, t), null));
        } else if (tipe.contains("$$Lambda")) {
            bentuk = "lambda";
            tipe = "lambda";
        } else if (turunan(o, "java.util.Map")) {
            bentuk = "map";
            ArrayReference pasangan = (ArrayReference) panggil((ObjectReference) panggil(o, "entrySet", "()Ljava/util/Set;", t), "toArray", "()[Ljava/lang/Object;", t);
            for (Value p : pasangan.getValues()) {
                Nilai kunci = nilai(panggil((ObjectReference) p, "getKey", "()Ljava/lang/Object;", t), heap, t);
                isi.add(new Variabel(kunci.teks(), nilai(panggil((ObjectReference) p, "getValue", "()Ljava/lang/Object;", t), heap, t), null));
            }
        } else if (turunan(o, "java.util.Collection")) {
            bentuk = "koleksi";
            ArrayReference a = (ArrayReference) panggil(o, "toArray", "()[Ljava/lang/Object;", t);
            for (int i = 0; i < a.length(); i++) isi.add(new Variabel("" + i, nilai(a.getValue(i), heap, t), null));
        } else if (turunan(o, "java.lang.Throwable")) {
            bentuk = "exception";
            isi.add(new Variabel("pesan", nilai(panggil(o, "getMessage", "()Ljava/lang/String;", t), heap, t), null));
        } else if (kelasDemo.contains(tipe)) {
            List<Field> semua = new ArrayList<>();
            for (ClassType k = (ClassType) o.referenceType(); k != null && kelasDemo.contains(k.name()); k = k.superclass()) {
                semua.addAll(0, k.fields().stream().filter(f -> !f.isStatic() && !f.isSynthetic()).toList());
            }
            for (Field f : semua) isi.add(new Variabel(f.name(), nilai(o.getValue(f), heap, t), f.declaringType().name()));
        }
        heap.put(id, new Benda(tipe.replaceAll("[\\w$]+\\.", ""), bentuk, isi));
        return new Nilai(null, "ref", id);
    }

    private static boolean turunan(ObjectReference o, String tipe) {
        if (!(o.referenceType() instanceof ClassType k)) return false;
        for (ClassType c = k; c != null; c = c.superclass()) if (c.name().equals(tipe)) return true;
        return k.allInterfaces().stream().anyMatch(i -> i.name().equals(tipe));
    }

    private static Value panggil(ObjectReference o, String method, String bentuk, ThreadReference t) throws Exception {
        Method m = ((ClassType) o.referenceType()).concreteMethodByName(method, bentuk);
        return o.invokeMethod(t, m, List.of(), ObjectReference.INVOKE_SINGLE_THREADED);
    }

    // ---------- Menyusun langkah beserta penjelasannya ----------

    record Langkah(int baris, String teks, Potret sebelum, Potret sesudah) {}

    private List<Langkah> susun(List<Potret> potret) {
        List<Langkah> hasil = new ArrayList<>();
        Set<Integer> tanpaCatatan = new TreeSet<>();
        for (int i = 0; i < potret.size(); i++) {
            Potret ini = potret.get(i);
            if (ini.baris < 1) continue;
            Potret lanjut = i + 1 < potret.size() ? potret.get(i + 1) : new Potret(-1, false, List.of(), Map.of(), ini.milikClass, layarAkhir);
            String teks = penjelasan(ini, lanjut);
            if (teks == null) {
                if (!dilewati.contains(ini.baris) && !ini.kembali && !catatan.containsKey(ini.baris)) tanpaCatatan.add(ini.baris);
                // Langkah tanpa penjelasan digabung ke langkah sebelumnya agar keadaannya tidak hilang.
                if (!hasil.isEmpty()) hasil.set(hasil.size() - 1, new Langkah(hasil.getLast().baris, hasil.getLast().teks, hasil.getLast().sebelum, lanjut));
                continue;
            }
            // Pada baris throw, stack diperlihatkan sebelum kotak-kotaknya dibuang.
            boolean melempar = kode.get(ini.baris - 1).strip().startsWith("throw ");
            hasil.add(new Langkah(ini.baris, teks, ini, melempar ? ini : lanjut));
        }
        if (!tanpaCatatan.isEmpty()) peringatan.add(nama + ": baris tanpa penjelasan " + tanpaCatatan);
        return hasil;
    }

    private String penjelasan(Potret ini, Potret lanjut) {
        String semua = catatan.get(ini.baris);
        if (semua == null) {
            if (!kode.get(ini.baris - 1).strip().startsWith("}") || dilewati.contains(ini.baris) || ini.kembali) return null;
            Bingkai b = ini.stack.getLast();
            if (lanjut.stack.size() >= ini.stack.size()) return null;   // hanya penutup if atau perulangan
            if (ini.stack.size() == 1) return "Program selesai.";
            return b.method.equals(b.kelas) ? "Constructor `" + b.method + "` selesai." : "Method `" + b.method + "` selesai. Kotak variabelnya dibuang.";
        }
        String[] balik = semua.split("\\s*>>\\s*", 2);
        if (ini.kembali) return balik.length == 2 ? balik[1] : null;
        String[] cabang = balik[0].split("\\s*##\\s*", 2);
        if (cabang.length == 1) return cabang[0].isEmpty() ? null : cabang[0];
        int isiBlok = ini.baris + 1;
        while (isiBlok <= kode.size() && (kode.get(isiBlok - 1).isBlank() || kode.get(isiBlok - 1).strip().matches("//.*|try \\{"))) isiBlok++;
        return lanjut.baris == isiBlok ? cabang[0] : cabang[1];
    }

    private String isiNilai(String teks, Potret sebelum, Potret sesudah) {
        int dalam = sebelum.stack.size();
        return ISIAN.matcher(teks).replaceAll(m -> {
            boolean lama = m.group(1) != null || sesudah.stack.size() < dalam;
            String n = cari(m.group(2), lama ? sebelum : sesudah, dalam);
            if (n == null) n = cari(m.group(2), sebelum, dalam);
            if (n == null) { peringatan.add(nama + ": {" + m.group(2) + "} tidak ditemukan"); n = "?"; }
            return Matcher.quoteReplacement("`" + n + "`");
        });
    }

    /** Membaca nilai seperti total, this.saldo, atau angka[i] dari sebuah potret. */
    private String cari(String jalur, Potret p, int dalam) {
        if (p.stack.size() < dalam) return null;
        List<Variabel> isi = p.stack.get(dalam - 1).isi;
        Nilai kini = null;
        for (String bagian : jalur.replace("[", ".[").split("\\.")) {
            if (bagian.startsWith("[")) {
                String dalamKurung = bagian.substring(1, bagian.length() - 1);
                bagian = dalamKurung.matches("\\d+") ? dalamKurung : cari(dalamKurung, p, dalam);
            }
            kini = ambil(isi, bagian);
            if (kini == null) {
                Nilai ini = ambil(isi, "this");
                if (ini != null && p.heap.containsKey(ini.ref)) kini = ambil(p.heap.get(ini.ref).isi, bagian);
            }
            if (kini == null) {
                for (Variabel v : p.milikClass) if (v.nama.endsWith("." + bagian)) kini = v.nilai;
            }
            if (kini == null) return null;
            if (kini.ref > 0) isi = p.heap.get(kini.ref).isi;
        }
        return kini.ref > 0 ? p.heap.get(kini.ref).tipe : kini.teks;
    }

    private static Nilai ambil(List<Variabel> isi, String nama) {
        for (Variabel v : isi) if (v.nama.equals(nama)) return v.nilai;
        return null;
    }

    // ---------- Menulis JSON ----------

    private String json(List<Langkah> langkah) {
        StringBuilder s = new StringBuilder("{\"kode\":[");
        s.append(String.join(",", Sorot.baris(String.join("\n", kode)).stream().map(Perekam::kutip).toList()));
        s.append("],\"langkah\":[");
        List<String> semua = new ArrayList<>();
        for (Langkah l : langkah) {
            StringBuilder h = new StringBuilder();
            for (var b : l.sesudah.heap.entrySet()) {
                if (!h.isEmpty()) h.append(',');
                h.append("\"").append(b.getKey()).append("\":{\"t\":").append(kutip(b.getValue().tipe)).append(",\"j\":\"").append(b.getValue().bentuk)
                        .append("\",\"v\":").append(daftar(b.getValue().isi)).append('}');
            }
            String f = String.join(",", l.sesudah.stack.stream().map(b -> "{\"m\":" + kutip(b.method) + ",\"k\":" + kutip(b.kelas) + ",\"b\":" + b.baris + ",\"v\":" + daftar(b.isi) + "}").toList());
            semua.add("{\"b\":" + l.baris + ",\"t\":" + kutip(Markdown.sebaris(isiNilai(l.teks, l.sebelum, l.sesudah))) + ",\"f\":[" + f + "],\"h\":{" + h + "},\"s\":" + daftar(l.sesudah.milikClass) + ",\"o\":" + kutip(l.sesudah.layar) + "}");
        }
        return s.append(String.join(",\n", semua)).append("]}").toString();
    }

    private static String daftar(List<Variabel> isi) {
        return "[" + String.join(",", isi.stream().map(v -> "[" + kutip(v.nama) + "," + (v.nilai.ref > 0 ? v.nilai.ref : kutip(v.nilai.teks)) + "," + kutip(v.nilai.jenis)
                + (v.asal == null ? "" : "," + kutip(v.asal)) + "]").toList()) + "]";
    }

    static String kutip(String t) {
        StringBuilder s = new StringBuilder("\"");
        for (char c : t.toCharArray()) {
            switch (c) {
                case '"' -> s.append("\\\"");
                case '\\' -> s.append("\\\\");
                case '\n' -> s.append("\\n");
                case '\r' -> { }
                case '\t' -> s.append("\\t");
                case '<' -> s.append("\\u003c");
                default -> s.append(c);
            }
        }
        return s.append('"').toString();
    }
}
