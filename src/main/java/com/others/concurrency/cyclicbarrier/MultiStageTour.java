package com.others.concurrency.cyclicbarrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

// https://www.google.com/search?q=what+is+CyclicBarrier+in+java+explained&rlz=1C5CHFA_enUS908US908&oq=what+is+CyclicBarrier+in+java+explained&gs_lcrp=EgZjaHJvbWUyCQgAEEUYORigATIHCAEQIRigAdIBCTExOTgzajBqN6gCALACAA&sourceid=chrome&source=chrome.ob&ie=UTF-8#fpstate=ive&vld=cid:d29354d3-9d0a-40cd-87e9-ab8d212d89e5_b301d065,vid:jeqcI8tydqg,st:0
public class MultiStageTour {
    private static final int NUMBER_OF_TOURISTS = 5;
    private static final int NUMBER_OF_STAGES = 3;
    private static final CyclicBarrier barrier = new CyclicBarrier(NUMBER_OF_TOURISTS, () -> {
        System.out.println("All tourists are at the stage. Tour guide starts speaking.");
    });

    static void main() {
        for (int i = 1; i <= NUMBER_OF_TOURISTS; i++) {
            Thread touristThread = new Thread(new Tourist(i));
            touristThread.start();
        }
    }

    static class Tourist implements Runnable {
        private final int touristId;

        public Tourist(int touristId) {
            this.touristId = touristId;
        }

        @Override
        public void run() {
            for (int i = 0; i < NUMBER_OF_STAGES; i++) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Tourist " + touristId + " arrives at Stage " + (i + 1));

                try {
                    barrier.await();
                    System.out.println("Tourist " + touristId + " arrived at the stage.");
                } catch (InterruptedException | BrokenBarrierException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
