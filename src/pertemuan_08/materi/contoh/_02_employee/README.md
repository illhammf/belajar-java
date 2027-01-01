# 02. Studi Kasus Employee

Contoh ini mengikuti studi kasus pada slide. Semua karyawan memiliki gaji, sedangkan dosen memiliki tunjangan tambahan. Karena itu, gaji disimpan di superclass dan tunjangan disimpan di subclass.

## Struktur Class

```text
Employee  (salary)
   ▲
   │ extends
Lecturer  (benefits)
```

## Struktur Folder

```text
_02_employee/
├── Employee.java
├── Lecturer.java
├── DemoEmployee.java
└── README.md
```

| File | Fungsi |
|---|---|
| [`Employee.java`](./Employee.java) | Superclass dengan atribut `salary` |
| [`Lecturer.java`](./Lecturer.java) | Subclass yang menambahkan atribut `benefits` |
| [`DemoEmployee.java`](./DemoEmployee.java) | Program utama |

## Penjelasan Kode

```java
Lecturer dosen = new Lecturer();

System.out.println("Gaji      : Rp" + dosen.salary);
System.out.println("Tunjangan : Rp" + dosen.benefits);
```

- `Lecturer` tidak memiliki atribut `salary` di dalam filenya, tetapi dapat memakainya karena diwarisi dari `Employee`.
- Jika gaji semua karyawan berubah, cukup ubah nilainya di `Employee`.

## Cara Menjalankan

Jalankan dari direktori utama repository:

```powershell
javac -d out -sourcepath src src/pertemuan_08/materi/contoh/_02_employee/DemoEmployee.java
java -cp out pertemuan_08.materi.contoh._02_employee.DemoEmployee
```

Output:

```text
=== DATA DOSEN ===
Gaji      : Rp8000000
Tunjangan : Rp5000000
Total     : Rp13000000
```

## Coba Sendiri

Buat subclass `Staff` dengan atribut `lembur`, lalu tampilkan gaji dan lemburnya.

## Lanjutan

- Berikutnya: [03. Single Inheritance](../_03_single_inheritance/README.md)
- Kembali ke [daftar contoh](../../README.md)
