package com.java.review.queue;

import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {

    public static void main(String[] args) {
        // FIFO
        Queue<Integer> q = new LinkedList<>();
        // Adds elements {0, 1, 2, 3, 4} to the queue
        for (int i = 0; i < 5; i++)
            q.add(i);
        // Display contents of the queue.
        System.out.println("Elements of queue " + q);
        // To remove the head of queue.
        int removed = q.remove();
        System.out.println("removed element - " + removed);
        System.out.println(q);
        // To view the head of queue
        int head = q.peek();
        System.out.println("head of queue - " + head);

        int size = q.size();
        System.out.println("Size of queue - " + size);
        System.out.println("queue contains 3 - " + q.contains(3));
    }
}