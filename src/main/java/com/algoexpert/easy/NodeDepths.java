package com.algoexpert.easy;

/*
Node Depths

The distance between a node in a Binary Tree and the tree's root is called the node's
depth.

Write a function that takes in a BinaryTree and returns the sum of its node's depths.

Each BinaryTree node has an integer value, a left child node and a right child node.
Children nodes can either be BinaryTree nodes themselves or None / null .

Sample Input
    tree =        1
               /     \
              2        3
            /   \    /   \
           4     5  6     7
         /   \
        8     9

Sample Output
    // The depth of the node with value 2 is 1.
    // The depth of the node with value 3 is 1.
    // The depth of the node with value 4 is 4.
    // The depth of the node with value 5 is 2.
    // Etc.
    // Summing all of these depths yields 16.




 */
public class NodeDepths {
    public static void main(String[] args) {

    }

    public static int nodeDepths(BinaryTree root) {
        // Write your code here.
        return -1;
    }

    static class BinaryTree {
        int value;
        BinaryTree left;
        BinaryTree right;

        public BinaryTree(int value) {
            this.value = value;
            left = null;
            right = null;
        }
    }

}
