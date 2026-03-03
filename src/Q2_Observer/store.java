package Q2_Observer;
import java.util.ArrayList;
import java.util.List;  

public class store implements IProductSubject {
    private String productName;
    private boolean inStock;
    private List<IProductObserver> observers;

    public store(String productName) {
        this.productName = productName;
        this.inStock = false;
        this.observers = new ArrayList<>();
    }

    public void setAvailability(boolean available) {
        this.inStock = available;
        System.out.println("\n[Store Update] " + productName + 
            " availability changed to: " + available);
        notifyObservers();
    }

    @Override
    public void subscribe(IProductObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println("A customer has subscribed for " + 
                productName + " updates.");
        }
    }

    @Override
    public void unsubscribe(IProductObserver observer) {
        observers.remove(observer);
        System.out.println("A customer has unsubscribed from " + 
            productName + " updates.");
    }

    @Override
    public void notifyObservers() {
        for (IProductObserver observer : observers) {
            observer.update(productName, inStock);
        }
    }

}
