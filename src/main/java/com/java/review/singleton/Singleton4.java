package com.java.review.singleton;

import org.junit.runner.notification.RunListener.ThreadSafe;

// The ultimate Thread-safe and efficient singleton pattern in Java
@ThreadSafe
public class Singleton4 {

    private static class SingletonHolder {
        public static Singleton4 instance = new Singleton4();
    }

    public static Singleton4 getInstance() {
        return SingletonHolder.instance;
    }
}