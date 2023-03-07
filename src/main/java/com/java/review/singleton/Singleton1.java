package com.java.review.singleton;

// Classic Java Singleton pattern
public class Singleton1 {

    private static Singleton1 instance;

    private Singleton1() {
    }

    // Not thread safe
    public static Singleton1 getInstance1() {
        if (instance == null) {
            instance = new Singleton1();
        }
        return instance;
    }

    // A thread-safe singleton pattern in java using Synchronization
    public synchronized static Singleton1 getInstance2() {
        if (instance == null) {
            instance = new Singleton1();
        }
        return instance;
    }

    // Synchronize the critical code only
    public static Singleton1 getInstance3() {
        if (instance == null) {
            synchronized (Singleton1.class) {
                instance = new Singleton1();
            }
        }
        return instance;
    }

    // Double-checked locking
    public static Singleton1 getInstance4() {
        if (instance == null) {
            synchronized (Singleton1.class) {
                if (instance == null) {
                    instance = new Singleton1();
                }
            }
        }
        return instance;
    }

}