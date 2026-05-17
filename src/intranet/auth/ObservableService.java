package intranet.auth;

import intranet.users.User;

import java.util.ArrayList;
import java.util.List;

public abstract class ObservableService {
    private final List<ActionObserver> observers = new ArrayList<>();

    public void addObserver(ActionObserver observer) {
        observers.add(observer);
    }

    protected void notifyObservers(String action, User user) {
        observers.forEach(observer -> observer.onAction(action, user));
    }
}
