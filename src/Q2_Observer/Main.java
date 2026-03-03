package Q2_Observer;

public class Main {
    public static void main(String[] args) {
        store appleStore = new store("IPhone 16");
        Customer customer1 = new Customer("Alice");
        Customer customer2 = new Customer("Bob");
        appleStore.subscribe(customer1);
        appleStore.subscribe(customer2);
        appleStore.setAvailability(true);
        appleStore.unsubscribe(customer2);
        appleStore.setAvailability(false);
    }
}
