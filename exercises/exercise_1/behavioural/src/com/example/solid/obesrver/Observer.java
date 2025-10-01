package com.example.solid.obesrver;

/**
 * Small, focused abstraction for listening to published results.
 * (Interface Segregation: only the update method needed by observers.)
 */
public interface Observer {
    void update(Result result);
}
