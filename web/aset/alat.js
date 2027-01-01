// Alat interaktif di setiap materi. Satu fungsi untuk satu alat, namanya dipakai di materi: ":alat nama | judul".
"use strict";

const rupiah = n => "Rp" + n.toLocaleString("id-ID");
const pilihan = (isi, mono = false) => `<div class="pilih${mono ? " mono" : ""}" role="group">${isi.map((t, i) => `<button type="button" aria-pressed="${i === 0}">${aman(t)}</button>`).join("")}</div>`;
function pasangPilihan(wadah, saatDipilih) {
  const tombol = $$("button", wadah);
  tombol.forEach((b, i) => b.onclick = () => { tombol.forEach(x => x.setAttribute("aria-pressed", x === b)); saatDipilih(i); });
}
function kabari(el, teks, jenis = "") { el.className = "kabar " + jenis; el.innerHTML = teks; }
function goyang(el) { el.classList.remove("goyang"); void el.offsetWidth; el.classList.add("goyang"); }

/** Di layar kecil gambarnya lebih lebar dari layar, jadi digulung supaya titik x ada di tengah. */
function sorotkan(el, x, halus = false) {
  const g = el.closest(".geser-alat"), svg = el.closest("svg");
  if (g && g.scrollWidth > g.clientWidth) g.scrollTo({ left: x * svg.clientWidth / svg.viewBox.baseVal.width - g.clientWidth / 2, behavior: halus && !TENANG.matches ? "smooth" : "auto" });
}

/** Kereta kecil yang berjalan mengikuti beberapa jalur SVG secara berurutan. */
const KERETA = '<g class="ker"><path d="M-22 -11H10Q24 -10 26 7Q26 9 23 9H-22Q-25 9 -25 6V-8Q-25 -11 -22 -11Z"/><rect class="jendela" x="-19" y="-6" width="9" height="7"/><rect class="jendela" x="-6" y="-6" width="9" height="7"/><path class="jendela" d="M8 -6q8 1 10 7H8z"/></g>';
function lajukan(ker, jalur, { kecepatan = .42, saatLewat = () => {} } = {}) {
  ker.nomor = (ker.nomor || 0) + 1;
  const nomor = ker.nomor;
  return new Promise(async selesai => {
    for (const [n, p] of jalur.entries()) {
      const L = p.getTotalLength(), letak = s => {
        const a = p.getPointAtLength(Math.max(0, s - 3)), b = p.getPointAtLength(Math.min(L, s + 3)), c = p.getPointAtLength(s);
        sorotkan(ker, c.x);
        ker.setAttribute("transform", `translate(${c.x} ${c.y - 7}) rotate(${Math.atan2(b.y - a.y, b.x - a.x) * 180 / Math.PI})`);
      };
      if (!TENANG.matches) await new Promise(r => {
        const awal = performance.now();
        (function maju(t) {
          if (ker.nomor !== nomor) return;
          const s = Math.min(L, (t - awal) * kecepatan);
          letak(s);
          s < L ? requestAnimationFrame(maju) : r();
        })(awal);
      });
      if (ker.nomor !== nomor) return;
      letak(L);
      await saatLewat(n);
      if (ker.nomor !== nomor) return;
    }
    selesai();
  });
}

const ALAT = {
  // Pertemuan 01: class sebagai cetakan
  cetakan(w) {
    w.innerHTML = `<form class="baris-alat"><label>Nama<input type="text" name="nama" value="Ilham" maxlength="16" autocomplete="off"></label><label>Umur<input type="text" name="umur" value="20" inputmode="numeric" maxlength="3" style="width:5.500rem"></label><button class="tombol utama">Cetak object</button></form>
      <pre class="kode-alat"></pre>
      <div class="pabrik"><div class="cetak"><strong>class Mahasiswa</strong><br>String nama<br>int umur<br>void perkenalan()</div><div class="hasil-cetak"></div></div>`;
    const form = $("form", w), hasil = $(".hasil-cetak", w), kode = $(".kode-alat", w);
    const orang = [];
    const cetak = (nama, umur) => {
      const v = "abcdef"[orang.length];
      orang.push(v);
      kode.innerHTML = `<span>Mahasiswa ${v} = new Mahasiswa();</span><span>${v}.nama = "${aman(nama)}";</span><span>${v}.umur = ${umur};</span>`;
      const el = buat(`<div class="orang"><strong>${v}</strong><p>nama: ${aman(nama)}<br>umur: ${umur}</p><button type="button">${v}.perkenalan()</button></div>`);
      $("button", el).onclick = () => {
        $(".balon", el)?.remove();
        const b = buat(`<div class="balon" role="status">Halo, saya ${aman(nama)}</div>`);
        el.append(b);
        setTimeout(() => b.remove(), 2600);
      };
      hasil.append(el);
      if (orang.length === 6) { $(".tombol", form).disabled = true; $(".tombol", form).textContent = "Cukup 6 object"; }
    };
    form.onsubmit = e => {
      e.preventDefault();
      const nama = form.nama.value.trim(), umur = form.umur.value.trim();
      if (!nama || !/^\d+$/.test(umur)) return goyang(form);
      const c = $(".cetak", w);
      c.classList.remove("tekan"); void c.offsetWidth; c.classList.add("tekan");
      setTimeout(() => cetak(nama, +umur), TENANG.matches ? 0 : 220);
      form.nama.value = ["Rina", "Siti", "Andi", "Dewi", "Budi", ""][orang.length] || "";
    };
    cetak("Ilham", 20);
    form.nama.value = "Rina"; form.umur.value = "19";
  },

  // Pertemuan 02: byte dan overflow
  bit(w) {
    w.innerHTML = `<div class="bit">${[-128, 64, 32, 16, 8, 4, 2, 1].map(n => `<button type="button" data-n="${n}"><span>0</span><small>${n}</small></button>`).join("")}</div>
      <p class="angka-besar"><span></span><small>byte</small></p>
      <div class="baris-alat"><button type="button" class="tombol" data-d="-1">Kurang 1</button><button type="button" class="tombol utama" data-d="1">Tambah 1</button><button type="button" class="tombol" data-ke="127">Lompat ke 127</button></div><p class="kabar" role="status"></p>`;
    let n = 125;
    const kabar = $(".kabar", w), angka = $(".angka-besar", w), tampil = () => {
      $("span", angka).textContent = n;
      for (const b of $$(".bit button", w)) { const nyala = !!((n & 255) & Math.abs(b.dataset.n)); b.setAttribute("aria-pressed", nyala); $("span", b).textContent = +nyala; }
    };
    const ubah = baru => {
      const jadi = (baru << 24) >> 24;
      if (jadi !== baru) { goyang(angka); kabari(kabar, `<strong>Overflow.</strong> ${n} ${baru > n ? "ditambah" : "dikurangi"} 1 menjadi ${jadi}. Kedelapan bit sudah terpakai, jadi angkanya berputar ke ujung satunya.`, "tidak"); }
      else kabari(kabar, n === 127 || jadi === 127 ? "127 adalah nilai terbesar untuk <code>byte</code>. Coba tambah 1 lagi." : "Kotak yang menyala dijumlahkan. Kotak paling kiri bernilai negatif.");
      n = jadi; tampil();
    };
    for (const b of $$("[data-d]", w)) b.onclick = () => ubah(n + +b.dataset.d);
    $("[data-ke]", w).onclick = () => ubah(127);
    for (const b of $$(".bit button", w)) b.onclick = () => { n = ((n ^ Math.abs(b.dataset.n)) << 24) >> 24; tampil(); kabari(kabar, "Kotak yang menyala dijumlahkan. Kotak paling kiri bernilai negatif."); };
    tampil(); ubah(n);
  },

  // Pertemuan 03: percabangan sebagai wesel rel
  wesel(w) {
    w.innerHTML = `<label class="baris-alat" style="align-items:center;font-weight:650">nilai = <output style="min-width:2.5ch;font-size:1.5rem;font-weight:850">78</output><input type="range" min="0" max="100" value="78" style="flex:1;min-width:180px"></label>
      <div class="geser-alat"><svg class="lintasan" viewBox="0 0 820 250" role="img" aria-label="Tiga jalur sesuai nilai">
        <path class="alas" data-j="0" d="M20 190H190"/><path class="alas" data-j="1" d="M190 190C260 190 260 50 330 50H660"/><path class="alas" data-j="2" d="M190 190H400"/><path class="alas" data-j="3" d="M400 190C460 190 460 120 520 120H660"/><path class="alas" data-j="4" d="M400 190H660"/>
        <path class="bantalan" d="M20 190H660M190 190C260 190 260 50 330 50H660M400 190C460 190 460 120 520 120H660"/>
        <circle class="sinyal" cx="190" cy="214" r="9"/><circle class="sinyal" cx="400" cy="214" r="9"/>
        <text class="syarat" x="190" y="243" text-anchor="middle">nilai &gt;= 85</text><text class="syarat" x="400" y="243" text-anchor="middle">nilai &gt;= 70</text>
        <rect class="peron" x="672" y="30" width="130" height="40" rx="6"/><text x="737" y="57" text-anchor="middle">A</text><rect class="peron" x="672" y="100" width="130" height="40" rx="6"/><text x="737" y="127" text-anchor="middle">B</text><rect class="peron" x="672" y="170" width="130" height="40" rx="6"/><text x="737" y="197" text-anchor="middle">else: C</text>
        ${KERETA}</svg></div><p class="kabar" role="status"></p>`;
    const g = $("input", w), j = $$(".alas", w), sinyal = $$(".sinyal", w), peron = $$(".peron", w), ker = $(".ker", w), kabar = $(".kabar", w);
    let jam;
    const jalan = async () => {
      const n = +g.value, rute = n >= 85 ? [0, 1] : n >= 70 ? [0, 2, 3] : [0, 2, 4];
      j.forEach(x => x.classList.remove("lewat")); sinyal.forEach(x => x.setAttribute("class", "sinyal")); peron.forEach(x => x.classList.remove("sampai"));
      kabari(kabar, `Kereta berangkat membawa nilai ${n}.`);
      await lajukan(ker, rute.map(i => j[i]), { saatLewat: async k => {
        j[rute[k]].classList.add("lewat");
        if (k === rute.length - 1) return;
        const batas = k === 0 ? 85 : 70, ya = n >= batas;
        sinyal[k].classList.add(ya ? "hijau" : "merah");
        kabari(kabar, `${n} &gt;= ${batas} hasilnya <strong>${ya}</strong>. ${ya ? "Belok di sini, syarat lain tidak diperiksa." : "Terus lurus ke syarat berikutnya."}`);
        await tunggu(750);
      } });
      const p = n >= 85 ? 0 : n >= 70 ? 1 : 2;
      peron[p].classList.add("sampai");
      kabari(kabar, `Nilai ${n} berhenti di predikat <strong>${"ABC"[p]}</strong>. ${p === 0 ? "Syarat kedua tidak pernah diperiksa." : p === 1 ? "Syarat pertama salah, syarat kedua benar." : "Semua syarat salah, jadi masuk <code>else</code>."}`, "ya");
    };
    g.oninput = () => { $("output", w).textContent = g.value; clearTimeout(jam); jam = setTimeout(jalan, 260); };
    saatTerlihat(w, jalan);
  },

  // Pertemuan 05: data terbuka dan data yang dijaga
  penjaga(w) {
    w.innerHTML = `${pilihan(["int saldo", "private int saldo"], true)}
      <div class="brankas"><div class="kotak-saldo"><span>Rekening r</span><strong></strong></div><button type="button" class="tombol kecil ulang">Kembalikan saldo</button></div>
      <div class="pilih mono">${["r.saldo = -999999", "r.setor(25000)", "r.setor(-20000)", "r.tarik(500000)"].map(t => `<button type="button" class="aksi-saldo">${t}</button>`).join("")}</div><p class="kabar" role="status"></p>`;
    let saldo = 50000, kunci = false;
    const kotak = $(".kotak-saldo", w), kabar = $(".kabar", w), tampil = () => { $("strong", kotak).textContent = (saldo < 0 ? "-" : "") + rupiah(Math.abs(saldo)); kotak.classList.toggle("terkunci", kunci); kotak.classList.toggle("rusak", saldo < 0); };
    const awal = () => { saldo = 50000; tampil(); kabari(kabar, kunci ? "Sekarang atributnya <code>private</code>. Coba rusak lagi." : "Atributnya terbuka. Coba tekan tombol pertama."); };
    pasangPilihan($(".pilih", w), i => { kunci = i === 1; awal(); });
    $(".ulang", w).onclick = awal;
    const [langsung, setor, minus, tarik] = $$(".aksi-saldo", w);
    langsung.onclick = () => {
      if (kunci) { goyang(kotak); return kabari(kabar, "Compiler menolak: <code>saldo has private access in Rekening</code>. Programnya bahkan tidak bisa dijalankan.", "ya"); }
      saldo = -999999; tampil(); goyang(kotak); kabari(kabar, "Saldo rusak. Tidak ada satu pun yang mencegah, dan tidak ada pesan kesalahan.", "tidak");
    };
    setor.onclick = () => { saldo += 25000; tampil(); kabari(kabar, `Diterima. Saldo sekarang ${saldo < 0 ? "-" : ""}${rupiah(Math.abs(saldo))}.`, saldo < 0 ? "tidak" : "ya"); };
    minus.onclick = () => { goyang(kotak); kabari(kabar, "Ditolak oleh <code>setor()</code> karena jumlahnya tidak lebih dari 0. Saldo tidak tersentuh.", "ya"); };
    tarik.onclick = () => { if (saldo >= 500000) { saldo -= 500000; tampil(); return kabari(kabar, "Diterima, saldonya cukup.", "ya"); } goyang(kotak); kabari(kabar, "Ditolak oleh <code>tarik()</code> karena saldonya tidak cukup.", "ya"); };
    awal();
  },

  // Pertemuan 09: lima bentuk pewarisan
  silsilah(w) {
    const B = [
      ["Single", "Satu class mewarisi satu induk.", { Hewan: [340, 50], Kucing: [340, 190] }, [["Kucing", "Hewan"]], "class Kucing extends Hewan { }"],
      ["Multilevel", "Turunan yang diwarisi lagi, seperti kakek, ayah, dan anak.", { Organisme: [340, 36], Hewan: [340, 120], Kucing: [340, 204] }, [["Hewan", "Organisme"], ["Kucing", "Hewan"]], "class Hewan extends Organisme { }\nclass Kucing extends Hewan { }"],
      ["Hierarchical", "Satu induk punya beberapa turunan.", { Hewan: [340, 50], Kucing: [110, 190], Sapi: [340, 190], Burung: [570, 190] }, [["Kucing", "Hewan"], ["Sapi", "Hewan"], ["Burung", "Hewan"]], "class Kucing extends Hewan { }\nclass Sapi extends Hewan { }\nclass Burung extends Hewan { }"],
      ["Multiple", "Dua induk sekaligus. Di Java hanya bisa lewat interface.", { "Kamera*": [190, 50], "Musik*": [490, 50], Ponsel: [340, 190] }, [["Ponsel", "Kamera*"], ["Ponsel", "Musik*"]], "class Ponsel implements Kamera, Musik { }"],
      ["Hybrid", "Gabungan pewarisan class dan interface.", { Perangkat: [190, 36], Komputer: [190, 120], "BisaDibawa*": [500, 120], Laptop: [340, 204] }, [["Komputer", "Perangkat"], ["Laptop", "Komputer"], ["Laptop", "BisaDibawa*"]], "class Komputer extends Perangkat { }\nclass Laptop extends Komputer implements BisaDibawa { }"],
    ];
    w.innerHTML = `${pilihan(B.map(b => b[0]))}<div class="geser-alat"><svg class="silsilah-gambar" viewBox="0 0 680 240" role="img" aria-label="Diagram pewarisan"><defs><marker id="kepala" viewBox="0 0 12 12" refX="10" refY="6" markerWidth="5" markerHeight="5" orient="auto"><path d="M0 0L12 6L0 12z" fill="var(--rel)"/></marker></defs><g class="garis"></g><g class="simpulan"></g></svg></div><p class="kabar" style="min-height:1.600em"></p><pre class="kode-alat" style="min-height:6.400rem"></pre>`;
    const S = $(".simpulan", w), G = $(".garis", w);
    const ke = i => {
      const [, teks, titik, waris, kode] = B[i];
      for (const s of [...S.children]) if (!(s.dataset.n in titik)) s.remove();
      for (const [n, [x, y]] of Object.entries(titik)) {
        let s = [...S.children].find(s => s.dataset.n === n);
        if (!s) {
          s = document.createElementNS("http://www.w3.org/2000/svg", "g");
          s.dataset.n = n; s.setAttribute("class", "simpul" + (n.endsWith("*") ? " antar" : ""));
          s.innerHTML = `<rect x="-80" y="-21" width="160" height="42" rx="7"/><text y="6">${n.replace("*", "")}</text>`;
          s.style.transform = `translate(340px, ${y}px)`; s.style.opacity = 0; S.append(s); void s.getBoundingClientRect();
        }
        s.style.transform = `translate(${x}px, ${y}px)`; s.style.opacity = 1;
      }
      G.innerHTML = waris.map(([a, b]) => { const [x1, y1] = titik[a], [x2, y2] = titik[b]; return `<path class="garis-waris tarik${b.endsWith("*") ? " janji" : ""}" marker-end="url(#kepala)" d="M${x1 + (x2 - x1) * .12} ${y1 - 21}L${x2 + (x1 - x2) * .22} ${y2 + 25}"/>`; }).join("");
      sorotkan(S, 340);
      $(".kabar", w).textContent = teks;
      $(".kode-alat", w).innerHTML = kode.split("\n").map(b => `<span>${b}</span>`).join("");
    };
    pasangPilihan($(".pilih", w), ke); ke(0);
  },

  // Pertemuan 10: object asli menentukan method
  panggil(w) {
    const J = { Kucing: "Meong", Sapi: "Moo", Bebek: "Kwek", Ikan: null }, N = Object.keys(J);
    w.innerHTML = `${pilihan(N.map(n => `new ${n}()`), true)}<pre class="kode-alat" style="min-height:4.700rem"></pre>
      <div class="geser-alat"><svg class="silsilah-gambar" viewBox="0 0 680 236" role="img" aria-label="Pencarian method suara"><g class="garis">${N.map((n, i) => `<path class="garis-waris" style="opacity:.35" d="M${95 + i * 163} 139L340 76"/>`).join("")}</g>
      <g class="simpul induk" style="transform:translate(340px,50px)"><rect x="-130" y="-27" width="260" height="54" rx="7"/><text y="-3">Hewan</text><text y="18" style="font-size:14px">suara(): "..."</text></g>
      ${N.map((n, i) => `<g class="simpul" style="transform:translate(${95 + i * 163}px,166px)"><rect x="-76" y="-27" width="152" height="54" rx="7"/><text y="${J[n] ? -3 : 6}">${n}</text>${J[n] ? `<text y="18" style="font-size:14px">suara(): "${J[n]}"</text>` : ""}</g>`).join("")}</svg></div>
      <div class="baris-alat" style="margin-top:.800rem"><button type="button" class="tombol utama">Panggil h.suara()</button></div><p class="kabar" role="status"></p>`;
    let i = 0, giliran = 0;
    const s = $$(".simpul", w), garis = $$(".garis path", w), kabar = $(".kabar", w);
    const atur = (nyala, redup = true) => { s.forEach((x, k) => { x.classList.toggle("nyala", nyala.includes(k)); x.classList.toggle("redup", redup && !nyala.includes(k)); }); };
    const siap = k => { i = k; giliran++; atur([], false); garis.forEach(g => g.style.opacity = .35); sorotkan(s[0], 95 + k * 163, true); $(".kode-alat", w).innerHTML = `<span>Hewan h = new ${N[i]}();</span><span>h.suara();</span>`; kabari(kabar, `Tipe variabelnya <code>Hewan</code>, object aslinya <code>${N[i]}</code>.`); };
    pasangPilihan($(".pilih", w), siap);
    $(".tombol", w).onclick = async () => {
      const g = ++giliran; $$(".kode-alat span", w)[1].classList.add("nyala");
      atur([i + 1]); sorotkan(s[0], 95 + i * 163, true); kabari(kabar, `Java melihat object aslinya: <code>${N[i]}</code>. Apakah ada <code>suara()</code> di sini?`);
      await tunggu(1100); if (g !== giliran) return;
      if (J[N[i]]) return kabari(kabar, `Ada. Hasilnya <strong>"${J[N[i]]}"</strong>. Versi milik <code>Hewan</code> tidak dipakai.`, "ya");
      garis[i].style.opacity = 1; atur([0, i + 1]); sorotkan(s[0], (340 + 95 + i * 163) / 2, true); kabari(kabar, "Tidak ada, jadi Java naik ke induknya.");
      await tunggu(1100); if (g !== giliran) return;
      atur([0]); kabari(kabar, `Ketemu di <code>Hewan</code>. Hasilnya <strong>"..."</strong>, yaitu versi bawaan.`, "ya");
    };
    siap(0);
  },

  // Pertemuan 11: jalur try, catch, finally
  tangkap(w) {
    w.innerHTML = `<form class="baris-alat"><label>Input<input type="text" value="abc" maxlength="12" autocomplete="off"></label><button class="tombol utama">Jalankan</button></form>
      <div class="pilih mono" style="margin-top:.700rem">${["5", "0", "abc"].map(t => `<button type="button">${t}</button>`).join("")}</div>
      <div class="geser-alat"><svg class="lintasan" viewBox="0 0 960 250" role="img" aria-label="Jalur program saat berhasil dan saat gagal">
        <path class="alas" data-j="0" d="M20 70H170"/><path class="alas" data-j="1" d="M170 70H350"/><path class="alas" data-j="2" d="M350 70H690"/><path class="alas" data-j="3" d="M170 70C220 70 210 200 270 200H600C670 200 640 70 690 70"/><path class="alas" data-j="4" d="M350 70C390 70 380 140 430 140H580C640 140 630 70 690 70"/><path class="alas" data-j="5" d="M690 70H920"/>
        <circle class="sinyal" cx="170" cy="70" r="11"/><circle class="sinyal" cx="350" cy="70" r="11"/><circle class="sinyal" cx="790" cy="70" r="11"/>
        <text x="170" y="38" text-anchor="middle">parseInt</text><text x="350" y="38" text-anchor="middle">100 / angka</text><text x="790" y="38" text-anchor="middle">finally</text><text x="505" y="168" text-anchor="middle" style="font-size:14px">catch ArithmeticException</text><text x="435" y="230" text-anchor="middle" style="font-size:14px">catch NumberFormatException</text>
        ${KERETA}</svg></div><p class="kabar" role="status"></p>`;
    const form = $("form", w), isi = $("input", form), j = $$(".alas", w), sinyal = $$(".sinyal", w), kabar = $(".kabar", w), ker = $(".ker", w);
    const jalan = async () => {
      const t = isi.value, angka = /^[+-]?\d+$/.test(t) && Math.abs(+t) <= 2147483647 ? +t : null;
      const rute = angka === null ? [0, 3, 5] : angka === 0 ? [0, 1, 4, 5] : [0, 1, 2, 5];
      j.forEach(x => x.classList.remove("lewat")); sinyal.forEach(x => x.setAttribute("class", "sinyal")); kabari(kabar, `Program masuk ke <code>try</code> dengan input "${aman(t)}".`);
      await lajukan(ker, rute.map(i => j[i]), { saatLewat: async k => {
        const r = rute[k]; j[r].classList.add("lewat");
        if (r === 0) { sinyal[0].classList.add(angka === null ? "merah" : "hijau"); kabari(kabar, angka === null ? `"${aman(t)}" bukan bilangan bulat. <code>NumberFormatException</code> dilempar, sisa <code>try</code> dilewati.` : `Berhasil menjadi angka ${angka}.`, angka === null ? "tidak" : ""); await tunggu(900); }
        if (r === 1) { sinyal[1].classList.add(angka === 0 ? "merah" : "hijau"); kabari(kabar, angka === 0 ? "Membagi dengan nol. <code>ArithmeticException</code> dilempar." : `100 / ${angka} = ${Math.trunc(100 / angka)}. Hasilnya dicetak.`, angka === 0 ? "tidak" : ""); await tunggu(900); }
        if (r === 3 || r === 4) { kabari(kabar, `Ditangani di <code>catch</code>. Pesannya: "${r === 3 ? "Bukan angka" : "Tidak bisa dibagi nol"}".`); await tunggu(700); }
      } });
      sinyal[2].classList.add("hijau"); kabari(kabar, "<code>finally</code> dijalankan, lalu program berlanjut seperti biasa.", "ya");
    };
    form.onsubmit = e => { e.preventDefault(); jalan(); };
    $$(".pilih button", w).forEach(b => b.onclick = () => { isi.value = b.textContent; jalan(); });
    saatTerlihat(w, jalan);
  },

  // Pertemuan 12: empat wadah
  koleksi(w) {
    // Urutan HashSet dihitung dengan cara yang sama seperti Java agar hasilnya sesuai dengan program asli.
    const hash = s => { let h = 0; for (const c of s) h = (Math.imul(31, h) + c.charCodeAt(0)) | 0; return (h ^ (h >>> 16)) & 15; };
    const W = [["ArrayList", "Menerima semuanya, sesuai urutan masuk"], ["HashSet", "Menolak yang sama, urutannya tidak dijamin"], ["TreeSet", "Menolak yang sama, selalu terurut"], ["ArrayDeque", "Antrean: yang depan keluar lebih dulu"]];
    w.innerHTML = `<form class="baris-alat"><label>Nama<input type="text" maxlength="12" value="Rina" autocomplete="off"></label><button class="tombol utama">Tambah</button><button type="button" class="tombol poll">Layani antrean: poll()</button><button type="button" class="tombol kosongkan">Kosongkan</button></form><p class="kabar" role="status" style="min-height:3em"></p>
      <div class="wadah">${W.map(([n, t]) => `<div><h4>${n}</h4><small>${t}</small><ul></ul></div>`).join("")}</div>`;
    const form = $("form", w), isi = $("input", form), kotak = $$(".wadah > div", w), kabar = $(".kabar", w), stok = ["Siti", "Ilham", "Andi", "Rina", "Dewi"];
    let list = [], set = [], tree = [], deque = [], giliran = 0;
    const tampil = (baru = null) => [list, [...set].sort((a, b) => hash(a) - hash(b)), tree, deque].forEach((d, k) => { let tanda = d.lastIndexOf(baru); $("ul", kotak[k]).innerHTML = d.map((x, i) => `<li class="${i === tanda && !kotak[k].matches(".tolak") ? "masuk" : ""}">${aman(x)}</li>`).join(""); });
    const tambah = n => {
      kotak.forEach(k => k.classList.remove("tolak", "goyang"));
      if (list.length >= 10) return kabari(kabar, "Sudah cukup banyak. Kosongkan dulu untuk mencoba lagi.");
      const ada = set.includes(n);
      list.push(n); deque.push(n);
      if (ada) [1, 2].forEach(k => { kotak[k].classList.add("tolak"); goyang(kotak[k]); }); else { set.push(n); tree = [...set].sort((a, b) => a < b ? -1 : a > b ? 1 : 0); }
      tampil(n);
      kabari(kabar, ada ? `"${aman(n)}" sudah ada. Kedua set menolaknya, sedangkan list dan antrean tetap menerima.` : `"${aman(n)}" masuk ke semua wadah. Bandingkan letaknya.`);
    };
    form.onsubmit = e => { e.preventDefault(); const n = isi.value.trim(); if (!n) return goyang(form); tambah(n); isi.value = stok[giliran++ % stok.length]; isi.select(); };
    $(".poll", w).onclick = () => { if (!deque.length) return kabari(kabar, "Antreannya kosong, jadi <code>poll()</code> mengembalikan <code>null</code>."); const k = $("li", kotak[3]), n = deque.shift(); k.classList.add("keluar"); kabari(kabar, `"${aman(n)}" datang paling awal, jadi dilayani lebih dulu. Wadah lain tidak berubah.`); setTimeout(() => { kotak.forEach(x => x.classList.remove("tolak")); tampil(); }, TENANG.matches ? 0 : 340); };
    $(".kosongkan", w).onclick = () => { list = []; set = []; tree = []; deque = []; giliran = 0; kotak.forEach(k => k.classList.remove("tolak")); tampil(); kabari(kabar, "Semua wadah kosong."); };
    ["Siti", "Ilham", "Andi"].forEach(tambah); giliran = 3; kotak.forEach(k => $$("li", k).forEach(l => l.classList.remove("masuk")));
    kabari(kabar, "Tiga nama sudah dimasukkan dengan urutan Siti, Ilham, Andi. Tambahkan nama lain, atau nama yang sama.");
  },

  // Pertemuan 13: program yang menunggu klik
  jendela(w) {
    const K = ["JTextField nama = new JTextField(15);", "JButton simpan = new JButton(\"Simpan\");", "", "simpan.addActionListener(event -> {", "    String isi = nama.getText();", "    JOptionPane.showMessageDialog(", "        jendela, \"Halo, \" + isi);", "});", "", "jendela.setVisible(true);"];
    w.innerHTML = `<div class="layar-gui"><pre class="kode-alat">${K.map(k => `<span>${aman(k) || " "}</span>`).join("")}</pre>
      <div class="jendela"><header><span>Data nasabah</span><span aria-hidden="true">✕</span></header><div><label>Nama: <input type="text" value="Ilham" maxlength="18" autocomplete="off"></label><button type="button" class="simpan">Simpan</button></div></div></div><p class="kabar" role="status"></p>`;
    const b = $$(".kode-alat span", w), kabar = $(".kabar", w), jendela = $(".jendela", w), nyala = (...n) => b.forEach((x, i) => x.classList.toggle("nyala", n.includes(i)));
    const menunggu = () => { nyala(); kabari(kabar, "Jendela sudah tampil. Program sedang menunggu, tidak ada baris yang berjalan."); };
    let sibuk = false;
    $(".simpan", w).onclick = async () => {
      if (sibuk) return; sibuk = true;
      nyala(3); kabari(kabar, "Tombol diklik. Java membuat <code>event</code> dan mencari kode yang tadi dititipkan."); await tunggu(1100);
      nyala(4); const isi = $("input", jendela).value.trim(); kabari(kabar, `Isi kolom dibaca: "${aman(isi)}".`); await tunggu(1000);
      nyala(5, 6); kabari(kabar, "Dialog ditampilkan. Program berhenti di sini sampai tombol OK ditekan.");
      const d = buat(`<div class="dialog" role="dialog" aria-label="Pesan"><p>Halo, ${aman(isi)}</p><button type="button">OK</button></div>`);
      jendela.append(d); $("button", d).focus({ preventScroll: true });
      $("button", d).onclick = () => { d.remove(); sibuk = false; menunggu(); $(".simpan", w).focus({ preventScroll: true }); };
    };
    menunggu();
  },

  // Pertemuan 14: layout pane
  tataletak(w) {
    const P = {
      VBox: ["display:flex;flex-direction:column", "Dari atas ke bawah.", "VBox root = new VBox(10, satu, dua, tiga, empat, lima);"],
      HBox: ["display:flex;align-items:flex-start", "Dari kiri ke kanan. Kalau jendelanya sempit, isinya bisa terpotong.", "HBox root = new HBox(10, satu, dua, tiga, empat, lima);"],
      FlowPane: ["display:flex;flex-wrap:wrap;align-content:flex-start", "Ke samping, lalu pindah baris kalau penuh. Coba sempitkan jendelanya.", "FlowPane root = new FlowPane(10, 10, satu, dua, tiga, empat, lima);"],
      GridPane: ["display:grid;grid-template-columns:repeat(3,max-content);align-content:start", "Berdasarkan nomor kolom dan baris.", "root.add(satu, 0, 0);  // kolom 0, baris 0\nroot.add(empat, 0, 1); // kolom 0, baris 1"],
      BorderPane: ["display:grid;grid-template:auto 1fr auto / auto 1fr auto", "Lima daerah. Bagian tengah mengambil semua sisa tempat.", "root.setTop(satu);\nroot.setLeft(dua);\nroot.setCenter(tiga);\nroot.setRight(empat);\nroot.setBottom(lima);"],
      StackPane: ["display:grid;place-items:center", "Ditumpuk di tempat yang sama, yang terakhir paling atas.", "StackPane root = new StackPane(satu, dua, tiga, empat, lima);"],
    }, N = Object.keys(P), warna = ["#ffc629", "#8fd0ec", "#b5dc86", "#ffab8f", "#d5b3f0"];
    w.innerHTML = `${pilihan(N, true)}<label style="display:flex;gap:.800rem;align-items:center;margin-top:1rem;font-weight:600">Lebar jendela <input type="range" min="45" max="100" value="100" style="flex:1;max-width:320px"></label>
      <div class="pentas"><header></header><div>${["satu", "dua", "tiga", "empat", "lima"].map((t, i) => `<div class="petak" style="background:${warna[i]}">${t}</div>`).join("")}</div></div><p class="kabar" style="min-height:1.700em"></p><pre class="kode-alat" style="min-height:9.400rem"></pre>`;
    const pentas = $(".pentas > div", w), petak = $$(".petak", w), BATAS = ["1/1/2/4", "2/1/3/2", "2/2/3/3", "2/3/3/4", "3/1/4/4"];
    const ke = i => {
      const n = N[i], lama = petak.map(p => p.getBoundingClientRect());
      pentas.style.cssText = P[n][0];
      petak.forEach((p, k) => { p.style.gridArea = n === "BorderPane" ? BATAS[k] : n === "StackPane" ? "1/1" : ""; p.style.width = n === "StackPane" ? `${86 - k * 17}%` : ""; p.style.height = n === "StackPane" ? `${94 - k * 19}%` : ""; p.style.placeItems = n === "StackPane" ? "start center" : ""; p.style.flex = n === "HBox" ? "none" : ""; p.style.alignSelf = n === "VBox" ? "flex-start" : ""; });
      if (!TENANG.matches) petak.forEach((p, k) => { const b = p.getBoundingClientRect(), a = lama[k]; if (a.width) p.animate([{ transform: `translate(${a.left - b.left}px, ${a.top - b.top}px)` }, { transform: "none" }], { duration: 520, delay: k * 35, fill: "backwards", easing: "cubic-bezier(.3,1.300,.5,1)" }); });
      $(".pentas header", w).textContent = n; $(".kabar", w).textContent = P[n][1]; $(".kode-alat", w).innerHTML = P[n][2].split("\n").map(b => `<span>${aman(b)}</span>`).join("");
    };
    pasangPilihan($(".pilih", w), ke);
    $("input", w).oninput = e => $(".pentas", w).style.width = e.target.value + "%";
    ke(0);
  },

  // Pertemuan 14: CSS JavaFX
  gayacss(w) {
    const warna = ["#1f7a4d", "#173f8a", "#b5331a", "#7a3a9b", "#12263c"];
    w.innerHTML = `<div class="contoh-css"><div class="atur"><div class="warna" role="group" aria-label="Warna tombol">${warna.map((c, i) => `<button type="button" aria-pressed="${!i}" aria-label="${c}" style="background:${c}"></button>`).join("")}</div>
      <label>Sudut<input type="range" name="sudut" min="0" max="30" value="6"></label><label>Jarak dalam<input type="range" name="jarak" min="4" max="30" value="12"></label><label>Ukuran huruf<input type="range" name="huruf" min="12" max="32" value="18"></label></div>
      <div><div class="pajangan"><span>Simpan setoran</span></div><pre class="kode-alat"></pre></div></div>`;
    let c = warna[0]; const v = n => +$(`[name=${n}]`, w).value;
    const atur = () => {
      const s = $(".pajangan span", w).style; s.background = c; s.borderRadius = v("sudut") + "px"; s.padding = `${v("jarak")}px ${v("jarak") * 2}px`; s.fontSize = v("huruf") + "px";
      $(".kode-alat", w).innerHTML = [".button {", `    -fx-background-color: ${c};`, `    -fx-background-radius: ${v("sudut")};`, `    -fx-padding: ${v("jarak")} ${v("jarak") * 2};`, `    -fx-font-size: ${v("huruf")}px;`, "    -fx-text-fill: white;", "}"].map(b => `<span>${b}</span>`).join("");
    };
    pasangPilihan($(".warna", w), i => { c = warna[i]; atur(); });
    $$("input", w).forEach(x => x.oninput = atur); atur();
  },
};

/** Animasi pembuka baru dimulai ketika alatnya terlihat oleh pembaca. */
function saatTerlihat(w, kerjakan) {
  const lihat = new IntersectionObserver(([x]) => { if (x.isIntersecting) { lihat.disconnect(); kerjakan(); } }, { threshold: .5 });
  lihat.observe(w);
}

for (const a of $$(".alat")) ALAT[a.dataset.alat]?.($(".isi-alat", a));
