package edu.io.pubsub;

import java.util.ArrayList;
import java.util.List;

public class Publisher<T> {
    private final List<Subscriber<T>> subs = new ArrayList<>();

    public void subscribe(Subscriber<T> sub) {
        if (sub != null) subs.add(sub);
    }

    public void unsubscribe(Subscriber<T> sub) {
        subs.remove(sub);
    }

    public void publish(T data) {
        for (Subscriber<T> sub : subs) {
            try {
                sub.update(data);
            } catch (Exception e) {
                System.out.println("Błąd w subskryberze: " + e.getMessage());
            }
        }
    }
}
