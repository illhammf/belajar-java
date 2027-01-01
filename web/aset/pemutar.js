// Pemutar kode: memainkan rekaman program Java baris demi baris.
// Rekamannya dibuat oleh web/alat/Perekam.java dari program di web/demo.
"use strict";

const IKON = {
  putar: '<svg viewBox="0 0 24 24"><path d="M7 4.500v15l12.500-7.500z"/></svg>', jeda: '<svg viewBox="0 0 24 24"><path d="M6 4.500h4.200v15H6zM13.800 4.500H18v15h-4.200z"/></svg>',
  maju: '<svg viewBox="0 0 24 24"><path d="M5 5v14l10-7zM16 5h3v14h-3z"/></svg>', mundur: '<svg viewBox="0 0 24 24"><path d="M19 5v14L9 12zM5 5h3v14H5z"/></svg>',
};
const NO = +(document.body.dataset.no || 0);

class Pemutar {
  constructor(wadah) {
    this.wadah = wadah;
    this.data = (window.REKAMAN || {})[wadah.dataset.demo];
    if (!this.data) return;
    this.i = 0;
    const L = this.data.langkah;
    this.adaHeap = L.some(l => Object.keys(l.h).length);
    this.banyakBingkai = L.some(l => l.f.length > 1);
    $("noscript", wadah)?.remove();
    wadah.append(buat(`<div>
      <div class="cerita" aria-live="polite"><b></b><p></p></div>
      <div class="badan">
        <div class="papan-kode" tabindex="0" aria-label="Kode program"><div class="gulung"><div class="sorot"></div><ol>${this.data.kode.map(b => `<li>${b || " "}</li>`).join("")}</ol></div></div>
        <div class="memori ${this.adaHeap ? "berdua" : ""} ${this.banyakBingkai ? "" : "sendiri"}">
          <div><h4>${NO >= 7 || this.banyakBingkai ? (NO >= 4 ? "Stack" : "Method yang berjalan") : "Variabel"}</h4><div class="tumpuk"></div></div>
          ${this.adaHeap ? `<div><h4>${NO >= 7 ? "Heap" : "Object"}</h4><div class="timbunan"></div></div>` : ""}
          <svg class="panah" aria-hidden="true"></svg>
        </div>
        <div class="layar"><h4>Layar</h4><pre></pre></div>
      </div>
      <div class="kendali">
        <button type="button" class="putar"></button>
        <button type="button" class="mundur" aria-label="Mundur satu langkah">${IKON.mundur}</button>
        <button type="button" class="maju" aria-label="Maju satu langkah">${IKON.maju}</button>
        <input type="range" min="0" max="${L.length - 1}" value="0" aria-label="Pilih langkah">
        <select aria-label="Kecepatan"><option value=".6">Pelan</option><option value="1" selected>Normal</option><option value="1.8">Cepat</option></select>
      </div></div>`));
    this.el = { cerita: $(".cerita", wadah), kode: $(".papan-kode", wadah), sorot: $(".sorot", wadah), memori: $(".memori", wadah), tumpuk: $(".tumpuk", wadah), timbunan: $(".timbunan", wadah), panah: $(".panah", wadah), layar: $(".layar", wadah), geser: $(".kendali input", wadah), putar: $(".putar", wadah) };
    this.el.putar.onclick = () => this.jalan ? this.jeda() : this.putar();
    $(".maju", wadah).onclick = () => { this.jeda(); this.ke(this.i + 1); };
    $(".mundur", wadah).onclick = () => { this.jeda(); this.ke(this.i - 1); };
    this.el.geser.oninput = () => { this.jeda(); this.ke(+this.el.geser.value); };
    wadah.addEventListener("keydown", e => {
      if (e.target.matches("input, select")) return;
      if (e.key === "ArrowRight") { e.preventDefault(); this.jeda(); this.ke(this.i + 1); }
      if (e.key === "ArrowLeft") { e.preventDefault(); this.jeda(); this.ke(this.i - 1); }
    });
    this.tombolPutar();
    this.ukur();
    let lebar = wadah.clientWidth, nanti;
    new ResizeObserver(() => {
      if (wadah.clientWidth === lebar) return;
      lebar = wadah.clientWidth;
      clearTimeout(nanti);
      nanti = setTimeout(() => this.ukur(), 150);
    }).observe(wadah);
    if ("otomatis" in wadah.dataset && !TENANG.matches) {
      const lihat = new IntersectionObserver(([x]) => { if (x.isIntersecting) { lihat.disconnect(); if (!this.disentuh) this.putar(); } }, { threshold: .6 });
      lihat.observe(wadah);
    }
  }

  /** Mencoba semua langkah dulu agar tinggi kotaknya tetap dan halaman tidak melompat-lompat. */
  ukur() {
    const { cerita, memori, layar, kode } = this.el, kini = this.i, tinggi = [0, 0, 0];
    for (const x of [cerita, memori, layar]) x.style.minHeight = "";
    kode.style.height = "0";
    for (let i = 0; i < this.data.langkah.length; i++) {
      this.tampil(i, false);
      [cerita, memori, layar].forEach((x, k) => tinggi[k] = Math.max(tinggi[k], x.offsetHeight));
    }
    [cerita, memori, layar].forEach((x, k) => x.style.minHeight = tinggi[k] + "px");
    // Kode yang panjang dibatasi supaya penjelasan, kode, dan tombolnya terlihat sekaligus. Gulungannya mengikuti baris yang berjalan.
    const sempit = innerWidth <= 760, batas = sempit ? Math.max(230, innerHeight * .38) : Math.max(330, innerHeight - 270, tinggi[1] + tinggi[2]);
    kode.style.height = Math.max(sempit ? 0 : tinggi[1] + tinggi[2], Math.min(batas, $(".gulung", kode).offsetHeight + 32)) + "px";
    this.tampil(kini, false);
  }

  ke(i) {
    i = Math.max(0, Math.min(this.data.langkah.length - 1, i));
    if (i === this.i) return;
    this.i = i;
    this.disentuh = true;
    this.tampil(i, true);
  }

  putar() {
    if (this.i === this.data.langkah.length - 1) { this.i = 0; this.tampil(0, true); }
    this.jalan = true;
    this.tombolPutar();
    const lanjut = () => {
      const teks = this.el.cerita.textContent.length, cepat = +$("select", this.wadah).value;
      this.jam = setTimeout(() => {
        if (this.i >= this.data.langkah.length - 1) return this.jeda();
        this.ke(this.i + 1);
        lanjut();
      }, Math.max(1500, 700 + teks * 38) / cepat);
    };
    lanjut();
  }

  jeda() { clearTimeout(this.jam); this.jalan = false; this.tombolPutar(); }

  tombolPutar() {
    const habis = this.i === this.data.langkah.length - 1;
    this.el.putar.innerHTML = this.jalan ? IKON.jeda + "Jeda" : IKON.putar + (habis ? "Ulangi" : "Putar");
  }

  tampil(i, gerak) {
    const L = this.data.langkah, l = L[i], sebelum = L[i - 1], E = this.el;
    gerak = gerak && !TENANG.matches;
    E.geser.value = i;
    $("b", E.cerita).textContent = `${i + 1}/${L.length}`;
    $("p", E.cerita).innerHTML = l.t;
    E.cerita.classList.toggle("baru", false);
    if (gerak) { void E.cerita.offsetWidth; E.cerita.classList.add("baru"); }

    // Baris yang sedang dijalankan, serta baris pemanggil yang masih menunggu.
    const baris = $$("li", E.kode), tunggu = new Set(l.f.slice(0, -1).map(f => f.b));
    baris.forEach((li, n) => { li.classList.toggle("kini", n + 1 === l.b); li.classList.toggle("menunggu", tunggu.has(n + 1) && n + 1 !== l.b); });
    E.sorot.style.transition = gerak ? "" : "none";
    E.sorot.style.transform = `translateY(${baris[l.b - 1].offsetTop}px)`;
    this.ikuti(baris[l.b - 1], gerak);

    const lamaPosisi = gerak ? this.posisi() : null;
    this.gambarStack(l, sebelum, gerak);
    if (E.timbunan) this.gambarHeap(i, gerak);
    this.gambarPanah(gerak && sebelum ? this.daftarRef(sebelum) : null);
    if (gerak) this.pindahkan(lamaPosisi);

    const lama = sebelum && l.o.startsWith(sebelum.o) ? sebelum.o : "";
    $("pre", E.layar).innerHTML = aman(lama) + (l.o.length > lama.length ? (gerak ? `<mark>${aman(l.o.slice(lama.length))}</mark>` : aman(l.o.slice(lama.length))) : "");
    if (!this.jalan) this.tombolPutar();
    $(".mundur", this.wadah).disabled = i === 0;
    $(".maju", this.wadah).disabled = i === L.length - 1;
  }

  /** Menggulung papan kode ke baris yang berjalan. Baris yang terlalu panjang digeser sebanyak jarak tepi kirinya. */
  ikuti(li, gerak) {
    const k = this.el.kode, atas = li.offsetTop, tinggi = li.offsetHeight, r = document.createRange();
    r.selectNodeContents(li);
    const huruf = r.getBoundingClientRect().width / Math.max(1, li.textContent.length), spasi = li.textContent.search(/\S|$/) * huruf;
    const lebih = 48 + r.getBoundingClientRect().width + 16 - k.clientWidth;
    let y = k.scrollTop;
    if (atas < y + tinggi * 2 || atas > y + k.clientHeight - tinggi * 4) y = atas - k.clientHeight / 2 + tinggi;
    k.scrollTo({ top: y, left: Math.max(0, Math.min(lebih, spasi)), behavior: gerak ? "smooth" : "auto" });
  }

  nilai([nama, isi, jenis], lama) {
    const berubah = lama !== undefined && lama !== isi ? " berubah" : "";
    if (typeof isi === "number") return `<span class="nilai ref" data-ke="${isi}" data-nama="${aman(nama)}"></span>`;
    return `<span class="nilai${berubah}${jenis === "null" ? " kosong" : ""}">${aman(isi)}</span>`;
  }

  gambarStack(l, sebelum, gerak) {
    // Kotak paling baru diletakkan paling atas, seperti tumpukan piring.
    this.el.tumpuk.innerHTML = l.f.map((f, n) => {
      const dulu = sebelum?.f[n], sama = dulu && dulu.m === f.m && dulu.k === f.k, lama = new Map((sama ? dulu.v : []).map(v => [v[0], v[1]]));
      const isi = f.v.map(v => `<div class="var"><span>${aman(v[0])}</span>${this.nilai(v, !gerak ? undefined : lama.has(v[0]) ? lama.get(v[0]) : null)}</div>`).join("");
      return `<div class="bingkai ${n === l.f.length - 1 ? "aktif" : ""}" data-kunci="f${n}${aman(f.m)}"><strong>${aman(f.m === "lambda" ? "lambda" : f.m + "()")}</strong><div class="isi-bingkai">${isi}</div></div>`;
    }).reverse().join("");
  }

  gambarHeap(i, gerak) {
    const L = this.data.langkah, l = L[i], isi = new Map();
    // Object yang baru saja kehilangan semua penunjuknya diperlihatkan dua langkah, lalu dibersihkan.
    for (let k = Math.max(0, i - 2); k <= i; k++) for (const [id, b] of Object.entries(L[k].h)) isi.set(id, { ...b, hidup: id in l.h });
    if (!l.f.length) for (const id of isi.keys()) isi.delete(id);
    const sebelum = L[i - 1]?.h || {};
    this.el.timbunan.innerHTML = [...isi].sort((a, b) => this.urutan(a[0]) - this.urutan(b[0])).map(([id, b]) => {
      const dulu = gerak && sebelum[id] ? new Map(sebelum[id].v.map(v => [v[0], v[1]])) : null;
      const lama = v => !gerak || !b.hidup ? undefined : dulu ? (dulu.has(v[0]) ? dulu.get(v[0]) : null) : undefined;
      let dalam, deret = b.j === "array" || b.j === "koleksi";
      if (deret) {
        const hitung = {};
        dalam = b.v.map(v => {
          const ke = hitung[v[1]] = (hitung[v[1]] || 0) + 1;
          return `<div class="sel" ${b.j === "koleksi" ? `data-kunci="s${id}-${aman(v[1])}-${ke}"` : ""}>${this.nilai(v, b.j === "koleksi" ? (gerak && sebelum[id] && !sebelum[id].v.some(x => x[1] === v[1]) ? null : undefined) : lama(v))}<small>${v[0]}</small></div>`;
        }).join("");
      } else {
        const asal = new Set(b.v.map(v => v[3]));
        let kini = null;
        dalam = b.v.map(v => {
          const judul = asal.size > 1 && v[3] !== kini ? `<div class="asal">dari ${aman(kini = v[3])}</div>` : "";
          return `${judul}<div class="var"><span>${aman(v[0])}</span>${this.nilai(v, lama(v))}</div>`;
        }).join("");
      }
      const kosong = !b.v.length && (b.j === "koleksi" || b.j === "map") ? " kosong-isi" : "";
      return `<div class="benda${deret ? " deret" : ""}${b.hidup ? "" : " yatim"}${b.j === "exception" ? " gagal" : ""}${kosong}" data-id="${id}" data-kunci="b${id}"><strong>${aman(b.j === "lambda" ? "kode titipan" : b.t).replace(/([a-z])([A-Z])/g, "$1<wbr>$2")}</strong><div class="isi-benda">${dalam}</div></div>`;
    }).join("");
  }

  /** Object yang menunjuk diletakkan di atas object yang ditunjuknya, supaya panahnya mengarah ke bawah. */
  urutan(id) {
    if (!this.letak) {
      const anak = new Map(), ditunjuk = new Set(), letak = this.letak = new Map();
      for (const l of this.data.langkah) for (const [k, b] of Object.entries(l.h)) {
        if (!anak.has(k)) anak.set(k, new Set());
        for (const v of b.v) if (typeof v[1] === "number") { anak.get(k).add(String(v[1])); ditunjuk.add(String(v[1])); }
      }
      const taruh = k => { if (letak.has(k) || !anak.has(k)) return; letak.set(k, letak.size); anak.get(k).forEach(taruh); };
      [...anak.keys()].filter(k => !ditunjuk.has(k)).forEach(taruh);
      [...anak.keys()].forEach(taruh);
    }
    return this.letak.get(id);
  }

  daftarRef(l) {
    const s = new Set();
    l.f.forEach((f, n) => f.v.forEach(v => typeof v[1] === "number" && s.add(`f${n}${f.m}.${v[0]}>${v[1]}`)));
    for (const [id, b] of Object.entries(l.h)) b.v.forEach(v => typeof v[1] === "number" && s.add(`b${id}.${v[0]}>${v[1]}`));
    return s;
  }

  gambarPanah(lama) {
    const { memori, panah } = this.el, dasar = memori.getBoundingClientRect();
    let html = "", ditepi = 0;
    for (const r of $$(".nilai.ref", memori)) {
      const ke = $(`.benda[data-id="${r.dataset.ke}"]`, memori);
      if (!ke || r.closest(".yatim")) continue;
      const a = r.getBoundingClientRect(), b = ke.getBoundingClientRect(), dalamSel = r.closest(".sel"), induk = r.closest("[data-kunci]:not(.sel)");
      let x1 = (dalamSel ? a.left + a.width / 2 : a.right - 7) - dasar.left, y1 = a.top + a.height / 2 - dasar.top, d, ujung;
      if (r.closest(".tumpuk") && b.left > a.right) {          // dari stack ke heap
        const x2 = b.left - dasar.left - 4, y2 = Math.min(b.top + 15, b.bottom - 8) - dasar.top, t = Math.max(18, (x2 - x1) * .5);
        d = `M${x1} ${y1}C${x1 + t} ${y1} ${x2 - t} ${y2} ${x2 - 7} ${y2}`; ujung = `${x2 + 2},${y2} ${x2 - 9},${y2 - 6} ${x2 - 9},${y2 + 6}`;
      } else if (b.top > a.bottom && induk.nextElementSibling !== ke) {   // melewati kotak lain, jadi turun lewat sisi kanan
        const x2 = b.right - dasar.left + 3, y2 = b.top + 14 - dasar.top, k = b.right - dasar.left + 12 + 3 * (ditepi++ % 3);
        d = `M${x1} ${y1}C${x1} ${y1 + 30} ${k} ${y1 + 8} ${k} ${y1 + 44}V${y2 - 14}Q${k} ${y2} ${x2 + 7} ${y2}`; ujung = `${x2 - 2},${y2} ${x2 + 9},${y2 - 6} ${x2 + 9},${y2 + 6}`;
      } else if (b.top > a.bottom) {                            // ke kotak tepat di bawahnya
        const x2 = Math.min(Math.max(x1, b.left - dasar.left + 14), b.right - dasar.left - 14), y2 = b.top - dasar.top - 3, t = Math.max(10, (y2 - y1) * .45);
        d = `M${x1} ${y1}C${x1} ${y1 + t} ${x2} ${y2 - t} ${x2} ${y2 - 7}`; ujung = `${x2},${y2 + 2} ${x2 - 6},${y2 - 9} ${x2 + 6},${y2 - 9}`;
      } else {                                                  // ke kotak di atasnya, memutar dari kanan
        const x2 = b.right - dasar.left + 3, y2 = b.top + b.height / 2 - dasar.top, k = Math.max(x1, x2) + 20;
        d = `M${x1} ${y1}C${k} ${y1} ${k} ${y2} ${x2 + 7} ${y2}`; ujung = `${x2 - 2},${y2} ${x2 + 9},${y2 - 6} ${x2 + 9},${y2 + 6}`;
      }
      const baru = lama && !lama.has(`${induk.dataset.kunci}.${r.dataset.nama}>${r.dataset.ke}`);
      html += `<path d="${d}" pathLength="1" class="${baru ? "baru" : ""}"/><polygon points="${ujung}"/>`;
    }
    panah.innerHTML = html;
  }

  // Elemen yang berpindah tempat digeser halus dari posisi lamanya.
  posisi() { return new Map($$("[data-kunci]", this.el.memori).map(x => [x.dataset.kunci, x.getBoundingClientRect()])); }

  pindahkan(lama) {
    for (const x of $$("[data-kunci]", this.el.memori)) {
      const a = lama.get(x.dataset.kunci), b = x.getBoundingClientRect();
      if (!a) x.animate([{ opacity: 0, transform: "translateY(-14px) scale(.94)" }, { opacity: 1, transform: "none" }], { duration: 380, easing: "cubic-bezier(.2,.9,.3,1.15)" });
      else if (Math.abs(a.left - b.left) + Math.abs(a.top - b.top) > 1 && !x.parentElement.closest("[data-kunci]:not(.benda)")) {
        const induk = x.classList.contains("sel") ? x.closest(".benda") : null, ia = induk && lama.get(induk.dataset.kunci), ib = induk?.getBoundingClientRect();
        const dx = a.left - b.left - (ia ? ia.left - ib.left : 0), dy = a.top - b.top - (ia ? ia.top - ib.top : 0);
        if (Math.abs(dx) + Math.abs(dy) > 1) x.animate([{ transform: `translate(${dx}px, ${dy}px)` }, { transform: "none" }], { duration: 380, easing: "cubic-bezier(.2,.7,.2,1)" });
      }
    }
  }
}

// Pemutar menambah tinggi halaman. Jika halaman dibuka langsung ke satu bagian (misalnya #kuis), posisinya disesuaikan lagi.
let sudahDigulung = false;
for (const e of ["wheel", "touchstart", "keydown", "pointerdown"]) addEventListener(e, () => sudahDigulung = true, { once: true, passive: true });
document.fonts.ready.then(() => {
  $$(".pemutar").forEach(x => x.pemutar = new Pemutar(x));
  if (location.hash && !sudahDigulung) document.getElementById(decodeURIComponent(location.hash.slice(1)))?.scrollIntoView({ behavior: "instant" });
});
