import java.util.ArrayList;
import java.util.Collections;

public class SortingDemo {
    public static void main(String[] args) {
        // CARA 1: pengurutan data bertipe primitif / String
        // Gunakan Collections.sort() yang mengurutkan secara natural (ascending)
        ArrayList<String> daftarSiswa = new ArrayList<>();
        daftarSiswa.add("Zainab");
        daftarSiswa.add("Andi");
        daftarSiswa.add("Rara");
        Collections.sort(daftarSiswa);

        System.out.println(daftarSiswa);

        // CARA 2: pengurutan collection of objects berdasarkan atribut tertentu.
        // Karena object punya banyak atribut, kita tentukan dasar pengurutannya
        // melalui Comparator (di sini berdasarkan atribut name).
        ArrayList<Customer> customers = new ArrayList<>();
        customers.add(new Customer(1, "Zakia"));
        customers.add(new Customer(5, "Budi"));
        customers.add(new Customer(4, "Cica"));
        customers.add(new Customer(100, "Rosa"));

        customers.sort((c1, c2) -> c1.name.compareTo(c2.name));

        System.out.println(customers);
    }
}
