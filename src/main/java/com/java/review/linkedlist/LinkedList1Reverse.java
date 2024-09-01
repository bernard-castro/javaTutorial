package com.java.review.linkedlist;

public class LinkedList1Reverse {

    public static void main(String args[]) {

        //Preparing some linked list structure
        LinkedList1 linkedList = new LinkedList1(1);
        linkedList.next = new LinkedList1(2);
        linkedList.next.next = new LinkedList1(3);
        linkedList.next.next.next = new LinkedList1(4);
        linkedList.next.next.next.next = new LinkedList1(5);

        System.out.println("Original Linked List: " + linkedList.toString());

        //recursively reverse and print
        linkedList = recursiveReverse1(linkedList);
        System.out.println("Recursively1 Reversed List: " + linkedList.toString());

        //recursively reverse and print
        linkedList = recursiveReverse2(linkedList);
        System.out.println("Recursively2 Reversed List: " + linkedList.toString());

        //recursively reverse and print
        linkedList = recursiveReverse3(linkedList);
        System.out.println("");
        System.out.println("Recursively3 Reversed List: " + linkedList.toString());
        System.out.println("");

        //iteratively reverse and print
        linkedList = iterativeReverse(linkedList);
        System.out.println("Iteratively Recursed to Original: " + linkedList.toString());
    }

    /**
     * This method uses recursive method to reverse a singly linked list.
     */
    public static LinkedList1 recursiveReverse1(LinkedList1 linkedList) {

        // check for empty or size 1 linked list. This is a base condition to
        // terminate recursion.
        if (linkedList == null || linkedList.next == null) {
            return linkedList;
        }

        LinkedList1 remainingReverse = recursiveReverse1(linkedList.next);

        // update the tail as beginning
        LinkedList1 current = remainingReverse;
        while (current.next != null) {
            current = current.next;

        }
        // assign the head as a tail
        current.next = linkedList;
        linkedList.next = null;

        return remainingReverse;
    }

    public static LinkedList1 recursiveReverse2(LinkedList1 lnkList)
    {
        if (lnkList == null) return null; // first question

        if (lnkList.next == null) return lnkList; // second question

        // third question - in List this is easy, but we don't have cons
        // so we grab the second element (which will be the last after we reverse it)

        LinkedList1 secondElem = lnkList.next;

        // bug fix - need to unlink list from the rest or you will get a cycle
        lnkList.next = null;

        // then we reverse everything from the second element on
        LinkedList1 reverseList = recursiveReverse2(secondElem);

        // then we join the two lists
        secondElem.next = lnkList;

        return reverseList;
    }

    /**
     * This method uses recursive method to reverse a singly linked list.
     */
    public static LinkedList1 recursiveReverse3(LinkedList1 lnkList1) {

        System.out.println("");
        System.out.println("lnkList1: " + lnkList1);
        if (lnkList1 == null) return null; // first question

        System.out.println("lnkList1.next: " + lnkList1.next);
        System.out.println("-----");
        if (lnkList1.next == null) return lnkList1; // second question

        LinkedList1 lnkList2 = recursiveReverse3(lnkList1.next);
        System.out.println("");
        System.out.println("lnkList2: " + lnkList2);
        System.out.println("lnkList1: " + lnkList1);

        lnkList1.next.next = lnkList1;
        //System.out.println("lnkList1: " + lnkList1);
        lnkList1.next = null;
        
        return lnkList2;
    }

    /**
     * This method uses iterative approach to reverse a singly linked list.
     */
    public static LinkedList1 iterativeReverse(LinkedList1 linkedList) {

        System.out.println("");
        System.out.println("linkedList: " + linkedList);
        if (linkedList == null) return null; // first question

        System.out.println("linkedList.next: " + linkedList.next);
        if (linkedList.next == null) return linkedList; // second question

        LinkedList1 prevNode, currNode, nextNode;
        prevNode = null;
        nextNode = null;
        currNode = linkedList;

        while (currNode != null) {
            nextNode = currNode.next;
            currNode.next = prevNode;
            prevNode = currNode;
            currNode = nextNode;
        }

        return prevNode;
    }
}
