# TreeSet — Java

## 📌 Deskripsi

Contoh ini membahas penggunaan **TreeSet** dalam Java Collection Framework.

TreeSet merupakan implementasi dari interface `NavigableSet` yang digunakan untuk menyimpan elemen unik sekaligus mengurutkannya secara otomatis.

Berbeda dengan HashSet yang tidak menjamin urutan elemen, TreeSet menyimpan data berdasarkan urutan alami (*natural ordering*) atau aturan pembanding (*Comparator*) yang diberikan.

Pada contoh ini, TreeSet digunakan untuk mengelola nilai mahasiswa, menghindari duplikasi, mencari nilai terkecil dan terbesar, serta mengambil data berdasarkan rentang tertentu.

## 📂 Struktur Folder

```text
_06_treeset/
├── DemoTreeSet.java
└── README.md
```

**Lokasi folder:** `src/pertemuan_12/materi/contoh/_06_treeset/`

## 🎯 Tujuan Pembelajaran

1. Memahami konsep TreeSet.
2. Memahami hubungan TreeSet dengan Set dan NavigableSet.
3. Menggunakan TreeSet untuk menyimpan elemen unik.
4. Memahami pengurutan otomatis.
5. Menggunakan method first(), last(), headSet(), tailSet(), dan subSet().
6. Memahami perbedaan HashSet dan TreeSet.

## 💻 Konsep yang Digunakan

### 1. Membuat TreeSet

```java
TreeSet<Integer> daftarNilai = new TreeSet<>();
```

TreeSet menggunakan generic type untuk menentukan jenis elemen yang dapat disimpan.

### 2. Menambahkan Elemen

```java
daftarNilai.add(85);
daftarNilai.add(70);
daftarNilai.add(95);
```

Method `add()` digunakan untuk menambahkan elemen ke dalam TreeSet.

### 3. Pengurutan Otomatis

TreeSet secara otomatis mengurutkan elemen berdasarkan urutan alami.

Contoh:

```java
TreeSet<Integer> nilai = new TreeSet<>();

nilai.add(85);
nilai.add(70);
nilai.add(95);
nilai.add(80);

System.out.println(nilai);
```

Output:

```text
[70, 80, 85, 95]
```

### 4. Menghindari Duplikasi

TreeSet tidak menyimpan elemen yang dianggap duplikat berdasarkan aturan pengurutan atau pembandingnya.

```java
nilai.add(70);
nilai.add(70);
```

Nilai 70 hanya muncul satu kali.

### 5. Mengambil Nilai Terkecil dan Terbesar

```java
nilai.first();
nilai.last();
```

- `first()` mengambil elemen terkecil.
- `last()` mengambil elemen terbesar.

### 6. Mengambil Data Berdasarkan Batas

```java
nilai.headSet(85);
nilai.tailSet(80);
nilai.subSet(70, 95);
```

- `headSet()` mengambil elemen sebelum batas.
- `tailSet()` mengambil elemen mulai dari batas.
- `subSet()` mengambil elemen dalam rentang tertentu.

Secara default, batas bawah `subSet()` disertakan dan batas atas tidak disertakan.

### 7. Menghapus Elemen

```java
nilai.remove(80);
```

Menghapus elemen tertentu dari TreeSet.

### 8. Menampilkan Data

```java
for (Integer angka : nilai) {
    System.out.println(angka);
}
```

Perulangan for-each digunakan untuk membaca setiap elemen dalam urutan TreeSet.

## ▶️ Cara Menjalankan Program

Pastikan terminal berada di root repository Belajar Java.

Kompilasi:

```bash
javac -d out src/pertemuan_12/materi/contoh/_06_treeset/DemoTreeSet.java
```

Jalankan:

```bash
java -cp out pertemuan_12.materi.contoh._06_treeset.DemoTreeSet
```

## 📷 Contoh Output

```text
=== MENAMBAHKAN NILAI ===
Daftar nilai: [70, 80, 85, 95]

=== INFORMASI COLLECTION ===
Jumlah nilai: 4
Nilai terkecil: 70
Nilai terbesar: 95

=== PENCARIAN NILAI ===
Apakah nilai 85 tersedia? true
Apakah nilai 60 tersedia? false

=== NILAI BERDASARKAN BATAS ===
Nilai di bawah 85: [70, 80]
Nilai mulai dari 80: [80, 85, 95]
Nilai antara 70 dan 95: [70, 80, 85]

=== MENGHAPUS NILAI ===
Setelah menghapus 80: [70, 85, 95]

=== MENAMPILKAN SELURUH NILAI ===
- 70
- 85
- 95

Apakah TreeSet kosong? true
```

## 📊 Perbandingan HashSet dan TreeSet

| Aspek | HashSet | TreeSet |
|---|---|---|
| Duplikasi | Tidak diperbolehkan | Tidak diperbolehkan |
| Urutan | Tidak dijamin | Terurut otomatis |
| Struktur internal | Hash table | Tree |
| Nilai null | Dapat menerima satu null | Tidak menerima null pada implementasi standar |
| Pengambilan elemen terkecil/terbesar | Tidak tersedia secara langsung | `first()` dan `last()` |

## 📝 Kesimpulan

TreeSet cocok digunakan ketika program membutuhkan kumpulan elemen unik yang harus selalu tersusun berdasarkan urutan tertentu.

Contohnya adalah pengelolaan nilai mahasiswa, daftar angka terurut, dan kumpulan data kategori yang tidak boleh memiliki duplikasi.

---

**Author:** Ilham Firmansyah  
**Repository:** Belajar Java  
**Materi:** Pertemuan 12 — Collections Framework