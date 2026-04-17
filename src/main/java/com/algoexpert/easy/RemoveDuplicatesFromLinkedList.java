package com.algoexpert.easy;

/*
Remove Duplicates From Linked List

You're given the head of a Singly Linked List whose nodes are in sorted order with
respect to their values. Write a function that returns a modified version of the Linked
List that doesn't contain any nodes with duplicate values. The Linked List should be
modified in place (ie., you shouldn't create a brand new list>, and the modified Linked
List should still have its nodes sorted with respect to their values.

Each LinkedList node has an integer value as well as a next node pointing to the next
node in the list or to None / null if it's the tail of the list.

Sample Input
    linkedList = 1 -> 1 -> 3 -> 4 -> 4 -> 4 -> 5 -> 6 // the head node with value 1

Sample Output
    1 -> 3 -> 4 -> 5 -> 6 // the head node with the value 1
 */
public class RemoveDuplicatesFromLinkedList {
    public static void main(String[] args) {

    }

    public LinkedList removeDuplicatesFromLinkedList(LinkedList linkedList) {
        // Write your code here.
        return null;
    }

    // This is an input class. Do not edit.
    public static class LinkedList {
        public int value;
        public LinkedList next;

        public LinkedList(int value) {
            this.value = value;
            this.next = null;
        }
    }

}
