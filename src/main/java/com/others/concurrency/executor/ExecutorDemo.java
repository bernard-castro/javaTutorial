package com.others.concurrency.executor;

import java.util.concurrent.Executor;

public class ExecutorDemo {

    public void execute() {
        Executor executor = new Invoker();
        executor.execute(() -> {
            // task to be performed
        });
    }

    public static void main(String[] args) {
        ExecutorDemo executorDemo = new ExecutorDemo();
        executorDemo.execute();
    }

}