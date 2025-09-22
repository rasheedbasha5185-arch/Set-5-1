package ObserverPattern;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

class Subject3 {
    private List<Consumer<String>> observers = new ArrayList<>();
    public void subscribe(Consumer<String> observer) { observers.add(observer); }
    public void notifyObservers(String message) {
        observers.forEach(o -> o.accept(message));
    }
}

public class ObserverDemo3 {
    public static void main(String[] args) {
        Subject3 subject = new Subject3();
        subject.subscribe(msg -> System.out.println("Observer1 received: " + msg));
        subject.subscribe(msg -> System.out.println("Observer2 received: " + msg.toUpperCase()));

        subject.notifyObservers("Hello from Lambda Observers");
    }
}
