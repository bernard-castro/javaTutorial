package com.others.concurrency.threadfactory;

public class Demo {

    public void execute() {
        SomeThreadFactory factory = new SomeThreadFactory("SomeThreadFactory");
        for (int i = 0; i < 10; i++) {
            Thread t = factory.newThread(new Task());
            t.start();
        }
    }

}