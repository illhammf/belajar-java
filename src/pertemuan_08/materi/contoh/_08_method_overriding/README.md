# 08. Method Overriding

**Method Overriding** terjadi ketika subclass membuat ulang method milik superclass dengan nama dan parameter yang sama, tetapi isinya berbeda.

## Struktur Class

```text
Backend   connectServer() → "Menghubungkan ke server"
   ▲
   │ extends
Language  connectServer() → "Java berhasil terhubung ke server"
```

## Struktur Folder

```text
_08_method_overriding/
├── Backend.java
├── Language.java
├── DemoMethodOverriding.java
└── README.md
```

| File | Fungsi |
|---|---|
| [`Backend.java`](./Backend.java) | Superclass dengan method `connectServer()` |
| [`Language.java`](./Language.java) | Subclass yang mengganti isi `connectServer()` |
| [`DemoMethodOverriding.java`](./DemoMethodOverriding.java) | Program utama |

## Penjelasan Kode

```java
@Override
public void connectServer() {
    System.out.println("Java berhasil terhubung ke server");
}
```

- Objek `Backend` menjalankan method milik `Backend`, sedangkan objek `Language` menjalankan method milik `Language`.
- `@Override` meminta compiler memeriksa apakah method tersebut benar-benar ada di superclass. Jika namanya salah ketik, kesalahannya langsung terlihat ketika dikompilasi.
- Untuk tetap menjalankan method milik superclass, panggil `super.connectServer()` di dalam method subclass.

## Cara Menjalankan

Jalankan dari direktori utama repository:

```powershell
javac -d out -sourcepath src src/pertemuan_08/materi/contoh/_08_method_overriding/DemoMethodOverriding.java
java -cp out pertemuan_08.materi.contoh._08_method_overriding.DemoMethodOverriding
```

Output:

```text
Menghubungkan ke server
Java berhasil terhubung ke server
```

## Coba Sendiri

Tambahkan `super.connectServer();` di baris pertama method milik `Language`, lalu perhatikan perubahan hasilnya.

## Lanjutan

- Contoh lain dengan constructor dan `super()`: [Pertemuan 09](../../../../pertemuan_09/materi/contoh/method_overriding/README.md)
- Berikutnya: [Kuis Pertemuan 08](../../../kuis/README.md)
- Kembali ke [daftar contoh](../../README.md)
