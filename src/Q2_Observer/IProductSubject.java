package Q2_Observer;

public interface IProductSubject {
    void subscribe(IProductObserver observer);
    void unsubscribe(IProductObserver observer);
    void notifyObservers();
}
