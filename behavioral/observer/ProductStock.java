package behavioral.observer;
import java.util.ArrayList;
import java.util.List;

public class ProductStock implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private String message;
    @Override
    public void addObserver(Observer o) {
        observers.add(o);
    }
    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }
    public void setStock(String msg) {
        this.message = msg;
        notifyObservers();
    }
    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(message);
        }
    }
}
