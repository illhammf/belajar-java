import java.util.*;
import java.util.regex.*;

/** Mengubah materi bergaya Markdown menjadi HTML, termasuk demo, alat interaktif, dan kuis. */
class Markdown {

    record Judul(String id, String teks) {}
    record BlokKode(String keterangan, String kode, String jawaban) {}

    final List<Judul> judul = new ArrayList<>();
    final List<String> demo = new ArrayList<>();
    final List<String> gambar = new ArrayList<>();
    final List<BlokKode> kode = new ArrayList<>();
    final StringBuilder isi = new StringBuilder();
    final StringBuilder kuis = new StringBuilder();
    int jumlahSoal;

    private final String nomor;
    private final List<String> baris;
    private int i;

    Markdown(String nomor, String teks) {
        this.nomor = nomor;
        this.baris = teks.lines().toList();
        while (i < baris.size()) {
            if (baris.get(i).strip().equals("## Kuis")) { i++; bacaKuis(); } else bacaBlok(isi);
        }
    }

    /** Tulisan di dalam satu baris: `kode`, **tebal**, *miring*, gambar, dan tautan. */
    static String sebaris(String t) {
        List<String> simpan = new ArrayList<>();
        Matcher m = Pattern.compile("`([^`]+)`").matcher(t);
        t = m.replaceAll(x -> { simpan.add("<code>" + Sorot.aman(x.group(1)) + "</code>"); return "\u0001" + (simpan.size() - 1) + "\u0002"; });
        t = Sorot.aman(t);
        t = t.replaceAll("\\*\\*(.+?)\\*\\*", "<strong>$1</strong>").replaceAll("(?<![\\w*])\\*([^*\\s][^*]*)\\*(?!\\w)", "<em>$1</em>");
        t = t.replaceAll("\\[([^\\]]+)]\\(([^)\\s]+)\\)", "<a href=\"$2\">$1</a>");
        return Pattern.compile("\u0001(\\d+)\u0002").matcher(t).replaceAll(x -> Matcher.quoteReplacement(simpan.get(Integer.parseInt(x.group(1)))));
    }

    static String id(String t) {
        return t.toLowerCase().replaceAll("[`*]", "").replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");
    }

    private void bacaBlok(StringBuilder ke) {
        String b = baris.get(i).strip();
        if (b.isEmpty()) { i++; return; }
        if (b.startsWith("## ")) {
            String t = b.substring(3), id = id(t);
            judul.add(new Judul(id, t));
            ke.append("<h2 id=\"").append(id).append("\">").append(sebaris(t)).append("</h2>\n");
            i++;
        } else if (b.startsWith("### ")) {
            ke.append("<h3>").append(sebaris(b.substring(4))).append("</h3>\n");
            i++;
        } else if (b.startsWith("```")) {
            ke.append(bacaKode(null));
        } else if (b.startsWith(":demo ")) {
            String[] p = b.substring(6).split("\\s*\\|\\s*", 2);
            demo.add(p[0]);
            ke.append("<figure class=\"pemutar\" data-demo=\"").append(p[0]).append("\"><figcaption>").append(sebaris(p[1])).append("</figcaption>{{demo:").append(p[0]).append("}}</figure>\n");
            i++;
        } else if (b.startsWith(":alat ")) {
            String[] p = b.substring(6).split("\\s*\\|\\s*", 2);
            ke.append("<figure class=\"alat\" data-alat=\"").append(p[0]).append("\"><figcaption>").append(sebaris(p[1])).append("</figcaption><div class=\"isi-alat\"><noscript>Aktifkan JavaScript untuk mencoba bagian ini.</noscript></div></figure>\n");
            i++;
        } else if (b.startsWith("![")) {
            StringBuilder s = new StringBuilder("<div class=\"galeri\">");
            Matcher m = Pattern.compile("!\\[([^]]*)]\\(([^)]+)\\)").matcher("");
            while (i < baris.size() && m.reset(baris.get(i)).find()) {
                // Alamatnya ditulis dari web/materi/ supaya gambarnya juga tampil saat file ini dibuka di GitHub.
                String asal = m.group(2).replaceFirst("^(\\.\\./)+", "");
                gambar.add(asal);
                s.append("<figure><img loading=\"lazy\"").append(Bangun.ukuranGambar(asal)).append(" src=\"").append(Bangun.alamatGambar(asal)).append("\" alt=\"").append(Sorot.aman(m.group(1))).append("\"><figcaption>").append(sebaris(m.group(1))).append("</figcaption></figure>");
                i++;
            }
            ke.append(s).append("</div>\n");
        } else if (b.startsWith("> ")) {
            StringBuilder s = new StringBuilder();
            while (i < baris.size() && baris.get(i).startsWith("> ")) s.append(baris.get(i++).substring(2)).append(' ');
            String t = s.toString().strip();
            String jenis = t.startsWith("**Hati-hati") ? "awas" : t.startsWith("**Ibarat") ? "ibarat" : "catatan";
            ke.append("<aside class=\"").append(jenis).append("\"><p>").append(sebaris(t)).append("</p></aside>\n");
        } else if (b.startsWith("|")) {
            bacaTabel(ke);
        } else if (b.matches("(- |\\d+\\. ).*")) {
            boolean urut = Character.isDigit(b.charAt(0));
            ke.append(urut ? "<ol>" : "<ul>");
            while (i < baris.size() && baris.get(i).strip().matches("(- |\\d+\\. ).*")) ke.append("<li>").append(sebaris(baris.get(i++).strip().replaceFirst("^(- |\\d+\\. )", ""))).append("</li>");
            ke.append(urut ? "</ol>\n" : "</ul>\n");
        } else {
            StringBuilder s = new StringBuilder();
            while (i < baris.size() && !baris.get(i).isBlank() && !baris.get(i).matches("(#|```|:demo|:alat|!\\[|> |\\||- |\\? |\\?susun).*")) s.append(baris.get(i++).strip()).append(' ');
            if (s.isEmpty()) throw new IllegalStateException("Pertemuan " + nomor + ", baris tidak dikenali: " + b);
            ke.append("<p>").append(sebaris(s.toString().strip())).append("</p>\n");
        }
    }

    private String bacaKode(String jawaban) {
        String ket = baris.get(i++).strip().substring(3).strip();
        StringBuilder s = new StringBuilder();
        while (!baris.get(i).strip().equals("```")) s.append(baris.get(i++)).append('\n');
        i++;
        String isiKode = s.toString().stripTrailing();
        if (ket.startsWith("java")) kode.add(new BlokKode(ket, isiKode, jawaban));
        String tampil = isiKode.replaceAll("(?m)^---$\\n?", "\n");
        return "<pre class=\"kode\"" + (ket.startsWith("java") || ket.startsWith("powershell") ? " data-salin" : "") + "><code>" + (ket.startsWith("java") ? Sorot.blok(tampil) : Sorot.aman(tampil)) + "</code></pre>\n";
    }

    private void bacaTabel(StringBuilder ke) {
        ke.append("<div class=\"geser\"><table>");
        boolean kepala = true;
        while (i < baris.size() && baris.get(i).startsWith("|")) {
            String b = baris.get(i++).strip();
            if (b.matches("\\|[-:| ]+\\|")) { kepala = false; ke.append("<tbody>"); continue; }
            ke.append(kepala ? "<thead><tr>" : "<tr>");
            for (String s : b.substring(1, b.length() - 1).split("(?<!\\\\)\\|")) {
                String tag = kepala ? "th" : "td";
                ke.append('<').append(tag).append('>').append(sebaris(s.strip().replace("\\|", "|"))).append("</").append(tag).append('>');
            }
            ke.append(kepala ? "</tr></thead>" : "</tr>");
        }
        ke.append("</tbody></table></div>\n");
    }

    // ---------- Kuis ----------
    // ? pertanyaan            lalu pilihan: [x] benar :: penjelasan   atau   [ ] salah :: penjelasan
    // ?susun pertanyaan       lalu blok kode dengan urutan yang benar dan satu baris :: penjelasan

    private void bacaKuis() {
        while (i < baris.size()) {
            String b = baris.get(i).strip();
            if (b.isEmpty()) { i++; continue; }
            jumlahSoal++;
            i++;
            if (b.startsWith("?susun ")) {
                int awal = kode.size();
                while (baris.get(i).isBlank()) i++;
                bacaKode(null);
                String penjelasan = baris.get(i++).strip().substring(2).strip();
                List<String> urutan = kode.get(awal).kode().lines().filter(x -> !x.isBlank() && !x.equals("---")).toList();
                List<Integer> acak = new ArrayList<>();
                for (int k = 0; k < urutan.size(); k++) acak.add(k);
                List<Integer> benar = List.copyOf(acak);
                Random r = new Random(nomor.hashCode() * 31L + jumlahSoal);
                do Collections.shuffle(acak, r); while (acak.equals(benar));
                kuis.append("<fieldset class=\"soal susun\" data-jelas=\"").append(Sorot.aman(sebaris(penjelasan))).append("\"><legend>").append(sebaris(b.substring(7))).append("</legend><ol class=\"kartu-baris\">");
                List<String> html = Sorot.baris(String.join("\n", urutan));
                for (int k : acak) kuis.append("<li data-urut=\"").append(k).append("\" data-teks=\"").append(Sorot.aman(urutan.get(k).strip())).append("\"><code>").append(html.get(k)).append("</code></li>");
                kuis.append("</ol></fieldset>\n");
            } else if (b.startsWith("? ")) {
                StringBuilder soal = new StringBuilder("<legend>" + sebaris(b.substring(2)) + "</legend>");
                int letakKode = -1;
                while (!baris.get(i).strip().matches("\\[[x ]].*")) {
                    if (baris.get(i).strip().startsWith("```")) { letakKode = kode.size(); soal.append(bacaKode(null)); } else i++;
                }
                StringBuilder pilihan = new StringBuilder();
                String benar = null;
                while (i < baris.size() && baris.get(i).strip().matches("\\[[x ]].*")) {
                    String p = baris.get(i++).strip();
                    String[] bagian = p.substring(3).strip().split("\\s*::\\s*", 2);
                    boolean ok = p.charAt(1) == 'x';
                    if (ok) benar = bagian[0];
                    pilihan.append("<li><button type=\"button\" data-benar=\"").append(ok).append("\" data-jelas=\"").append(Sorot.aman(sebaris(bagian[1]))).append("\">").append(sebaris(bagian[0])).append("</button></li>");
                }
                if (benar == null) throw new IllegalStateException("Kuis " + nomor + " tanpa jawaban benar: " + b);
                if (letakKode >= 0) kode.set(letakKode, new BlokKode(kode.get(letakKode).keterangan(), kode.get(letakKode).kode(), benar));
                kuis.append("<fieldset class=\"soal\">").append(soal).append("<ul class=\"pilihan\">").append(pilihan).append("</ul></fieldset>\n");
            } else {
                throw new IllegalStateException("Kuis " + nomor + ", baris tidak dikenali: " + b);
            }
        }
    }
}
