// Halaman depan: peta, kereta, kartu cap, dan perbandingan EcoCycle.
"use strict";

const rel = $("#rel"), relLewat = $("#rel-lewat"), kereta = $("#kereta"), papan = $("#papan-kota");
const PANJANG = rel.getTotalLength();
const punyaCap = Kemajuan.baca(), tujuan = Kemajuan.kini(), kini = tujuan || RUTE.at(-1);

// Jarak setiap kota di sepanjang rel, dicari dari titik rel yang paling dekat.
const jarak = {};
{
  const titik = Array.from({ length: 1201 }, (_, i) => rel.getPointAtLength(PANJANG * i / 1200));
  let mulai = 0;
  for (const k of $$(".kota")) {
    const { e: x, f: y } = k.transform.baseVal.consolidate().matrix;
    let dekat = mulai, d = Infinity;
    for (let i = mulai; i < titik.length; i++) {
      const j = Math.hypot(titik[i].x - x, titik[i].y - y);
      if (j < d - .01) { d = j; dekat = i; }
      if (d < 3 && j > 60) break;
    }
    mulai = dekat;
    jarak[k.dataset.no] = PANJANG * dekat / 1200;
  }
}

// Kereta dilihat dari atas, jadi tidak pernah terbalik saat rel berbelok.
const GERBONG = 3;
kereta.innerHTML = Array.from({ length: GERBONG }, (_, i) => i === 0
  ? '<g><path class="lampu" d="M16 0L60 -16V16Z"/><path class="gerbong loko" d="M-16 -8H7Q18 -7 18 0T7 8H-16Z"/><path class="atap" d="M5 -5q6 1 6 5t-6 5z"/></g>'
  : '<g><rect class="gerbong" x="-16" y="-8" width="32" height="16" rx="3"/><rect class="atap" x="-11" y="-2" width="22" height="4" rx="1"/></g>').join("");

function letakkanKereta(s) {
  [...kereta.children].forEach((g, i) => {
    const di = Math.max(0, s - i * 36), a = rel.getPointAtLength(Math.max(0, di - 2)), b = rel.getPointAtLength(Math.min(PANJANG, di + 2)), p = rel.getPointAtLength(di);
    g.setAttribute("transform", `translate(${p.x} ${p.y}) rotate(${Math.atan2(b.y - a.y, b.x - a.x) * 180 / Math.PI})`);
    g.style.opacity = s - i * 36 < -8 ? 0 : 1;
  });
  relLewat.style.strokeDasharray = `${s} ${PANJANG}`;
}

/** Menjalankan kereta. Di layar kecil petanya ikut bergeser supaya kereta tetap terlihat. */
const laut = $(".laut");
let petaDigeser = false;
laut.addEventListener("pointerdown", () => petaDigeser = true);
function ikutiKereta(s) {
  if (petaDigeser || laut.scrollWidth <= laut.clientWidth) return;
  const skala = $("#peta").clientWidth / 1600;
  laut.scrollLeft = rel.getPointAtLength(s).x * skala - laut.clientWidth * .45;
}
function jalankan(dari, ke, lama, tiap = () => {}) {
  const sampai = s => { letakkanKereta(s); ikutiKereta(s); tiap(s); };
  if (TENANG.matches || document.hidden) { sampai(ke); return Promise.resolve(); }
  return new Promise(selesai => {
    const awal = performance.now();
    (function gambar(t) {
      const p = Math.min(1, Math.max(0, (t - awal) / lama)), halus = p < .12 ? p * p / .2112 : p > .88 ? 1 - (1 - p) ** 2 / .2112 : (p - .06) / .88;
      sampai(dari + (ke - dari) * halus);
      p < 1 ? requestAnimationFrame(gambar) : selesai();
    })(awal);
  });
}

function isiPapan(no) {
  const k = RUTE[no - 1], status = punyaCap.has(no) ? "capnya sudah kamu dapat" : tujuan && no === tujuan.no ? "pemberhentian berikutnya" : "belum dikunjungi";
  if (papan.dataset.no === String(no)) return;
  papan.dataset.no = no;
  papan.href = k.url;
  papan.innerHTML = `<span class="papan-ket">Pertemuan ${no}, ${status}</span><strong>${k.kota}</strong><span class="papan-judul">${aman(k.judul)}</span>`;
  papan.classList.remove("ganti");
  void papan.offsetWidth;
  papan.classList.add("ganti");
}

// Kemajuan ditampilkan di peta, jadwal, dan kartu cap.
for (const el of $$("[data-no]")) {
  const no = +el.dataset.no;
  el.classList.toggle("selesai", punyaCap.has(no));
  el.classList.toggle("kini", no === tujuan?.no);
}
for (const li of $$(".jadwal li")) {
  const k = RUTE[li.dataset.no - 1];
  if (punyaCap.has(k.no)) $(".cap-kecil", li).innerHTML = gambarCap(k.kota, k.no).replaceAll("ling", "kecil");
}
$(".kartu-cap").innerHTML = RUTE.map(k => `<li><a href="${k.url}" ${punyaCap.has(k.no) ? "" : 'class="kosong"'}>${punyaCap.has(k.no) ? gambarCap(k.kota, k.no) : `<span>${k.kota}</span>`}</a></li>`).join("");

if (punyaCap.size) {
  const berangkat = $("#berangkat");
  if (tujuan) {
    berangkat.textContent = `Lanjut ke ${tujuan.kota}`;
    berangkat.href = tujuan.url;
    $("#status-cap").textContent = `${punyaCap.size} dari 14 cap terkumpul. Berikutnya ${tujuan.kota}.`;
  } else {
    berangkat.textContent = "Lihat EcoCycle";
    berangkat.href = "#ecocycle";
    $("#status-cap").textContent = "Semua cap terkumpul. Kamu sudah sampai di ujung timur Jawa!";
  }
  $("#ulangi").hidden = false;
}
$("#ulangi").addEventListener("click", () => {
  if (confirm("Hapus semua cap dan mulai lagi dari Merak?")) { Kemajuan.hapus(); location.reload(); }
});

for (const k of $$(".kota")) {
  for (const e of ["pointerenter", "focus"]) k.addEventListener(e, () => isiPapan(+k.dataset.no));
}
isiPapan(kini.no);

// Pembukaan. Pengunjung baru melihat kereta menempuh seluruh rute sambil papan menyebut kota yang dilewati.
// Pembaca yang kembali langsung diantar dari Merak ke kota tujuannya.
let papanDipegang = false;
papan.addEventListener("pointerenter", () => papanDipegang = true);
for (const k of $$(".kota")) k.addEventListener("pointerenter", () => papanDipegang = true);

(async () => {
  const peta = $("#peta"), baru = !punyaCap.size, akhir = jarak[kini.no];
  letakkanKereta(0);
  if (TENANG.matches || document.hidden) return jalankan(0, akhir, 0);
  if (!baru) return jalankan(0, akhir, 900 + 300 * kini.no);

  peta.classList.add("siap-main");
  $("#rel-bawah").style.strokeDasharray = `0 ${PANJANG}`;
  rel.style.opacity = 0;
  const kota = $$(".kota");
  await tunggu(350);
  await jalankan(0, PANJANG, 7200, s => {
    // Rel dipasang sedikit di depan kereta.
    $("#rel-bawah").style.strokeDasharray = `${Math.min(PANJANG, s + 70)} ${PANJANG}`;
    for (const k of kota) if (!k.classList.contains("muncul") && jarak[k.dataset.no] <= s + 45) {
      k.classList.add("muncul");
      if (!papanDipegang) isiPapan(+k.dataset.no);
    }
  });
  await tunggu(700);
  kereta.style.transition = "opacity .4s";
  kereta.style.opacity = 0;
  rel.style.opacity = "";
  const awal = performance.now();
  await new Promise(r => (function gulung(t) {
    const p = Math.min(1, Math.max(0, (t - awal) / 900)), s = PANJANG * (1 - p * p * (3 - 2 * p));
    relLewat.style.strokeDasharray = `${s} ${PANJANG}`;
    ikutiKereta(s);
    p < 1 ? requestAnimationFrame(gulung) : r();
  })(awal));
  letakkanKereta(akhir);
  kereta.style.opacity = 1;
  if (!papanDipegang) isiPapan(kini.no);
})();

// Perbandingan EcoCycle
const geser = $(".banding input");
geser.addEventListener("input", () => $(".banding").style.setProperty("--potong", geser.value + "%"));
