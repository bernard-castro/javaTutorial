package com.others.concurrency.executor;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorServiceExample {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // 1. Create a thread pool with 3 threads
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        // 2. Submit a Callable task (returns a value)
        Future<String> future = executorService.submit(() -> {
            Thread.sleep(1000);
            return "Task completed by " + Thread.currentThread().getName();
        });

        // 3. Get the result (this blocks until the task is done)
        System.out.println(future.get());

        // 4. Shutdown the executor to free resources
        executorService.shutdown();
    }
}