import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        // Langkah 2: membuat beberapa object bertipe Book
        Book book1 = new Book("1234", "Dasar Pemrograman");
        Book book2 = new Book("7145", "Hafalan Shalat Delisa");
        Book book3 = new Book("3562", "Muhammad Al-Fatih");

        // Langkah 3: instansiasi Stack of Book lalu tambahkan dengan push()
        Stack<Book> books = new Stack<>();
        books.push(book1);
        books.push(book2);
        books.push(book3);

        // Langkah 4: peek() mengembalikan elemen teratas TANPA menghapusnya
        Book temp = books.peek();
        // Langkah 5: pengecekan (temp != null) untuk menghindari NullPointerException
        // jika stack ternyata kosong (peek/pop akan bernilai null)
        if (temp != null) {
            System.out.println(temp.toString());
        }

        // pop() mengembalikan elemen teratas SEKALIGUS menghapusnya dari stack
        Book temp2 = books.pop();
        if (temp2 != null) {
            System.out.println(temp2.toString());
        }

        // Langkah 6: looping untuk mencetak seluruh data buku pada stack
        // (urutan dari elemen paling bawah ke paling atas)
        for (Book book : books) {
            System.out.println(book.toString());
        }

        // Langkah 7: mencetak stack secara langsung untuk debugging
        System.out.println(books);

        // Langkah 8: pencarian elemen pada stack dengan search().
        // search() mengembalikan posisi elemen dihitung dari PUNCAK stack (mulai 1),
        // atau -1 jika elemen tidak ditemukan.
        System.out.println(books.search(book1));
    }
}
