package com.example.solid.obesrver;

/**
 * Marker / semantic interface — gives domain clarity.
 * Keeps the code readable and allows future expansion of observer capabilities.
 */
public interface ResultObserver extends Observer {
    String observerId();
}