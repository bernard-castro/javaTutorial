package com.apple.multithread;

public class TaskOneZero implements Runnable {
    private int max;
    private Printer10 print;
    private boolean isOne;

    public TaskOneZero(int max, Printer10 print, boolean isOne) {
        super();
        this.max = max;
        this.print = print;
        this.isOne = isOne;
    }

    public static void main(String... args) {
        Printer10 print = new Printer10();
        Thread t1 = new Thread(new TaskOneZero(10, print, false), "One");
        Thread t2 = new Thread(new TaskOneZero(10, print, true), "Zero");
        t1.start();
        t2.start();
    }

    @Override
    public void run() {
        int number = 0;
        while (number <= max) {
            if (isOne) {
                print.printOne();
            } else {
                print.printZero();
            }
            number++;
        }
    }
}

class Printer10 {

    private volatile boolean isOne;

    synchronized void printOne() {
        while (isOne) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.print("1");
        isOne = true;
        notify();
    }

    synchronized void printZero() {
        while (!isOne) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.print("0");
        isOne = false;
        notify();
    }

}