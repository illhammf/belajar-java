# Pertemuan 10 — Polymorphism

## Deskripsi

Pertemuan 10 membahas konsep **Polymorphism (Polimorfisme)** dalam Object-Oriented Programming (OOP) menggunakan bahasa pemrograman Java.

Polymorphism berasal dari dua kata, yaitu *poly* yang berarti banyak dan *morph* yang berarti bentuk. Dalam pemrograman berorientasi objek, Polymorphism merupakan kemampuan suatu kode atau referensi untuk digunakan dengan berbagai jenis objek yang memiliki perilaku berbeda.

Konsep ini berkaitan erat dengan Inheritance karena subclass dapat mewarisi atribut dan method dari superclass, kemudian memberikan implementasi perilaku yang berbeda sesuai kebutuhan.

Melalui materi ini, mahasiswa mempelajari bagaimana satu referensi superclass dapat digunakan untuk menunjuk berbagai objek subclass, serta bagaimana method yang sama dapat menghasilkan perilaku berbeda ketika program dijalankan.

Pembelajaran dilengkapi dengan contoh implementasi dan tugas praktik menggunakan bahasa pemrograman Java.

## Tujuan Pembelajaran

Setelah menyelesaikan materi ini, mahasiswa diharapkan mampu:

1. Memahami konsep dasar Polymorphism dalam Object-Oriented Programming.
2. Memahami hubungan antara Inheritance dan Polymorphism.
3. Memahami penggunaan method yang memiliki perilaku berbeda pada subclass.
4. Mengimplementasikan Polymorphism menggunakan Java.
5. Memahami penggunaan Method Overriding.
6. Menggunakan referensi superclass untuk menunjuk objek subclass.
7. Menerapkan konsep Polymorphism ke dalam sebuah project Java.

---

## Daftar Materi

### 1. Pengertian Polymorphism

Polymorphism merupakan salah satu konsep utama dalam Object-Oriented Programming yang memungkinkan suatu referensi atau method memiliki berbagai bentuk perilaku.

Dalam Java, Polymorphism memungkinkan objek dari subclass yang berbeda diperlakukan menggunakan tipe referensi superclass yang sama.

Meskipun menggunakan method dengan nama yang sama, setiap subclass dapat memberikan implementasi berbeda.

**Contoh sederhana:**

Misalnya terdapat superclass `Hewan` yang memiliki method `bersuara()`.

Kemudian terdapat beberapa subclass:

- `Kucing` dengan suara mengeong.
- `Anjing` dengan suara menggonggong.
- `Burung` dengan suara berkicau.

Ketiga subclass tersebut mempunyai method yang sama, tetapi masing-masing menghasilkan perilaku berbeda.

### 2. Hubungan Inheritance dan Polymorphism

Inheritance dan Polymorphism merupakan dua konsep OOP yang berbeda tetapi saling berkaitan.

| Inheritance | Polymorphism |
|---|---|
| Mekanisme pewarisan atribut dan method | Kemampuan menghasilkan berbagai bentuk perilaku |
| Menggunakan hubungan superclass dan subclass | Memanfaatkan objek dari berbagai subclass |
| Menggunakan keyword `extends` | Dapat menggunakan referensi superclass dan Method Overriding |
| Berfokus pada pewarisan kode | Berfokus pada variasi perilaku objek |

Inheritance memungkinkan subclass mewarisi fitur superclass, sedangkan Polymorphism memungkinkan subclass memberikan perilaku yang berbeda terhadap method yang diwarisinya.

### 3. Method Overriding

Method Overriding merupakan mekanisme ketika subclass memberikan implementasi baru terhadap method yang telah didefinisikan pada superclass.

Contoh:

```java
public class Hewan {

    public void bersuara() {
        System.out.println("Hewan mengeluarkan suara.");
    }
}
```

Kemudian subclass memberikan implementasi berbeda:

```java
public class Kucing extends Hewan {

    @Override
    public void bersuara() {
        System.out.println("Kucing mengeong.");
    }
}
```

Annotation `@Override` digunakan untuk menandai bahwa method tersebut dimaksudkan untuk meng-override method dari superclass.

### 4. Runtime Polymorphism

Runtime Polymorphism merupakan bentuk Polymorphism ketika implementasi method yang dijalankan ditentukan berdasarkan jenis objek sebenarnya saat program berjalan.

Contoh:

```java
Hewan hewan;

hewan = new Kucing();
hewan.bersuara();

hewan = new Anjing();
hewan.bersuara();
```

Walaupun variabel `hewan` memiliki tipe referensi `Hewan`, method yang dijalankan mengikuti objek subclass yang sedang direferensikan.

Mekanisme ini dikenal juga sebagai **Dynamic Method Dispatch**.

### 5. Keuntungan Polymorphism

Polymorphism memiliki beberapa keuntungan dalam pengembangan program:

1. **Code Reusability:** Memungkinkan objek dari class berbeda diperlakukan melalui tipe umum.
2. **Readability:** Membantu membuat kode lebih mudah dibaca dan dipahami.
3. **Maintainability:** Mengurangi kebutuhan penulisan dan pemeliharaan kode yang berulang.
4. **Dynamic Binding:** Memungkinkan pemanggilan implementasi method yang sesuai berdasarkan objek sebenarnya saat runtime.
5. **Flexibility:** Memudahkan pengembangan program ketika terdapat subclass atau jenis objek baru.

### 6. Kekurangan Polymorphism

Selain keuntungan, Polymorphism juga memiliki beberapa kekurangan:

1. Dapat membuat perilaku objek lebih sulit dipahami ketika struktur program terlalu kompleks.
2. Dapat menimbulkan tambahan proses pada saat runtime, bergantung pada implementasi program.

---

## Contoh Implementasi Materi

Seluruh contoh program disimpan dalam folder `materi/contoh/`.

| No. | Materi | Folder |
|---|---|---|
| 1 | Basic Polymorphism | `basic_polymorphism/` |
| 2 | Method Overriding | `method_overriding/` |
| 3 | Polymorphic Array | `polymorphic_array/` |

### 1. Basic Polymorphism

Mempelajari konsep dasar Polymorphism menggunakan satu referensi superclass untuk menunjuk objek dari beberapa subclass.

Studi kasus menggunakan class `Hewan` sebagai superclass, dengan subclass `Kucing`, `Anjing`, dan `Burung`.

Konsep yang dipelajari:

- Superclass dan Subclass.
- Inheritance menggunakan `extends`.
- Method Overriding.
- Referensi superclass.
- Runtime Polymorphism.

### 2. Method Overriding

Mempelajari bagaimana subclass memberikan implementasi berbeda terhadap method yang diwarisi dari superclass.

Studi kasus menggunakan sistem transportasi dengan class `Transportasi` sebagai superclass.

Subclass yang digunakan:

- `Mobil`
- `Kapal`
- `Pesawat`

Ketiganya mengimplementasikan ulang method `bergerak()` sesuai karakteristik masing-masing.

Konsep yang dipelajari:

- Method Overriding.
- Annotation `@Override`.
- Penggunaan `super()`.
- Referensi superclass.
- Dynamic Method Dispatch.

### 3. Polymorphic Array

Mempelajari penggunaan array bertipe superclass untuk menyimpan objek dari beberapa subclass.

Studi kasus menggunakan class `Hewan` sebagai superclass dengan beberapa subclass:

- `Kucing`
- `Anjing`
- `Burung`
- `Sapi`

Seluruh objek disimpan dalam satu array bertipe `Hewan[]`, kemudian diproses menggunakan perulangan. Dasar array dijelaskan di [Pertemuan 04](../pertemuan_04/README.md#7-array).

Konsep yang dipelajari:

- Polymorphism menggunakan Array.
- Array bertipe superclass.
- Penyimpanan objek subclass dalam satu array.
- Method Overriding.
- Perulangan `for`.
- Runtime Polymorphism.

---

## Kuis dan Tugas Implementasi

### Kuis — Implementasi Polymorphism pada Hewan

Berdasarkan instruksi pada halaman 17 PPT Pertemuan 10, mahasiswa diminta mengimplementasikan Polymorphism ke dalam program yang telah dibuat masing-masing.

Pada repository ini, instruksi tersebut dikembangkan menjadi studi kasus **Sistem Informasi Hewan**.

Program menggunakan `Hewan` sebagai superclass dengan beberapa subclass yang menggambarkan jenis makanan dan karakteristik hewan.

#### Studi Kasus

| Class | Peran | Contoh |
|---|---|---|
| `Hewan` | Superclass | Class induk |
| `Herbivora` | Subclass | Sapi |
| `Karnivora` | Subclass | Singa |
| `Omnivora` | Subclass | Ayam |

#### Fitur Program

Program menyediakan menu interaktif menggunakan `Scanner` sehingga pengguna dapat memilih jenis hewan.

Informasi yang ditampilkan meliputi:

- Nama hewan.
- Jenis makanan.
- Cara bergerak.
- Cara berkembang biak.
- Suara hewan.

#### Konsep Java yang Digunakan

- Abstract Class.
- Abstract Method.
- Inheritance.
- Method Overriding.
- Runtime Polymorphism.
- Referensi superclass.
- `Scanner` untuk menerima input pengguna.
- `switch` untuk menentukan pilihan.
- Perulangan `do-while` untuk menampilkan menu berulang.

Lokasi implementasi: `kuis/polymorphism_hewan/`

**Catatan:** Studi kasus Herbivora, Karnivora, dan Omnivora merupakan pengembangan tugas implementasi berdasarkan instruksi dosen, bukan soal yang tertulis secara khusus dalam PDF.

---

## Struktur Folder

```text
pertemuan_10/
│
├── README.md
├── Week 10 - Polymorphism.pdf
│
├── materi/
│   └── contoh/
│       │
│       ├── basic_polymorphism/
│       │   ├── Hewan.java
│       │   ├── Kucing.java
│       │   ├── Anjing.java
│       │   ├── Burung.java
│       │   ├── DemoBasicPolymorphism.java
│       │   └── README.md
│       │
│       ├── method_overriding/
│       │   ├── Transportasi.java
│       │   ├── Mobil.java
│       │   ├── Kapal.java
│       │   ├── Pesawat.java
│       │   ├── DemoMethodOverriding.java
│       │   └── README.md
│       │
│       └── polymorphic_array/
│           ├── Hewan.java
│           ├── Kucing.java
│           ├── Anjing.java
│           ├── Burung.java
│           ├── Sapi.java
│           ├── DemoPolymorphicArray.java
│           └── README.md
│
└── kuis/
    └── polymorphism_hewan/
        ├── Hewan.java
        ├── Herbivora.java
        ├── Karnivora.java
        ├── Omnivora.java
        ├── DemoPolymorphismHewan.java
        └── README.md
```

Setiap folder contoh dan kuis memiliki README masing-masing yang menjelaskan deskripsi, struktur class, konsep Java, dan cara menjalankan program.

---

## Teknologi dan Tools

| Teknologi / Tools | Keterangan |
|---|---|
| Java JDK 25 | Bahasa dan lingkungan pengembangan |
| Visual Studio Code | Code editor |
| Extension Pack for Java | Dukungan pengembangan Java |
| PowerShell | Terminal untuk menjalankan program |

## Cara Menjalankan Program

Pastikan Java JDK sudah terpasang dan dapat diakses melalui terminal.

Periksa instalasi Java:

```powershell
java -version
javac -version
```

### 1. Menjalankan Basic Polymorphism

```powershell
javac -d out src/pertemuan_10/materi/contoh/basic_polymorphism/*.java
```

```powershell
java -cp out pertemuan_10.materi.contoh.basic_polymorphism.DemoBasicPolymorphism
```

### 2. Menjalankan Method Overriding

```powershell
javac -d out src/pertemuan_10/materi/contoh/method_overriding/*.java
```

```powershell
java -cp out pertemuan_10.materi.contoh.method_overriding.DemoMethodOverriding
```

### 3. Menjalankan Polymorphic Array

```powershell
javac -d out src/pertemuan_10/materi/contoh/polymorphic_array/*.java
```

```powershell
java -cp out pertemuan_10.materi.contoh.polymorphic_array.DemoPolymorphicArray
```

### 4. Menjalankan Kuis Polymorphism Hewan

```powershell
javac -d out src/pertemuan_10/kuis/polymorphism_hewan/*.java
```

```powershell
java -cp out pertemuan_10.kuis.polymorphism_hewan.DemoPolymorphismHewan
```

**Catatan:** Setiap contoh dan kuis dikompilasi secara terpisah karena memiliki package dan class utama masing-masing.

---

## Progress Pembelajaran

| No. | Materi | Status |
|---|---|---|
| 1 | Pengertian Polymorphism | Selesai |
| 2 | Hubungan Inheritance dan Polymorphism | Selesai |
| 3 | Method Overriding | Selesai |
| 4 | Runtime Polymorphism | Selesai |
| 5 | Basic Polymorphism | Selesai |
| 6 | Method Overriding — Contoh | Selesai |
| 7 | Polymorphic Array | Selesai |
| 8 | Kuis Implementasi Polymorphism Hewan | Selesai |

## Referensi Materi

Materi pembelajaran mengacu pada:

**Week 10 — Polymorphism**  
Mata Kuliah: Object Oriented Programming  
Kode Mata Kuliah: CSF308  
Sesi: 10  
Universitas Esa Unggul

## Kesimpulan

Polymorphism merupakan konsep penting dalam Object-Oriented Programming yang memungkinkan satu referensi digunakan untuk menunjuk berbagai jenis objek dengan perilaku yang berbeda.

Melalui pertemuan ini, mahasiswa mempelajari hubungan Inheritance dan Polymorphism, Method Overriding, Runtime Polymorphism, serta penggunaan Polymorphic Array.

Konsep tersebut membantu membangun program Java yang lebih fleksibel, terstruktur, mudah dikembangkan, dan mampu menangani berbagai jenis objek melalui antarmuka yang sama.

**Pembelajaran selanjutnya:** Pertemuan 11 — Exception Handling.