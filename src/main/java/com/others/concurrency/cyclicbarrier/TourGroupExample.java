package com.others.concurrency.cyclicbarrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

/**
 * https://www.google.com/search?q=when+to+use+cyclic+barrier+example+java&rlz=1C5CHFA_enUS908US908&oq=when+to+use+cyclic+barrier&gs_lcrp=EgZjaHJvbWUqBwgDECEYnwUyBggAEEUYOTIHCAEQIRigATIHCAIQIRifBTIHCAMQIRifBdIBCTEwNDY5ajBqN6gCALACAA&sourceid=chrome&source=chrome.ob&ie=UTF-8
 * <p>
 * CyclicBarrier Example: Tour Group
 * <p>
 * Real-World Example: Tour Guide & Tourists
 * <p>
 * Imagine a tour group with 5 tourists traveling by bus. The tour has multiple stops (phases).
 * At each stop, the tourists wander off independently. However, the bus cannot leave for the
 * next destination until all 5 tourists return to the bus.
 * <p>
 * Once everyone arrives, the tour guide performs an action (counts the passengers), and the
 * bus drives to the next stop to repeat the cycle.
 */
public class TourGroupExample {

    static void main(String[] args) {
        int numberOfTourists = 5;

        // The barrier action runs automatically when all threads reach the barrier
        Runnable guideAction = () -> System.out.println("\n[Tour Guide]: All tourists are back! Let's move to the next spot.\n");

        // Initialize the CyclicBarrier for 3 threads and link the barrier action
        CyclicBarrier busBarrier = new CyclicBarrier(numberOfTourists, guideAction);

        // Start tourist threads
        for (int i = 1; i <= numberOfTourists; i++) {
            new Thread(new Tourist("Tourist " + i, busBarrier)).start();
        }
    }

    /**
     * Key Takeaways from the Code
     * 1. barrier.await(): Each thread calls this method when it completes its portion of the
     * work. The thread halts here until the last thread arrives.
     * 2. Barrier Action (Runnable): The optional callback assigned in the constructor runs
     * exactly once after the final thread arrives but before any threads are released. It is
     * executed by the last thread that triggered the barrier.
     * 3. Reusability: Notice how the same busBarrier is used for both Stop A and Stop B
     * without needing a manual reset.
     */
    static class Tourist implements Runnable {
        private final String name;
        private final CyclicBarrier barrier;

        public Tourist(String name, CyclicBarrier barrier) {
            this.name = name;
            this.barrier = barrier;
        }

        @Override
        public void run() {
            try {
                // --- PHASE 1: Exploring Stop A ---
                System.out.println(name + " is exploring Stop A...");
                Thread.sleep((long) (Math.random() * 3000)); // Simulating random activity
                System.out.println(name + " returned to the bus and is waiting.");

                // Thread blocks here until all 5 threads call await()
                barrier.await();

                // --- PHASE 2: Exploring Stop B (Demonstrates Reusability) ---
                System.out.println(name + " is exploring Stop B...");
                Thread.sleep((long) (Math.random() * 3000));
                System.out.println(name + " returned to the bus again and is waiting.");

                // Reusing the exact same barrier instance for the second phase
                barrier.await();

                System.out.println(name + " finished the tour and is going home!");

            } catch (InterruptedException | BrokenBarrierException e) {
                e.printStackTrace();
            }
        }
    }
}
