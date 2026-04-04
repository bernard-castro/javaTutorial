package com.java.review.queue;

import java.util.Date;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

public class    DequeTest {

    public static void main(String args[]) throws InterruptedException {

        Deque<AcknowledgeCall> fifo = new LinkedList<>();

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
        	fifo.removeLast();
        }
        
        System.out.println("");
        for (Iterator<AcknowledgeCall> iter = fifo.iterator(); iter.hasNext(); ) {
            AcknowledgeCall ac = iter.next();
            System.out.println("envelpeId: " + ac.envelopeId + " time of call: " + ac.timeOfCall);
        }
    }
}
