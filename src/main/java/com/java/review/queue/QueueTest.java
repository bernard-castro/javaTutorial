package com.java.review.queue;

import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class QueueTest {

    public static void main(String args[]) throws InterruptedException {

        Queue<AcknowledgeCall> fifo = new LinkedList<AcknowledgeCall>();

        System.out.println("init...");
        for (int i = 0; i < 10; i++) {
            fifo.add(new AcknowledgeCall(String.valueOf(i+1), new Date()));
            Thread.sleep(100);
        }

        for (Iterator<AcknowledgeCall> iter = fifo.iterator(); iter.hasNext(); ) {
            AcknowledgeCall ac = iter.next();
            System.out.println("envelpeId: " + ac.envelopeId + " time of call: " + ac.timeOfCall);
        }

        while (fifo.size() > 5) {
            fifo.poll();
        }

        System.out.println("");
        for (Iterator<AcknowledgeCall> iter = fifo.iterator(); iter.hasNext(); ) {
            AcknowledgeCall ac = iter.next();
            System.out.println("envelpeId: " + ac.envelopeId + " time of call: " + ac.timeOfCall);
        }
    }

}
