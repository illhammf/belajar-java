# Belajar Java (Learn Java)

🌐 **Language:** [Bahasa Indonesia](README.md) | English

🚆 **Interactive website (in Indonesian):** https://illhammf.github.io/belajar-java/

**Belajar Java** means "Learn Java" in Indonesian. This repository teaches the **Java** programming language from the basics, starting with printing text in the terminal and ending with a desktop application that is connected to a database.

The lessons follow a 14-session university course on **Object-Oriented Programming (OOP)**. Each session contains explanations, runnable code examples, and exercises or quizzes where available.

Everything is then applied to one project called **EcoCycle**, a waste bank application. At a waste bank, people bring in recyclable waste, and its value is added to their balance. The project starts as a simple terminal program and grows with each session, so you can study and compare how the code changes.

[![Map of Java island with 14 cities, one for each session](web/aset/bagikan.png)](https://illhammf.github.io/belajar-java/)

The same lessons are also available as an [interactive website](https://illhammf.github.io/belajar-java/) in Indonesian. It takes you on a train trip across the island of Java, with one city for each session. You can watch code run line by line, try the concepts yourself, and take a quiz with explanations in every session.

> **Note:** only this page is available in English. The lesson pages, code comments, and most class and variable names are in Indonesian. The [glossary](#-glossary) below explains the words you will see most often.

---

## 👥 Who Is This Repository For?

- **Beginners who have never used Java.** The guide starts with installing Java and running your first program.
- **OOP students** who need explanations, examples, and exercises in the order of a typical course.
- **Learners who already know the basics** and want to move on to desktop applications or databases.

---

## 🗺️ Learning Path

Follow the stages in order. If you already know a stage, go straight to the next one.

| Stage | Sessions | What You Learn | What You Can Do Afterwards |
|---|---|---|---|
| 1. Java basics | 01–04 | Classes and objects, data types, operators, branching, loops, methods, and arrays | Write simple terminal programs |
| 2. OOP concepts | 05–10 | Encapsulation, memory management, inheritance, and polymorphism | Build programs from several related classes |
| 3. Errors and groups of data | 11–12 | Exception handling and the Collections Framework | Handle invalid input and manage large amounts of data |
| 4. Desktop applications | 13–14 | Java Swing, JavaFX, CSS, FXML, and Maven | Create applications with windows, forms, and tables |
| 5. EcoCycle project | 03–14 | All of the lessons applied together, plus PostgreSQL | Build an application that stores its data in a database |

---

## 🚀 Getting Started

### 1. Set Up Your Computer

Install JDK 25 and Visual Studio Code. The [installation guide](src/pertemuan_01/instalasi/README.md) is in Indonesian, but it includes screenshots of the steps.

### 2. Get the Repository

```powershell
git clone https://github.com/illhammf/belajar-java.git
cd belajar-java
```

If you do not have Git, click **Code** on the GitHub page, choose **Download ZIP**, and extract the file.

### 3. Run Your First Program

Run these two commands from the root of the repository. The first one compiles the code, and the second one runs it.

```powershell
javac -d out -sourcepath src src/pertemuan_01/contoh/Mahasiswa.java
java -cp out pertemuan_01.contoh.Mahasiswa
```

The output is:

```text
Nama : Ilham
Umur : 20
Ilham sedang belajar Java.
```

It shows a name (`Nama`), an age (`Umur`), and the sentence "Ilham is learning Java." If you see the same output, your computer is ready. Continue with [Session 01](src/pertemuan_01/README.md).

### 4. Run the Other Examples

The same pattern works for every program in Sessions 01–13 and EcoCycle 03–13:

```powershell
javac -d out -sourcepath src src/<folder path>/<FileName>.java
java -cp out <package.name>.<FileName>
```

- Choose a file that has a `main()` method.
- The package name matches the folder path inside `src`, with dots instead of slashes. For example, the folder `pertemuan_01/contoh` becomes `pertemuan_01.contoh`.
- With `-sourcepath src`, any other classes the program needs are compiled as well.

Session 14 uses Maven. Go to its folder and choose which example to run as described in the [Session 14 README](src/pertemuan_14/README.md).

---

## 💡 How to Study

1. Read the `README.md` in the session folder to understand the concept, or follow the animated version on the [website](https://illhammf.github.io/belajar-java/).
2. Run the example without changing it, and compare the result with the explanation.
3. Change part of the code, predict the result, and run it again.
4. Try the quiz yourself before looking at the answers in the quiz folder.
5. Open the EcoCycle version of the same session to see the concept used in a project.

---

## 📚 Lessons

| Session | Topic | Status |
|---|---|---|
| [Session 01](src/pertemuan_01/) | Introduction to Object-Oriented Programming | ✅ |
| [Session 02](src/pertemuan_02/) | Data Types, Variables, Methods, and Expressions | ✅ |
| [Session 03](src/pertemuan_03/) | Control Statements | ✅ |
| [Session 04](src/pertemuan_04/) | Functions and Parameters | ✅ |
| [Session 05](src/pertemuan_05/) | Encapsulation (Concept) | ✅ |
| [Session 06](src/pertemuan_06/) | Encapsulation in a Case Study | ✅ |
| [Session 07](src/pertemuan_07/) | Memory Management | ✅ |
| [Session 08](src/pertemuan_08/) | Inheritance (Basics and Case Study) | ✅ |
| [Session 09](src/pertemuan_09/) | Inheritance (In Detail) | ✅ |
| [Session 10](src/pertemuan_10/) | Polymorphism | ✅ |
| [Session 11](src/pertemuan_11/) | Exception Handling | ✅ |
| [Session 12](src/pertemuan_12/) | Java Collections Framework | ✅ |
| [Session 13](src/pertemuan_13/) | Java GUI with Swing | ✅ |
| [Session 14](src/pertemuan_14/) | JavaFX GUI (Maven, CSS, and FXML) | ✅ |

**Progress: 14 of 14 sessions (100%).**

---

## ♻️ The EcoCycle Project

**EcoCycle** simulates a waste bank. Staff register customers, weigh and record their deposits, process the recycling queue, schedule pickups, and pay out balances.

The project is **gradual and cumulative**. Each version applies the topic of its session and keeps the concepts from all previous sessions. Every version is in its own folder and can be run separately.

Sessions 03 to 12 are terminal programs. In Session 13, EcoCycle becomes a desktop application built with Java Swing. In Session 14, it is rebuilt with JavaFX, and its data is stored in PostgreSQL.

![EcoCycle home page, Session 13](src/project_ecocycle/pertemuan_13/screenshot/02-Beranda.png)

The two desktop versions look alike on purpose, so that you can compare how the same interface is written in Swing and in JavaFX:

| Part | Java Swing (Session 13) | JavaFX (Session 14) |
|---|---|---|
| Colors and fonts | Java code in the `gaya` package | One CSS file |
| Page layout | Layout Managers in Java code | FXML files |
| Tables | `JTable` | `TableView` |
| Monthly chart | Drawn with `Graphics2D` | `BarChart` component |
| Storage | Collections in memory, lost when the application closes | PostgreSQL, stored permanently |

### Project Versions

| Session | What Was Built | Concept Added | Status |
|---|---|---|---|
| [03](src/project_ecocycle/pertemuan_03/) | First version with a main menu | Control statements | ✅ |
| [04](src/project_ecocycle/pertemuan_04/) | The program is split into methods | Functions and parameters | ✅ |
| [05](src/project_ecocycle/pertemuan_05/) | Deposit data moves into its own class | Encapsulation | ✅ |
| [06](src/project_ecocycle/pertemuan_06/) | Separate classes for paper and plastic deposits | Encapsulation in a case study | ✅ |
| [07](src/project_ecocycle/pertemuan_07/) | Managing deposit objects in memory | Memory management | ✅ |
| [08](src/project_ecocycle/pertemuan_08/) | PET bottles are added as a type of plastic | Inheritance | ✅ |
| [09](src/project_ecocycle/pertemuan_09/) | Stronger class structure | Multilevel inheritance and interfaces | ✅ |
| [10](src/project_ecocycle/pertemuan_10/) | Different deposits are handled through one type | Polymorphism | ✅ |
| [11](src/project_ecocycle/pertemuan_11/) | Invalid input no longer stops the program | Exception handling | ✅ |
| [12](src/project_ecocycle/pertemuan_12/) | Customers, waste catalog, queue, and deposit history | Collections Framework | ✅ |
| [13](src/project_ecocycle/pertemuan_13/) | Desktop application with forms, tables, and charts | Java GUI (Swing) | ✅ |
| [14](src/project_ecocycle/pertemuan_14/) | Desktop application with permanent storage | JavaFX and PostgreSQL | ✅ |

---

## 📖 Glossary

These Indonesian words appear in the folder names, the code, and the application:

| Indonesian | English | Indonesian | English |
|---|---|---|---|
| `pertemuan` | session | `nasabah` | customer |
| `materi` | lesson material | `setoran` | deposit |
| `contoh` | example | `jenis sampah` | type of waste |
| `kuis` | quiz | `berat` | weight |
| `instalasi` | installation | `harga` | price |
| `tampilan` | display, user interface | `saldo` | balance |
| `gaya` | style | `penarikan` | withdrawal |
| `beranda` | home page | `penjemputan` | pickup |
| `tambah` | add | `antrean` | queue |
| `ubah` | edit | `daur ulang` | recycling |
| `hapus` | delete | `laporan` | report |

---

## 🛠️ Tools

| Tool | Used For |
|---|---|
| Java JDK 25 | Compiling and running Java programs |
| Visual Studio Code | Writing and managing the source code |
| Extension Pack for Java | Java support in Visual Studio Code |
| Apache Maven | Managing libraries and running the JavaFX projects in Session 14 and EcoCycle 14 |
| JavaFX 25 | Building desktop applications, downloaded automatically by Maven |
| PostgreSQL 17 | Storing the data of EcoCycle 14 permanently |
| Git and GitHub | Managing and publishing the source code |

Setup guides, in Indonesian:

- [Java and Visual Studio Code](src/pertemuan_01/instalasi/README.md)
- [Apache Maven and JavaFX](src/pertemuan_14/00_instalasi/README.md), needed for Session 14
- [PostgreSQL for EcoCycle](src/project_ecocycle/pertemuan_14/README.md#-kapan-harus-membuka-postgresql), needed for EcoCycle 14

---

## 📁 Repository Structure

```text
Belajar Java/
├── .github/
│   └── workflows/                Publishes the website automatically
│
├── docs/                         Lab reports and assignments in PDF format
│   ├── pertemuan01/
│   ├── pertemuan02/
│   ├── pertemuan03/
│   ├── pertemuan04/
│   ├── pertemuan05/
│   ├── pertemuan06/
│   ├── pertemuan07/
│   ├── pertemuan08/
│   ├── pertemuan09/
│   ├── pertemuan10/
│   ├── pertemuan11/
│   ├── pertemuan12/
│   ├── pertemuan13/
│   └── pertemuan14/
│
├── src/
│   ├── pertemuan_01/             Introduction to OOP
│   ├── pertemuan_02/             Data types, variables, methods, and expressions
│   ├── pertemuan_03/             Control statements and loops
│   ├── pertemuan_04/             Functions, parameters, and arrays
│   ├── pertemuan_05/             Encapsulation (concept)
│   ├── pertemuan_06/             Encapsulation (case study)
│   ├── pertemuan_07/             Memory management
│   ├── pertemuan_08/             Inheritance (basics and case study)
│   ├── pertemuan_09/             Inheritance (in detail)
│   ├── pertemuan_10/             Polymorphism
│   ├── pertemuan_11/             Exception handling
│   ├── pertemuan_12/             Collections Framework
│   ├── pertemuan_13/             Java Swing
│   ├── pertemuan_14/             JavaFX, a Maven project
│   └── project_ecocycle/         The EcoCycle project, one folder for each version
│       ├── pertemuan_03/         Control statements
│       ├── pertemuan_04/         Methods and parameters
│       ├── pertemuan_05/         Encapsulation
│       ├── pertemuan_06/         Setters, getters, and a first subclass
│       ├── pertemuan_07/         Memory management
│       ├── pertemuan_08/         Inheritance
│       ├── pertemuan_09/         Multilevel inheritance and interfaces
│       ├── pertemuan_10/         Polymorphism
│       ├── pertemuan_11/         Exception handling
│       ├── pertemuan_12/         Collections Framework
│       ├── pertemuan_13/         Java Swing desktop application
│       ├── pertemuan_14/         JavaFX and PostgreSQL, a separate Maven project
│       └── README.md             How to run each version
│
├── web/                          Source of the interactive website
│   ├── alat/                     Java programs that build the website
│   ├── aset/                     Styles, scripts, map, and fonts
│   ├── demo/                     Programs that are played line by line
│   ├── materi/                   Lesson pages and quizzes
│   ├── index.html                Template of the home page
│   ├── materi.html               Template of the lesson pages
│   └── README.md                 How the website works
│
├── .gitignore                    Files that Git should ignore
├── README.en.md                  This page
└── README.md                     The Indonesian version
```

Each session folder has its own `README.md`. Depending on the topic, it may also contain `contoh/` or `materi/` for examples and `kuis/` or `quiz/` for exercises.

---

## 🎯 Goals

1. Provide Java learning material in a clear order, from the basics to a desktop application with a database.
2. Explain the fundamentals of Java and Object-Oriented Programming.
3. Provide code examples based on the course material.
4. Provide exercises, quizzes, and assignments for practice.
5. Apply every topic in a real project, EcoCycle.
6. Document the 14 sessions so that they can be used again as a reference.

---

## 👨‍💻 Author

**Ilham Firmansyah**

GitHub: [@illhammf](https://github.com/illhammf)

---

*Learning Java, Understanding OOP, and Building Something Useful.*
