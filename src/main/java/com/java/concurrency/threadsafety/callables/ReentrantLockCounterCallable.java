package com.java.concurrency.threadsafety.callables;

import java.util.concurrent.Callable;

import com.java.concurrency.threadsafety.services.ReentrantLockCounter;

public class ReentrantLockCounterCallable implements Callable<Integer> {

    private final ReentrantLockCounter counter;
    
    public ReentrantLockCounterCallable(ReentrantLockCounter counter) {
        this.counter = counter;
    }
    
    @Override
    public Integer call() throws Exception {
        counter.incrementCounter();
        return counter.getCounter();
    }
}