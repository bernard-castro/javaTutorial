package com.java.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RunnableExample {

    private static ExecutorService executorService;

    public static void main(String[] args) {
        executeTask();
    }

    private static void executeTask() {
        executorService= Executors.newSingleThreadExecutor();

        EventLoggingTask task = new EventLoggingTask();

        Future future = executorService.submit(task);

        executorService.shutdown();
    }
}

class EventLoggingTask implements  Runnable{
    private Logger logger = LoggerFactory.getLogger(EventLoggingTask.class);

    @Override
    public void run() {

        String messge="Message read from the event queue";
        logger.info("Message read from event queue is "+messge);
    }
}

/*
public interface Runnable {
    public void run();
}
*/
