# HashSet — Java

## 📌 Deskripsi

Contoh ini membahas penggunaan **HashSet** dalam Java Collection Framework.

HashSet merupakan implementasi dari interface `Set` yang digunakan untuk menyimpan kumpulan elemen unik. Berbeda dengan ArrayList, HashSet tidak menyimpan elemen duplikat dan tidak menjamin urutan elemen berdasarkan urutan penambahannya.

Pada contoh ini, HashSet digunakan untuk mengelola daftar mahasiswa, memeriksa data, menghapus elemen, dan memastikan tidak terdapat data duplikat.

## 📂 Struktur Folder

```text
_05_hashset/
├── DemoHashSet.java
└── README.md
```

**Lokasi folder:**

`src/pertemuan_12/materi/contoh/_05_hashset/`

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep Set dalam Java Collection Framework.
2. Memahami penggunaan HashSet.
3. Mengetahui karakteristik elemen unik.
4. Menggunakan method dasar HashSet.
5. Memahami perbedaan HashSet dengan ArrayList.

## 💻 Konsep yang Digunakan

### 1. Membuat HashSet

HashSet dapat dibuat menggunakan generic type untuk menentukan tipe data yang disimpan.

```java
HashSet<String> daftarMahasiswa = new HashSet<>();
```

Keterangan:

- `HashSet` merupakan class collection.
- `String` merupakan tipe data elemen.
- `daftarMahasiswa` merupakan nama variabel.
- `new HashSet<>()` membuat objek HashSet baru.

### 2. Menambahkan Elemen

Method `add()` digunakan untuk menambahkan elemen.

```java
daftarMahasiswa.add("Ilham");
daftarMahasiswa.add("Adelia");
daftarMahasiswa.add("Dafa");
```

HashSet tidak akan menambahkan elemen yang dianggap sama dengan elemen yang sudah tersimpan.

### 3. Mencegah Duplikasi

Contoh:

```java
daftarMahasiswa.add("Ilham");

boolean hasil = daftarMahasiswa.add("Ilham");

System.out.println(hasil);
```

Hasilnya adalah `false` karena elemen `"Ilham"` sudah ada.

Method `add()` mengembalikan nilai boolean:

- `true`: elemen berhasil ditambahkan.
- `false`: elemen tidak ditambahkan karena sudah ada.

### 4. Menampilkan Elemen

HashSet dapat ditampilkan menggunakan perulangan for-each.

```java
for (String nama : daftarMahasiswa) {
    System.out.println(nama);
}
```

Perlu diingat bahwa HashSet tidak menjamin urutan elemen. Oleh karena itu, urutan output dapat berbeda dari urutan penambahan data.

### 5. Memeriksa Elemen

Method `contains()` digunakan untuk memeriksa apakah elemen tersedia.

```java
System.out.println(
    daftarMahasiswa.contains("Adelia")
);
```

Hasilnya berupa `true` atau `false`.

### 6. Menghapus Elemen

Method `remove()` digunakan untuk menghapus elemen tertentu.

```java
daftarMahasiswa.remove("Dafa");
```

### 7. Menghitung Jumlah Elemen

Method `size()` digunakan untuk mengetahui jumlah elemen.

```java
System.out.println(daftarMahasiswa.size());
```

### 8. Menghapus Seluruh Elemen

Method `clear()` digunakan untuk menghapus seluruh isi HashSet.

```java
daftarMahasiswa.clear();
```

### 9. Memeriksa Collection Kosong

Method `isEmpty()` digunakan untuk memeriksa apakah HashSet tidak memiliki elemen.

```java
System.out.println(daftarMahasiswa.isEmpty());
```

## ▶️ Cara Menjalankan Program

Pastikan terminal berada di direktori utama repository **Belajar Java**.

Kompilasi:

```bash
javac -d out src/pertemuan_12/materi/contoh/_05_hashset/DemoHashSet.java
```

Jalankan:

```bash
java -cp out pertemuan_12.materi.contoh._05_hashset.DemoHashSet
```

## 📷 Contoh Output

Urutan nama dapat berbeda karena HashSet tidak menjamin urutan elemen.

```text
=== MENAMBAHKAN DATA ===
Berhasil menambahkan Ilham kembali? false

=== DAFTAR MAHASISWA ===
- Ilham
- Adelia
- Dafa
- Angga

Jumlah mahasiswa: 4

=== PENCARIAN DATA ===
Apakah Adelia terdaftar? true
Apakah Budi terdaftar? false

=== MENGHAPUS DATA ===
- Ilham
- Adelia
- Angga
Jumlah mahasiswa setelah penghapusan: 3

Apakah HashSet kosong? true
```

## 📊 Perbandingan ArrayList dan HashSet

| Aspek | ArrayList | HashSet |
|---|---|---|
| Duplikasi | Diperbolehkan | Tidak diperbolehkan |
| Urutan | Mempertahankan urutan penambahan | Tidak menjamin urutan |
| Akses indeks | Mendukung `get(index)` | Tidak mendukung akses indeks |
| Menambahkan data | `add()` | `add()` |
| Menghapus data | `remove()` | `remove()` |
| Jumlah elemen | `size()` | `size()` |

## 📝 Kesimpulan

HashSet cocok digunakan ketika program membutuhkan kumpulan data unik tanpa duplikasi dan tidak membutuhkan urutan elemen tertentu.

Contohnya adalah daftar NIM unik, daftar kategori tanpa pengulangan, atau kumpulan kode barang yang tidak boleh tercatat dua kali.

---

**Author:** Ilham Firmansyah  
**Repository:** Belajar Java  
**Materi:** Pertemuan 12 — Collections Framework