package ObserverPattern;

import java.util.ArrayList;
import java.util.List;

interface StockObserver {
    void priceChanged(String stockName, double price);
}

class Stock {
    private String name;
    private double price;
    private List<StockObserver> observers = new ArrayList<>();
    public Stock(String name, double price) { this.name=name; this.price=price; }
    public void addObserver(StockObserver o) { observers.add(o); }
    public void removeObserver(StockObserver o) { observers.remove(o); }
    public void setPrice(double price) {
        this.price = price;
        notifyObservers();
    }
    private void notifyObservers() {
        for(StockObserver o : observers) o.priceChanged(name, price);
    }
}

class Investor implements StockObserver {
    private String name;
    public Investor(String name){ this.name = name; }
    public void priceChanged(String stock, double price){
        System.out.println(name + " notified: " + stock + " new price = " + price);
    }
}

public class ObserverDemo5 {
    public static void main(String[] args) {
        Stock apple = new Stock("APPLE", 150);
        apple.addObserver(new Investor("Investor1"));
        apple.addObserver(new Investor("Investor2"));

        apple.setPrice(155);
        apple.setPrice(160);
    }
}
