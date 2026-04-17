package com.review.heaps;

/*
Heaps are often represented as arrays where relationships between nodes are calculated using indices:
GeeksforGeeks
GeeksforGeeks
 +2
Parent: (i - 1) / 2
Left Child: 2 * i + 1
Right Child: 2 * i + 2
Example: Max-Heap Class Snippet
*/
public class MaxHeapManualArray {

    private final int[] heap;
    private int size;

    MaxHeapManualArray(int size) {
        this.size = size - 1;
        heap = new int[this.size];
    }

    public void insert(int val) {
        heap[size] = val;
        int current = size;
        // Bubble up: swap with parent if larger
        while (current > 0 && heap[current] > heap[(current - 1) / 2]) {
            swap(current, (current - 1) / 2);
            current = (current - 1) / 2;
        }
        size++;
    }

    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public static void main(String[] args) {
        MaxHeapManualArray maxHeap = new MaxHeapManualArray(5);
        maxHeap.insert(10);
        maxHeap.insert(20);
        maxHeap.insert(30);
        maxHeap.insert(40);
        maxHeap.insert(50);
        System.out.println("maxHeap: " + maxHeap);
    }

}
