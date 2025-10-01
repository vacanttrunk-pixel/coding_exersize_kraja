package com.example.solid.obesrver;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Standalone entrypoint for the Observer use-case.
 * Run as: java -cp out com.example.solid.observer.ObserverMain
 */
public class ObserverMain {
    public static void main(String[] args) {
        System.out.println("=== OBSERVER - Single Package Demo ===");

        // Create publisher
        ResultPublisher publisher = new ResultPublisher();

        // Create observers (domain objects are in same package)
        ResultObserver student = new StudentAppObserver("S100");
        ResultObserver parent  = new ParentsAppObserver("P200", "S100");
        ResultObserver board   = new NoticeBoardObserver("MainHall");
        ResultObserver sms     = new SMSNotifierObserver(Arrays.asList("+911234567890", "+919876543210"));

        // Register observers
        publisher.registerObserver(student);
        publisher.registerObserver(parent);
        publisher.registerObserver(board);
        publisher.registerObserver(sms);

        // Prepare and publish a sample Result
        Map<String, Integer> marks = new HashMap<>();
        marks.put("S100", 90);
        marks.put("S101", 75);
        marks.put("S102", 82);

        Result result = new Result("Operating Systems - Final", marks);
        publisher.publish(result);

        System.out.println("=== OBSERVER demo finished ===");
    }
}
