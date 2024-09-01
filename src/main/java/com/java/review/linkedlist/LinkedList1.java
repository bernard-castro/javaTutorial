package com.java.review.linkedlist;


public class LinkedList1 {

    public LinkedList1 next;
    public int value;
 
    public LinkedList1(int value) {
        this.value = value;
        this.next = null;
    }
 
    @Override
    public String toString() {
 
        String data = "";
        LinkedList1 current = this;
        do {
            data += current.value + ",";
            current = current.next;
        } while (current != null);
 
        return data;
    }
}
