package com.java.review.singleton;

// Thread-safe but not lazy initialized
public class Singleton3 {

    private static volatile Singleton3 instance = new Singleton3();

    private Singleton3() {
    }

    public static Singleton3 getInstance() {
        return instance;
    }
}