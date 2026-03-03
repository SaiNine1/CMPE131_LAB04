package Q2_Observer;

public class Customer implements IProductObserver {
    private String name;

    public Customer(String name) {
        this.name = name;
    }

    @Override
    public void update(String productName, boolean isAvailable) {
        if (isAvailable) {
            System.out.println("Hello " + name + ", the product " + productName + " is now in stock!");
        } else {
            System.out.println("Hello " + name + ", the product " + productName + " is out of stock.");
        }
    }

}
