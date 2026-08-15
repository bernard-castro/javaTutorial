package com.review.singleton;


import com.google.errorprone.annotations.ThreadSafe;

// The ultimate Thread-safe and efficient singleton pattern in Java
@ThreadSafe
public class Singleton4 {

    public static Singleton4 getInstance() {
        return SingletonHolder.instance;
    }

    private static class SingletonHolder {
        public static Singleton4 instance = new Singleton4();
    }
}