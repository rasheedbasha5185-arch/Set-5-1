package ObserverPattern;

import java.util.ArrayList;
import java.util.List;

interface Observer2 {
    void update(String event);
}

class Subject2 {
    private List<Observer2> observers = new ArrayList<>();
    public void addObserver(Observer2 o) { observers.add(o); }
    public void removeObserver(Observer2 o) { observers.remove(o); }
    public void notifyAllObservers(String event) {
        for (Observer2 o : observers) o.update(event);
    }
}

class EmailObserver implements Observer2 {
    public void update(String event) { System.out.println("Email Alert: " + event); }
}

class SmsObserver implements Observer2 {
    public void update(String event) { System.out.println("SMS Alert: " + event); }
}

public class ObserverDemo2 {
    public static void main(String[] args) {
        Subject2 subject = new Subject2();
        subject.addObserver(new EmailObserver());
        subject.addObserver(new SmsObserver());

        subject.notifyAllObservers("Stock price changed!");
    }
}
