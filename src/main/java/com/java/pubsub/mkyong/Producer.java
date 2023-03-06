//package com.java.pubsub.mkyong;
//
//import java.util.concurrent.BlockingQueue;
//import java.util.concurrent.PriorityBlockingQueue;
//
//public class Producer implements Runnable {
//
//    private final BlockingQueue<Integer> integerBlockingQueue;
//    private final PriorityBlockingQueue<Integer> integerPriorityBlockingQueue;
//
//    public Producer(BlockingQueue<Integer> integerBlockingQueue) {
//        this.integerBlockingQueue = integerBlockingQueue;
//    }
//
//    @Override
//    public void run() {
//
//        try {
//            process();
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//
//    }
//
//    private void process() throws InterruptedException {
//
//        // Put 20 ints into Queue
//        for (int i = 0; i < 20; i++) {
//            System.out.println("[Producer] Put : " + i);
//            integerBlockingQueue.put(i);
//            System.out.println("[Producer] Queue remainingCapacity : " + integerBlockingQueue.remainingCapacity());
//            Thread.sleep(100);
//        }
//
//    }
//
//}