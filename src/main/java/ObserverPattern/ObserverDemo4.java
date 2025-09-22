package ObserverPattern;

import java.util.ArrayList;
import java.util.List;

interface EmployeeObserver {
    void notifyStatus(String employeeName, String status);
}

class EmployeeSubject {
    private List<EmployeeObserver> observers = new ArrayList<>();
    public void add(EmployeeObserver o) { observers.add(o); }
    public void remove(EmployeeObserver o) { observers.remove(o); }
    public void changeStatus(String employeeName, String status) {
        for(EmployeeObserver o : observers) o.notifyStatus(employeeName, status);
    }
}

class ManagerObserver implements EmployeeObserver {
    public void notifyStatus(String name, String status) {
        System.out.println("Manager notified: " + name + " is now " + status);
    }
}

public class ObserverDemo4 {
    public static void main(String[] args) {
        EmployeeSubject subject = new EmployeeSubject();
        subject.add(new ManagerObserver());

        subject.changeStatus("Alice", "On Leave");
        subject.changeStatus("Bob", "Working Remotely");
    }
}
