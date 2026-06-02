import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        // Langkah 2: instansiasi TreeSet of String lalu tambahkan beberapa nilai
        TreeSet<String> fruits = new TreeSet<>();

        fruits.add("Mangga");
        fruits.add("Apel");
        fruits.add("Jeruk");
        fruits.add("Jambu");

        // Langkah 3: mencetak data dengan looping.
        // Langkah 4: urutan tampil berbeda dengan urutan input karena TreeSet
        // (binary search tree) selalu menyimpan data dalam keadaan TERURUT (ascending).
        for (String temp : fruits) {
            System.out.println(temp);
        }

        // Langkah 5 & 6: method bawaan TreeSet
        System.out.println("First: " + fruits.first()); // nilai terkecil
        System.out.println("Last: " + fruits.last());   // nilai terbesar

        fruits.remove("Jeruk"); // menghapus elemen tertentu
        System.out.println("Setelah remove " + fruits);

        fruits.pollFirst(); // mengambil sekaligus menghapus elemen pertama (terkecil)
        System.out.println("Setelah poll first " + fruits);

        fruits.pollLast(); // mengambil sekaligus menghapus elemen terakhir (terbesar)
        System.out.println("Setelah poll last " + fruits);
    }
}
