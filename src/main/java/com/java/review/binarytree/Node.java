package com.java.review.binarytree;


public class Node {

    public Node left;
    public Node right;
    public int value;
 
    public Node(int value) {
        this.value = value;
        this.left = this.right = null;
    }

    public Node(Node left, Node right, int value) {
        this.left = left;
        this.right = right;
        this.value = value;
    }


    @Override
    public String toString() {
 
        return "" + this.value;
    }
}
