// Halaman materi: kuis, cap kota, penanda baca, dan penjelajah kode.
"use strict";

// ---------- Kuis ----------
const soal = $$(".soal"), selesai = new Set();
const kotaIni = RUTE[NO - 1];

function jelaskan(tempat, teks, benar) {
  $(".jelas", tempat)?.remove();
  tempat.append(buat(`<p class="jelas ${benar ? "ya" : "tidak"}" role="status">${teks}</p>`));
}

function tuntas(s) {
  s.classList.add("terkunci");
  selesai.add(s);
  if (selesai.size === soal.length) sampai(true);
}

for (const s of soal.filter(s => !s.matches(".susun"))) {
  for (const b of $$(".pilihan button", s)) b.addEventListener("click", () => {
    const benar = b.dataset.benar === "true";
    b.classList.add(benar ? "benar" : "salah");
    b.disabled = true;
    jelaskan(s, b.dataset.jelas, benar);
    if (benar) { $$("button", s).forEach(x => x.disabled = true); tuntas(s); }
  });
}

for (const s of soal.filter(s => s.matches(".susun"))) {
  const daftar = $(".kartu-baris", s);
  const geser = (li, arah) => {
    const t = arah < 0 ? li.previousElementSibling : li.nextElementSibling;
    if (!t) return;
    const a = li.getBoundingClientRect().top, b = t.getBoundingClientRect().top;
    arah < 0 ? t.before(li) : t.after(li);
    const gerak = { duration: TENANG.matches ? 0 : 220, easing: "ease-out" };
    li.animate([{ transform: `translateY(${a - li.getBoundingClientRect().top}px)` }, { transform: "none" }], gerak);
    t.animate([{ transform: `translateY(${b - t.getBoundingClientRect().top}px)` }, { transform: "none" }], gerak);
    bersih();
  };
  const bersih = () => $$("li", daftar).forEach(x => x.classList.remove("pas", "belum"));
  for (const li of $$("li", daftar)) {
    const naik = buat('<button type="button" aria-label="Naikkan baris">↑</button>'), turun = buat('<button type="button" aria-label="Turunkan baris">↓</button>');
    li.append(naik, turun);
    naik.onclick = () => { geser(li, -1); naik.focus(); };
    turun.onclick = () => { geser(li, 1); turun.focus(); };
    li.addEventListener("pointerdown", e => {
      // Di layar sentuh, usapan jari dipakai untuk menggulung halaman. Barisnya dipindah dengan tombol panah.
      if (e.pointerType === "touch" || e.target.closest("button") || s.matches(".terkunci") || e.button) return;
      li.setPointerCapture(e.pointerId);
      li.classList.add("angkat");
      let y0 = e.clientY;
      const ikut = m => {
        li.style.transform = `translateY(${m.clientY - y0}px)`;
        for (const [t, arah] of [[li.previousElementSibling, -1], [li.nextElementSibling, 1]]) {
          if (!t) continue;
          const k = t.getBoundingClientRect(), tengah = k.top + k.height / 2;
          if (arah < 0 ? m.clientY < tengah : m.clientY > tengah) {
            const dulu = li.offsetTop;
            arah < 0 ? t.before(li) : t.after(li);
            y0 += li.offsetTop - dulu;
            li.style.transform = `translateY(${m.clientY - y0}px)`;
            bersih();
            break;
          }
        }
      };
      const lepas = () => { li.removeEventListener("pointermove", ikut); li.classList.remove("angkat"); li.style.transform = ""; };
      li.addEventListener("pointermove", ikut);
      li.addEventListener("pointerup", lepas, { once: true });
      li.addEventListener("pointercancel", lepas, { once: true });
    });
  }
  const periksa = buat('<button type="button" class="tombol">Periksa urutan</button>');
  s.append(periksa);
  periksa.onclick = () => {
    const ada = $$("li", daftar), kunci = [...ada].sort((a, b) => a.dataset.urut - b.dataset.urut);
    // Baris yang tulisannya sama, misalnya dua kurung tutup, boleh bertukar tempat.
    const pas = ada.map((li, i) => li.dataset.teks === kunci[i].dataset.teks);
    ada.forEach((li, i) => { li.classList.toggle("pas", pas[i]); li.classList.toggle("belum", !pas[i]); });
    if (pas.every(Boolean)) { periksa.remove(); jelaskan(s, s.dataset.jelas, true); tuntas(s); }
    else jelaskan(s, `${pas.filter(Boolean).length} dari ${ada.length} baris sudah di tempatnya. Pindahkan baris yang bertanda merah.`, false);
  };
}

// ---------- Tiba di kota ----------
const tiba = $("#tiba");
function sampai(baru) {
  Kemajuan.tambah(NO);
  tiba.classList.add("sudah");
  const tempat = $(".tempat-cap");
  tempat.innerHTML = gambarCap(kotaIni.kota, NO);
  const jumlah = Kemajuan.baca().size;
  $(".kata-tiba").innerHTML = `<h2>Cap ${kotaIni.kota} sudah kamu dapat</h2><p>${jumlah} dari 14 cap terkumpul. ${jumlah === 14 ? "Kamu sudah sampai di ujung timur Jawa!" : "Lihat semuanya di <a href=\"index.html#cap\">kartu cap</a>."}</p>`;
  if (!baru) return;
  tempat.classList.add("baru");
  tiba.scrollIntoView({ block: "center", behavior: TENANG.matches ? "auto" : "smooth" });
}
if (Kemajuan.baca().has(NO)) sampai(false);

// ---------- Kereta kecil mengikuti bacaan ----------
const jalur = $(".rel-baca"), tautan = new Map($$(".daftar-isi a").map(a => [a.hash.slice(1), a])), bagian = [...tautan.keys()].map(id => document.getElementById(id));
let siap = false;
function ikuti() {
  siap = false;
  const akhir = tiba.offsetTop + tiba.offsetHeight - innerHeight;
  jalur.style.setProperty("--baca", Math.min(1, Math.max(0, scrollY / Math.max(1, akhir))));
  let kini = null;
  for (const b of bagian) if (b.getBoundingClientRect().top < 160) kini = b;
  for (const [id, a] of tautan) a.classList.toggle("aktif", kini?.id === id);
}
addEventListener("scroll", () => { if (!siap) { siap = true; requestAnimationFrame(ikuti); } }, { passive: true });
addEventListener("resize", ikuti);
ikuti();

// ---------- Kode lengkap ----------
// Filenya cukup besar, jadi baru diambil saat pembaca mendekati bagian ini.
const penjelajah = $(".penjelajah");
new IntersectionObserver(([x], o) => {
  if (!x.isIntersecting) return;
  o.disconnect();
  const s = document.createElement("script");
  s.src = penjelajah.dataset.kode;
  s.onload = tampilkanKode;
  document.head.append(s);
}, { rootMargin: "600px" }).observe(penjelajah);

function tampilkanKode() {
  const kelompok = Map.groupBy(KODE, k => k.p.includes("/") ? k.p.slice(0, k.p.lastIndexOf("/")) : "");
  let no = 0;
  penjelajah.innerHTML = `<div class="pemilih"><select aria-label="Pilih file">${[...kelompok].map(([f, isi]) => `<optgroup label="${aman(f || "pertemuan")}">${isi.map(k => `<option value="${no++}">${aman(k.p.split("/").pop())}${k.j ? " (bisa dijalankan)" : ""}</option>`).join("")}</optgroup>`).join("")}</select><a href="#">Buka di GitHub</a></div><div class="isi-file"></div>`;
  const pilih = $("select", penjelajah), urut = [...kelompok.values()].flat();
  const buka = () => {
    const k = urut[pilih.value];
    $("a", penjelajah).href = k.u;
    const isi = $(".isi-file", penjelajah);
    isi.innerHTML = `<pre class="kode" data-salin tabindex="0"><code>${k.k}</code></pre>${k.j ? `<div class="cara">Jalankan dari folder utama repo:<pre class="kode" data-salin><code>${aman(k.j)}</code></pre></div>` : ""}`;
    pasangSalin(isi);
  };
  pilih.onchange = buka;
  pilih.value = Math.max(0, urut.findIndex(k => k.j));
  buka();
}
