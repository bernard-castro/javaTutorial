package com.java.patterns.singleton;

// Lazy Initialization
public class SimpleSingleton {
    private static SimpleSingleton instance;

    // Private constructor prevents external instantiation
    private SimpleSingleton() {
    }

    public static SimpleSingleton getInstance() {
        if (instance == null) {
            instance = new SimpleSingleton();
        }
        return instance;
    }
}