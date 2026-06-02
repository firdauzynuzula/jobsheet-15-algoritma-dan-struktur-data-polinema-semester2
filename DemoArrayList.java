import java.util.ArrayList;

public class DemoArrayList {
    public static void main(String[] args) {
        // Langkah 2: instansiasi ArrayList of Customer dengan size awal 2,
        // lalu tambahkan dua object customer dengan method add()
        ArrayList<Customer> customers = new ArrayList<>(2);

        Customer customer1 = new Customer(1, "Zakia");
        Customer customer2 = new Customer(5, "Budi");

        customers.add(customer1);
        customers.add(customer2);

        // Langkah 4: menambahkan object meskipun sudah melebihi kapasitas awal (2).
        // Object baru selalu ditambahkan di AKHIR collection.
        customers.add(new Customer(4, "Cica"));

        // Langkah 6: menambahkan object pada index tertentu (index ke-2).
        // Index pada ArrayList dimulai dari 0.
        customers.add(2, new Customer(100, "Rosa"));

        // Langkah 8: mengetahui posisi (index) suatu object dengan indexOf()
        System.out.println(customers.indexOf(customer2));

        // Langkah 9: mengambil object pada index tertentu dengan get()
        Customer customer = customers.get(1);
        System.out.println(customer.name);
        customer.name = "Budi Utomo";

        // Langkah 11: menambahkan sekumpulan customer sekaligus dengan addAll()
        ArrayList<Customer> newCustomers = new ArrayList<>();
        newCustomers.add(new Customer(201, "Della"));
        newCustomers.add(new Customer(202, "Victor"));
        newCustomers.add(new Customer(203, "Sarah"));

        customers.addAll(newCustomers);

        // Langkah 3: mencetak seluruh data customers dengan foreach
        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        // Langkah 12: karena Customer sudah memiliki toString(), data customers
        // dapat langsung dicetak untuk keperluan debugging
        System.out.println(customers);
    }
}
