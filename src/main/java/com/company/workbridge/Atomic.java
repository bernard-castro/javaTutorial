package com.company.workbridge;

import java.util.concurrent.atomic.AtomicInteger;

public final class Atomic {

    private AtomicInteger counter1 = new AtomicInteger();
    private volatile int counter2 = 0;

    public static void main(String[] args) {
        Atomic a = new Atomic();
        System.out.println(a.getNextUniqueIndex1());
        System.out.println(a.getNextUniqueIndex2());
        System.out.println(a.getNextUniqueIndex1());
        System.out.println(a.getNextUniqueIndex2());
    }

    public int getNextUniqueIndex1() {
        return counter1.getAndIncrement();
    }

    public int getNextUniqueIndex2() {
        return counter2++;
    }

}
