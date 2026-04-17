package com.review.queue;

import java.util.ArrayDeque;
import java.util.Deque;
import static org.junit.Assert.assertEquals;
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
        assertEquals("I am the 3rd element.", myStack.peek());

        //remove element from the bottom of the stack
        String removedStr = myStack.removeLast();
        assertEquals("I am the NEW element.", removedStr);
    }
}
