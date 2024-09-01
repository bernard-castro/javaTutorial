package com.java.review.queue;

import java.util.ArrayDeque;
import java.util.Deque;

import static org.junit.Assert.assertTrue;

public class DequeBaeldung {
    public static void main(String[] args) {
        // LIFO
        Deque<String> myStack = new ArrayDeque<>();
        myStack.push("I am the 1st element.");
        myStack.push("I am the 2nd element.");
        myStack.push("I am the 3rd element.");


        //insert element to the bottom of the stack
        myStack.addLast("I am the NEW element.");
        assertTrue(myStack.peek().equals("I am the 3rd element."));

        //remove element from the bottom of the stack
        String removedStr = myStack.removeLast();
        assertTrue(removedStr.equals("I am the NEW element."));
    }
}
