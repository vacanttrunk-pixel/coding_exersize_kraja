package com.example.solid.obesrver;


import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Objects;

/**
 * Concrete Subject (publisher).
 * - Depends on abstractions (ResultObserver) -> Dependency Inversion
 * - Open for extension: new observers can be added without modifying this class (OCP)
 */
public class ResultPublisher {
    private final List<ResultObserver> observers = new CopyOnWriteArrayList<>();
    private Result lastResult;

    public void registerObserver(ResultObserver observer) {
        Objects.requireNonNull(observer, "observer");
        observers.add(observer);
        System.out.println("[ResultPublisher] Registered: " + observer.observerId());
    }

    public void removeObserver(ResultObserver observer) {
        observers.remove(observer);
        System.out.println("[ResultPublisher] Removed: " + (observer == null ? "null" : observer.observerId()));
    }

    /**
     * Publish results. Each observer is invoked, exceptions in one observer
     * won't stop notification of others (defensive programming).
     */
    public void publish(Result result) {
        Objects.requireNonNull(result, "result");
        this.lastResult = result;
        System.out.println("[ResultPublisher] Publishing: " + result.getExamName() + " at " + result.getPublishedAt());
        for (ResultObserver o : observers) {
            try {
                o.update(result);
            } catch (Exception ex) {
                System.err.println("[ResultPublisher] Observer failed: " + o.observerId() + " -> " + ex.getMessage());
                // don't rethrow; continue notifying others
            }
        }
    }

    public Result getLastResult() {
        return lastResult;
    }
}