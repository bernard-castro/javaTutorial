package com.company.hackerrank.java.advanced;

class Singleton {

    private static Singleton singleton;

    private Singleton() {
    }

    public synchronized static Singleton getSingleInstance() {
        if (Singleton.singleton == null) {
            Singleton.singleton = new Singleton();
        }
        return singleton;
    }

}
