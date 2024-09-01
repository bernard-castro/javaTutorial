package com.java.review.linkedlist;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class LinkedListReverse {

    /*
     * reverse a string
     */
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(4);
        list.add(5);

        LinkedList<Integer> lnkList = new LinkedList<>(list);
        System.out.println("lnkList: " + lnkList);
        lnkList.offer(6);
        System.out.println("lnkList.offer(6): " + lnkList);
        lnkList.add(1, 3);
        System.out.println("lnkList.add(1, 3): " + lnkList);
        lnkList.addFirst(1);
        System.out.println("lnkList.addFirst(1): " + lnkList);
        lnkList.addLast(7);
        System.out.println("lnkList.addLast(7): " + lnkList);
        System.out.println("");

        System.out.println("lnkList.peek(): " + lnkList.peek());
        System.out.println("lnkList.peekFirst(): " + lnkList.peekFirst());
        System.out.println("lnkList.peekLast(): " + lnkList.peekLast());
        System.out.println("lnkList.lastIndexOf(100): " + lnkList.lastIndexOf(100));
        System.out.println("lnkList.lastIndexOf(lnkList.getLast()): " + lnkList.lastIndexOf(lnkList.getLast()));
        System.out.println("");

        int i = lnkList.lastIndexOf(lnkList.getLast());
        for (; i >= 0; i--) {
            System.out.println(lnkList.get(i));
        }

    }

}
