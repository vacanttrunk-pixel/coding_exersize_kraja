package com.example.solid.obesrver;


import java.util.List;
import java.util.Objects;

/**
 * Concrete observer simulating sending SMS messages.
 * Keeps only the sending responsibility here.
 * In real systems, you would inject an SmsService interface (DIP) instead of printing.
 */
public class SMSNotifierObserver implements ResultObserver {
    private final List<String> phoneNumbers;

    public SMSNotifierObserver(List<String> phoneNumbers) {
        this.phoneNumbers = Objects.requireNonNull(phoneNumbers, "phoneNumbers");
    }

    @Override
    public void update(Result result) {
        for (String phone : phoneNumbers) {
            System.out.println("[SMSNotifier] Sending to " + phone + ": " + result.getExamName() + " published at " + result.getPublishedAt());
        }
    }

    @Override
    public String observerId() {
        return "SMSNotifier";
    }
}