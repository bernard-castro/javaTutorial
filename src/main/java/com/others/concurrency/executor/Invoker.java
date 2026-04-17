package com.others.concurrency.executor;

import java.util.concurrent.Executor;

public class Invoker implements Executor {

    @Override
    public void execute(Runnable r) {
        System.out.println("Invoker.execute(Runnable)");
        r.run();
    }

}