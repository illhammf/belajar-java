# 🚆 Web Belajar Java

Folder ini berisi sumber web **Belajar Java**, yaitu versi interaktif dari materi di repository ini.

🌐 **Buka webnya:** https://illhammf.github.io/belajar-java/

[![Peta Pulau Jawa dengan 14 kota, satu kota untuk setiap pertemuan](aset/bagikan.png)](https://illhammf.github.io/belajar-java/)

Belajarnya dibuat seperti perjalanan kereta keliling Pulau Jawa. Setiap pertemuan adalah satu kota, dari Merak sampai Banyuwangi. Setelah kuisnya selesai, pembaca mendapat cap kota dan keretanya maju ke kota berikutnya.

---

## ✨ Isi Web

| Bagian | Kegunaan |
|---|---|
| Pemutar kode | Menjalankan program baris demi baris. Variabel, stack, heap, dan isi layar terlihat berubah di setiap langkah. |
| Alat interaktif | Mencoba konsepnya langsung, misalnya mencetak object, mengubah bit, atau menyusun layout JavaFX. |
| Kode lengkap | Menampilkan semua file Java di folder pertemuan beserta perintah untuk menjalankannya. |
| Kuis | Lima soal di setiap pertemuan. Setiap jawaban memiliki penjelasan, baik benar maupun salah. |
| Kartu cap | Menyimpan kemajuan belajar di browser pembaca. Datanya tidak dikirim ke mana pun. |

---

## ▶️ Melihat Web di Komputer Sendiri

Yang diperlukan hanya JDK 25. Jalankan perintah berikut dari direktori utama repository:

```powershell
java web/alat/Bangun.java
```

Setelah selesai, buka `web/hasil/index.html` di browser.

Folder `web/hasil/` dibuat ulang setiap kali perintah tersebut dijalankan. Karena itu, folder tersebut tidak disimpan di Git dan isinya tidak perlu diubah secara manual.

---

## ⚙️ Cara Kerjanya

```text
web/materi  ──┐
web/demo    ──┼──  Bangun.java  ──  web/hasil  ──  GitHub Pages
src         ──┘
```

1. `Markdown.java` mengubah materi menjadi halaman web.
2. `Perekam.java` menjalankan setiap program di `demo/` satu baris demi satu baris, lalu mencatat isi memorinya. Gerakan di pemutar kode berasal dari program Java yang benar-benar dijalankan.
3. `Periksa.java` mengompilasi contoh kode di dalam materi. Untuk soal kuis, programnya juga dijalankan dan hasilnya dicocokkan dengan kunci jawaban.
4. `Bangun.java` menggabungkan semuanya ke dalam `web/hasil/`.

Jika ada contoh kode yang salah, proses berhenti dan menampilkan daftar **PERLU DIPERBAIKI**. Web yang lama tetap tampil sampai kesalahannya dibetulkan.

---

## 🚀 Menerbitkan Web

Web diterbitkan oleh GitHub Actions melalui file `.github/workflows/web.yml`. Setiap ada perubahan pada `web/` atau `src/` di branch `main`, webnya diperbarui secara otomatis dalam beberapa menit.

Pengaturan berikut cukup dilakukan satu kali:

1. Buka halaman repository di GitHub, lalu pilih **Settings**.
2. Pilih **Pages** di menu sebelah kiri.
3. Pada **Source**, pilih **GitHub Actions**.

> Pilih **GitHub Actions**, bukan **Deploy from a branch**. Dengan cara ini, hanya isi `web/hasil/` yang diterbitkan, sedangkan folder lain seperti `docs/` tidak ikut menjadi halaman web.

---

## ✏️ Mengubah Materi

Setiap file di `materi/` adalah satu halaman. Selain Markdown biasa, tersedia beberapa tulisan khusus:

| Tulisan | Hasil |
|---|---|
| `:demo Nama \| Judul` | Pemutar kode untuk `demo/Nama.java` |
| `:alat nama \| Judul` | Alat interaktif dari `aset/alat.js` |
| `> **Ibarat ...:** ...` | Kotak perumpamaan |
| `> **Hati-hati:** ...` | Kotak peringatan |
| `? Soal` | Soal kuis, ditulis di bawah judul `## Kuis` |
| `[x] Pilihan :: Penjelasan` | Jawaban yang benar |
| `[ ] Pilihan :: Penjelasan` | Jawaban yang salah |
| `?susun Soal` | Soal menyusun baris kode |

Kata setelah ```` ```java ```` menentukan cara kodenya diperiksa:

| Penanda | Arti |
|---|---|
| (kosong) | Harus bisa dikompilasi |
| `keluaran` | Harus bisa dijalankan, dan hasilnya harus sama dengan jawaban benar di kuis |
| `gagal` | Harus ditolak oleh compiler |
| `lempar` | Harus berhenti karena exception yang menjadi jawaban benar di kuis |
| `potongan` | Tidak diperiksa, misalnya karena memerlukan library JavaFX |

### Menambah Demo

1. Buat program di `demo/`. Nama file harus sama dengan nama class yang memiliki `main()`.
2. Tambahkan `//#` di akhir baris untuk menulis penjelasannya. Nilai variabel dapat dipanggil dengan kurung kurawal:

   ```java
   int total = harga * berat; //# {harga} dikali {berat} hasilnya {total}.
   ```

3. Panggil dengan `:demo NamaFile | Judul` di dalam materi.

---

## 📂 Struktur Folder

```text
web/
├── alat/
│   ├── Bangun.java
│   ├── Markdown.java
│   ├── Perekam.java
│   ├── Periksa.java
│   └── Sorot.java
│
├── aset/
│   ├── font/
│   │   ├── LISENSI.txt
│   │   ├── overpass-mono.woff2
│   │   └── overpass.woff2
│   │
│   ├── alat.js
│   ├── beranda.js
│   ├── cap.js
│   ├── gaya.css
│   ├── kuis.js
│   ├── pemutar.js
│   ├── situs.js
│   ├── bagikan.png
│   ├── ikon.svg
│   └── peta.svg
│
├── demo/
│   ├── Bagi.java
│   ├── Belanja.java
│   ├── Bintang.java
│   ├── CetakMahasiswa.java
│   ├── Faktorial.java
│   ├── Hitung.java
│   ├── HitungKata.java
│   ├── Lempar.java
│   ├── Luas.java
│   ├── Nilai.java
│   ├── RantaiConstructor.java
│   ├── Referensi.java
│   ├── Suara.java
│   ├── Tabungan.java
│   ├── Terbesar.java
│   ├── Tombol.java
│   ├── Transfer.java
│   ├── UbahNilai.java
│   ├── Ulang.java
│   └── Warisan.java
│
├── materi/
│   ├── 01.md
│   ├── 02.md
│   ├── 03.md
│   ├── 04.md
│   ├── 05.md
│   ├── 06.md
│   ├── 07.md
│   ├── 08.md
│   ├── 09.md
│   ├── 10.md
│   ├── 11.md
│   ├── 12.md
│   ├── 13.md
│   └── 14.md
│
├── index.html
├── materi.html
└── README.md
```

| Lokasi | Isi |
|---|---|
| `alat/` | Program Java untuk membangun web |
| `aset/` | Tampilan, animasi, peta, dan font |
| `demo/` | Program yang diputar baris demi baris |
| `materi/` | Isi setiap pertemuan beserta kuisnya |
| `index.html` | Kerangka halaman depan |
| `materi.html` | Kerangka halaman pertemuan |

---

## 🙏 Sumber

- Bentuk peta berasal dari [Natural Earth](https://www.naturalearthdata.com/) yang berstatus domain publik.
- Font [Overpass](https://github.com/RedHatOfficial/Overpass) memakai lisensi SIL Open Font License. Salinan lisensinya berada di `aset/font/LISENSI.txt`.
