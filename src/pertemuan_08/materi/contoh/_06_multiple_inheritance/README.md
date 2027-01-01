# 06. Multiple Inheritance dengan Interface

Pada **Multiple Inheritance**, satu class memperoleh kemampuan dari beberapa sumber. Java tidak mengizinkan `extends` ke lebih dari satu class, sehingga sumber lainnya dibuat sebagai **interface**.

## Struktur Class

```text
Backend (interface)     Frontend (class)
        ▲                      ▲
        │ implements           │ extends
        └──────────┬───────────┘
                Language
```

## Struktur Folder

```text
_06_multiple_inheritance/
├── Backend.java
├── Frontend.java
├── Language.java
├── DemoMultipleInheritance.java
└── README.md
```

| File | Fungsi |
|---|---|
| [`Backend.java`](./Backend.java) | Interface yang mewajibkan method `connectServer()` |
| [`Frontend.java`](./Frontend.java) | Superclass dengan method `responsive()` |
| [`Language.java`](./Language.java) | Mewarisi `Frontend` dan mengimplementasikan `Backend` |
| [`DemoMultipleInheritance.java`](./DemoMultipleInheritance.java) | Program utama |

## Penjelasan Kode

```java
public class Language extends Frontend implements Backend {
```

- `extends Frontend` membuat `Language` langsung memiliki method `responsive()` beserta isinya.
- `implements Backend` mewajibkan `Language` membuat sendiri isi method `connectServer()`. Jika tidak dibuat, kode tidak dapat dikompilasi.
- `extends` ditulis lebih dulu, baru `implements`.

Sebuah class hanya boleh memiliki satu superclass, tetapi boleh mengimplementasikan beberapa interface, misalnya `implements Backend, Database`.

## Cara Menjalankan

Jalankan dari direktori utama repository:

```powershell
javac -d out -sourcepath src src/pertemuan_08/materi/contoh/_06_multiple_inheritance/DemoMultipleInheritance.java
java -cp out pertemuan_08.materi.contoh._06_multiple_inheritance.DemoMultipleInheritance
```

Output:

```text
Java dapat digunakan sebagai backend.
Java dapat digunakan sebagai frontend.
```

## Coba Sendiri

Buat interface `Database` dengan method `simpanData()`, lalu implementasikan pada `Language` bersama `Backend`.

## Lanjutan

- Contoh lain dengan dua interface: [Pertemuan 09](../../../../pertemuan_09/materi/contoh/multiple_inheritance/README.md)
- Berikutnya: [07. Hybrid Inheritance](../_07_hybrid_inheritance/README.md)
- Kembali ke [daftar contoh](../../README.md)
