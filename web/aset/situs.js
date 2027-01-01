// Bagian yang dipakai semua halaman: mode siang/malam, kemajuan belajar, dan tombol salin.
"use strict";

const $ = (pilih, dari = document) => dari.querySelector(pilih);
const $$ = (pilih, dari = document) => [...dari.querySelectorAll(pilih)];
const TENANG = matchMedia("(prefers-reduced-motion: reduce)");
const tunggu = ms => new Promise(r => setTimeout(r, TENANG.matches ? 0 : ms));
const aman = t => String(t).replace(/[&<>"]/g, c => ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;" })[c]);

/** Membuat elemen dari tulisan HTML. */
function buat(html) {
  const t = document.createElement("template");
  t.innerHTML = html.trim();
  return t.content.firstElementChild;
}

// Kemajuan disimpan di browser pembaca, tidak dikirim ke mana pun.
const Kemajuan = {
  baca() {
    try { return new Set(JSON.parse(localStorage.getItem("cap-kota") || "[]")); } catch { return new Set(); }
  },
  tambah(no) {
    const s = this.baca().add(no);
    try { localStorage.setItem("cap-kota", JSON.stringify([...s])); } catch { /* browser menolak menyimpan */ }
  },
  hapus() { try { localStorage.removeItem("cap-kota"); } catch { /* tidak ada yang tersimpan */ } },
  /** Kota pertama yang capnya belum diambil. */
  kini() {
    const s = this.baca();
    return RUTE.find(k => !s.has(k.no)) || null;
  },
};

$(".mode").addEventListener("click", () => {
  const baru = document.documentElement.dataset.mode === "malam" ? "siang" : "malam";
  document.documentElement.dataset.mode = baru;
  try { localStorage.setItem("mode", baru); } catch { /* tetap berganti untuk halaman ini */ }
});

function pasangSalin(dari = document) {
  for (const pre of $$("pre[data-salin]", dari)) {
    const bungkus = buat('<div class="bungkus-kode"></div>');
    pre.replaceWith(bungkus);
    const tombol = buat('<button type="button" class="salin">Salin</button>');
    bungkus.append(pre, tombol);
    pre.removeAttribute("data-salin");
    tombol.addEventListener("click", async () => {
      try {
        await navigator.clipboard.writeText(pre.textContent);
        tombol.textContent = "Tersalin";
      } catch {
        getSelection().selectAllChildren(pre);
        tombol.textContent = "Tekan Ctrl+C";
      }
      tombol.classList.add("sudah");
      setTimeout(() => { tombol.textContent = "Salin"; tombol.classList.remove("sudah"); }, 1800);
    });
  }
}
pasangSalin();
