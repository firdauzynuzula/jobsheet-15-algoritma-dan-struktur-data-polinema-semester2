# Penjelasan Praktikum — Jobsheet 15 (Collection)

**Mata Kuliah:** Algoritma dan Struktur Data
**Topik:** Java Collection Framework (ArrayList, Stack, TreeSet, Sorting)

## Tujuan Praktikum
Setelah melakukan praktikum ini, mahasiswa mampu:
1. Memahami manfaat **Java Collection Framework (JCF)**.
2. Mengimplementasikan class-class dalam JCF sesuai kasus.

## Apa itu Java Collection Framework?
Java Collection Framework adalah sekumpulan class dan interface bawaan Java (berada di package `java.util`) yang menyediakan implementasi siap pakai dari berbagai struktur data (list, stack, queue, set, map, dll). Dengan JCF kita tidak perlu lagi membuat struktur data dari nol (seperti pada jobsheet-jobsheet sebelumnya) — cukup memanggil method yang sudah disediakan.

## Daftar File
| File | Praktikum | Struktur Data |
|------|-----------|---------------|
| `Customer.java` | Persiapan | class objek (POJO) |
| `Book.java` | Persiapan | class objek (POJO) |
| `DemoArrayList.java` | 13.3 | `ArrayList` (list dinamis) |
| `StackDemo.java` | 13.4 | `Stack` (tumpukan / LIFO) |
| `TreeSetDemo.java` | 13.5 | `TreeSet` (binary search tree) |
| `SortingDemo.java` | 13.6 | Pengurutan data |

> Catatan: seluruh file berada pada **default package** (tanpa deklarasi `package`) dan satu folder yang sama, sehingga `DemoArrayList`/`SortingDemo` dapat mengakses class `Customer`, dan `StackDemo` dapat mengakses class `Book`.

### Cara Compile & Run
```bash
javac *.java
java DemoArrayList
java StackDemo
java TreeSetDemo
java SortingDemo
```

---

## Persiapan — Class `Customer` dan `Book`

Sebelum mencoba class-class JCF, kita membuat dua class objek sederhana yang akan menjadi *isi* dari collection.

### `Customer.java`
```java
public class Customer {
    public int id;
    public String name;

    public Customer() { }

    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return " ID: " + this.id + " Nama: " + this.name;
    }
}
```

### `Book.java`
```java
public class Book {
    public String isbn;
    public String title;

    public Book() { }

    public Book(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
    }

    public String toString() {
        return "ISBN: " + this.isbn + " Title: " + this.title;
    }
}
```

**Penjelasan:**
- Tiap class memiliki **dua konstruktor**: konstruktor kosong (*default*) dan konstruktor berparameter untuk mengisi atribut sekaligus.
- Method **`toString()`** di-*override* agar ketika object dicetak (`System.out.println(object)`), yang tampil adalah teks yang mudah dibaca (mis. `ID: 1 Nama: Zakia`), bukan alamat memori seperti `Customer@1b6d3586`. Method ini sangat berguna untuk **debugging**, dan akan dimanfaatkan berkali-kali pada praktikum di bawah.

---

## Praktikum 13.3 — Implementasi `ArrayList`

**`ArrayList`** adalah class JCF yang menyediakan struktur data mirip array, tetapi **ukurannya dinamis** (bisa bertambah/berkurang otomatis).

### Kode (`DemoArrayList.java`)
```java
import java.util.ArrayList;

public class DemoArrayList {
    public static void main(String[] args) {
        // Langkah 2: instansiasi ArrayList of Customer dengan size awal 2
        ArrayList<Customer> customers = new ArrayList<>(2);

        Customer customer1 = new Customer(1, "Zakia");
        Customer customer2 = new Customer(5, "Budi");

        customers.add(customer1);
        customers.add(customer2);

        // Langkah 4: menambahkan object melebihi kapasitas awal
        customers.add(new Customer(4, "Cica"));

        // Langkah 6: menambahkan object pada index tertentu
        customers.add(2, new Customer(100, "Rosa"));

        // Langkah 8: posisi (index) object dengan indexOf()
        System.out.println(customers.indexOf(customer2));

        // Langkah 9: mengambil object pada index tertentu dengan get()
        Customer customer = customers.get(1);
        System.out.println(customer.name);
        customer.name = "Budi Utomo";

        // Langkah 11: menambahkan sekumpulan object sekaligus dengan addAll()
        ArrayList<Customer> newCustomers = new ArrayList<>();
        newCustomers.add(new Customer(201, "Della"));
        newCustomers.add(new Customer(202, "Victor"));
        newCustomers.add(new Customer(203, "Sarah"));
        customers.addAll(newCustomers);

        // Langkah 3: mencetak seluruh data dengan foreach
        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        // Langkah 12: mencetak collection langsung (memanfaatkan toString)
        System.out.println(customers);
    }
}
```

### Penjelasan tiap langkah
- **`new ArrayList<>(2)`** — angka `2` adalah *initial capacity* (kapasitas awal), **bukan** batas maksimum.
- **`add(object)`** — menambahkan object di **akhir** list.
- **`add(index, object)`** — menyisipkan object pada index tertentu; elemen setelahnya bergeser ke kanan.
- **`indexOf(object)`** — mengembalikan index (posisi) dari sebuah object.
- **`get(index)`** — mengembalikan object pada index tertentu. Karena yang dikembalikan adalah *referensi*, mengubah `customer.name` ikut mengubah data di dalam list.
- **`addAll(collection)`** — menambahkan seluruh elemen dari collection lain sekaligus.

### Output Program
```text
1
Budi
 ID: 1 Nama: Zakia
 ID: 5 Nama: Budi Utomo
 ID: 100 Nama: Rosa
 ID: 4 Nama: Cica
 ID: 201 Nama: Della
 ID: 202 Nama: Victor
 ID: 203 Nama: Sarah
[ ID: 1 Nama: Zakia,  ID: 5 Nama: Budi Utomo,  ID: 100 Nama: Rosa,  ID: 4 Nama: Cica,  ID: 201 Nama: Della,  ID: 202 Nama: Victor,  ID: 203 Nama: Sarah]
```

### Jawaban Pertanyaan pada Jobsheet
- **Apakah object dapat ditambahkan meskipun melebihi kapasitas?** → **Ya.** Berbeda dengan array biasa, `ArrayList` berukuran dinamis; saat kapasitas penuh ia otomatis memperbesar kapasitas internalnya.
- **Object baru ditambahkan di awal, tengah, atau akhir?** → Di **akhir** collection (ketika memakai `add(object)` tanpa index).
- **Index `ArrayList` dimulai dari 0 atau 1?** → Dimulai dari **0** (`get(1)` mengembalikan elemen ke-dua, yaitu "Budi").
- **Apakah `ArrayList` dapat diinstansiasi tanpa menentukan size?** → **Bisa.** Cukup `new ArrayList<>()`. Penentuan size awal hanya bersifat optimasi, tidak wajib.

---

## Praktikum 13.4 — Implementasi `Stack`

**`Stack`** adalah struktur data **tumpukan** dengan prinsip **LIFO** (*Last In, First Out*) — elemen yang terakhir masuk adalah yang pertama keluar, seperti tumpukan piring.

### Kode (`StackDemo.java`)
```java
import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        Book book1 = new Book("1234", "Dasar Pemrograman");
        Book book2 = new Book("7145", "Hafalan Shalat Delisa");
        Book book3 = new Book("3562", "Muhammad Al-Fatih");

        Stack<Book> books = new Stack<>();
        books.push(book1);
        books.push(book2);
        books.push(book3);

        Book temp = books.peek();           // melihat elemen teratas (tidak menghapus)
        if (temp != null) {
            System.out.println(temp.toString());
        }

        Book temp2 = books.pop();           // mengambil + menghapus elemen teratas
        if (temp2 != null) {
            System.out.println(temp2.toString());
        }

        for (Book book : books) {           // mencetak isi stack
            System.out.println(book.toString());
        }

        System.out.println(books);          // mencetak stack langsung (debugging)

        System.out.println(books.search(book1)); // mencari posisi elemen dari puncak
    }
}
```

### Penjelasan method
- **`push(object)`** — menambahkan elemen ke **puncak** stack.
- **`peek()`** — mengembalikan elemen puncak **tanpa menghapus**.
- **`pop()`** — mengembalikan elemen puncak **sekaligus menghapusnya**.
- **`search(object)`** — mencari elemen, mengembalikan jaraknya dari **puncak** (puncak = posisi 1), atau `-1` bila tidak ditemukan.

### Output Program
```text
ISBN: 3562 Title: Muhammad Al-Fatih
ISBN: 3562 Title: Muhammad Al-Fatih
ISBN: 1234 Title: Dasar Pemrograman
ISBN: 7145 Title: Hafalan Shalat Delisa
[ISBN: 1234 Title: Dasar Pemrograman, ISBN: 7145 Title: Hafalan Shalat Delisa]
2
```
Perhatikan bahwa `peek()` dan `pop()` sama-sama mengembalikan **"Muhammad Al-Fatih"** (elemen terakhir yang di-`push` → bukti prinsip **LIFO**). Setelah `pop()`, buku tersebut hilang dari stack, sehingga loop hanya mencetak dua buku tersisa.

### Jawaban Pertanyaan pada Jobsheet
- **Mengapa perlu ada pengecekan `(temp != null)`?** → Karena pada stack yang **kosong**, `peek()`/`pop()` bisa bernilai `null`. Jika kita langsung memanggil `temp.toString()` tanpa pengecekan, program akan melempar **`NullPointerException`**. Pengecekan ini membuat program lebih aman.
- **Bagaimana cara mencari elemen pada stack?** → Gunakan method **`search(object)`**. Pada contoh, setelah `book3` di-`pop`, isi stack dari puncak adalah `book2`(posisi 1), lalu `book1`(posisi 2), sehingga `books.search(book1)` mengembalikan **`2`**.

---

## Praktikum 13.5 — Implementasi `TreeSet`

**`TreeSet`** mengimplementasikan **binary search tree**. Karakteristik utamanya:
1. **Otomatis terurut** (ascending) setiap kali data ditambahkan.
2. **Tidak menyimpan duplikat** (set = himpunan, tiap elemen unik).

### Kode (`TreeSetDemo.java`)
```java
import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<String> fruits = new TreeSet<>();

        fruits.add("Mangga");
        fruits.add("Apel");
        fruits.add("Jeruk");
        fruits.add("Jambu");

        for (String temp : fruits) {
            System.out.println(temp);
        }

        System.out.println("First: " + fruits.first());
        System.out.println("Last: " + fruits.last());

        fruits.remove("Jeruk");
        System.out.println("Setelah remove " + fruits);

        fruits.pollFirst();
        System.out.println("Setelah poll first " + fruits);

        fruits.pollLast();
        System.out.println("Setelah poll last " + fruits);
    }
}
```

### Output Program
```text
Apel
Jambu
Jeruk
Mangga
First: Apel
Last: Mangga
Setelah remove [Apel, Jambu, Mangga]
Setelah poll first [Jambu, Mangga]
Setelah poll last [Jambu]
```

### Jawaban Pertanyaan pada Jobsheet
- **Mengapa urutan yang ditampilkan berbeda dengan urutan penambahan?** → Karena `TreeSet` adalah struktur **binary search tree** yang selalu menjaga datanya dalam keadaan **terurut secara natural** (untuk `String` berarti urut abjad: Apel, Jambu, Jeruk, Mangga). Urutan input (Mangga, Apel, Jeruk, Jambu) diabaikan.
- **Apa yang dilakukan method `first()`, `last()`, `remove()`, `pollFirst()`, dan `pollLast()`?**

| Method | Fungsi |
|--------|--------|
| `first()` | Mengembalikan elemen **terkecil** (paling depan) — tidak menghapus. |
| `last()` | Mengembalikan elemen **terbesar** (paling belakang) — tidak menghapus. |
| `remove(x)` | Menghapus elemen tertentu (`"Jeruk"`). |
| `pollFirst()` | Mengambil **sekaligus menghapus** elemen pertama/terkecil (`"Apel"`). |
| `pollLast()` | Mengambil **sekaligus menghapus** elemen terakhir/terbesar (`"Mangga"`). |

---

## Praktikum 13.6 — Sorting (Pengurutan Data)

Selain pencarian, JCF juga menyediakan fasilitas **pengurutan** data. Ada dua cara tergantung tipe data yang diurutkan.

### Kode (`SortingDemo.java`)
```java
import java.util.ArrayList;
import java.util.Collections;

public class SortingDemo {
    public static void main(String[] args) {
        // CARA 1: mengurutkan data primitif / String
        ArrayList<String> daftarSiswa = new ArrayList<>();
        daftarSiswa.add("Zainab");
        daftarSiswa.add("Andi");
        daftarSiswa.add("Rara");
        Collections.sort(daftarSiswa);
        System.out.println(daftarSiswa);

        // CARA 2: mengurutkan collection of objects berdasarkan atribut tertentu
        ArrayList<Customer> customers = new ArrayList<>();
        customers.add(new Customer(1, "Zakia"));
        customers.add(new Customer(5, "Budi"));
        customers.add(new Customer(4, "Cica"));
        customers.add(new Customer(100, "Rosa"));

        customers.sort((c1, c2) -> c1.name.compareTo(c2.name));
        System.out.println(customers);
    }
}
```

### Penjelasan
- **Cara 1 — `Collections.sort(list)`**: dipakai untuk data bertipe primitif/`String`. Java sudah tahu cara membandingkannya secara natural (`String` → alfabetis, angka → dari kecil ke besar).
- **Cara 2 — `list.sort(Comparator)`**: untuk **collection of objects**, kita **wajib menentukan** atribut mana yang menjadi dasar pengurutan. Di sini digunakan ekspresi *lambda* `(c1, c2) -> c1.name.compareTo(c2.name)` yang berarti "urutkan berdasarkan atribut `name` secara alfabetis".

> Kedua cara ini juga bisa dipakai untuk mengurutkan collection lain yang **tidak** otomatis terurut (seperti `ArrayList` atau `Stack`), berbeda dengan `TreeSet` yang sudah terurut otomatis.

### Output Program
```text
[Andi, Rara, Zainab]
[ ID: 5 Nama: Budi,  ID: 4 Nama: Cica,  ID: 100 Nama: Rosa,  ID: 1 Nama: Zakia]
```
`daftarSiswa` terurut alfabetis (Andi, Rara, Zainab), dan `customers` terurut berdasarkan **nama** (Budi, Cica, Rosa, Zakia) — bukan berdasarkan `id`.

---

## Ringkasan

| Struktur Data | Urut Otomatis? | Boleh Duplikat? | Akses by Index? | Prinsip Khas |
|---------------|:--------------:|:---------------:|:---------------:|--------------|
| `ArrayList` | ❌ | ✔️ | ✔️ (`get`) | List dinamis |
| `Stack` | ❌ | ✔️ | terbatas | LIFO (`push`/`pop`/`peek`) |
| `TreeSet` | ✔️ (ascending) | ❌ | ❌ | Binary Search Tree |

- **`ArrayList`** → cocok bila butuh list yang fleksibel dan akses cepat lewat index.
- **`Stack`** → cocok untuk kasus LIFO (undo/redo, history, pemanggilan fungsi).
- **`TreeSet`** → cocok bila data harus selalu unik dan terurut.
- **Sorting** → `Collections.sort()` untuk tipe primitif/String; `list.sort(Comparator)` untuk objek (tentukan atribut pembanding).

Inti pembelajaran jobsheet ini: **dengan Java Collection Framework, struktur data yang sebelumnya dibuat manual kini tersedia siap pakai** dengan method-method bawaan yang teruji dan efisien.
