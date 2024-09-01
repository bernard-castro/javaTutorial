package com.java.review.binarytree.depthfirsttraversal;

import com.java.review.binarytree.Node;

public class PrintBinaryTree {

    // Root of Binary Tree
    Node root;

    /* Given a binary tree, print its nodes in preorder*/
    void printPreOrder(Node node) {
        if (node == null)
            return;

        /* first print data of node */
        System.out.print(node.value + " ");

        /* then recur on left sutree */
        printPreOrder(node.left);

        /* now recur on right subtree */
        printPreOrder(node.right);
    }

    /* Given a binary tree, print its nodes in inorder*/
    void printInOrder(Node node) {
        if (node == null)
            return;

        /* first recur on left child */
        printInOrder(node.left);

        /* then print the data of node */
        System.out.print(node.value + " ");

        /* now recur on right child */
        printInOrder(node.right);
    }

    /* Given a binary tree, print its nodes according to the
    "bottom-up" postorder traversal. */
    void printPostOrder(Node node) {
        if (node == null)
            return;

        // first recur on left subtree
        printPostOrder(node.left);

        // then recur on right subtree
        printPostOrder(node.right);

        // now deal with the node
        System.out.print(node.value + " ");
    }

    // Driver method
    public static void main(String[] args) {

    	PrintBinaryTree tree = new PrintBinaryTree();

        /*
         *                           40
         *             20                          60
         *       10          30              50          70
         *                             45          55
         */
        System.out.println("                           40");
        System.out.println("             20                          60");
        System.out.println("       10          30              50              70");
        System.out.println("                              45        55");

        tree.root = new Node(40);

        tree.root.left = new Node(20);
        tree.root.right = new Node(60);

        tree.root.left.left = new Node(10);
        tree.root.left.right = new Node(30);
        tree.root.right.left = new Node(50);
        tree.root.right.right = new Node(70);

        tree.root.right.left.left = new Node(45);
        tree.root.right.left.right = new Node(55);

        System.out.println("Preorder traversal of binary tree is ");
        tree.printPreOrder(tree.root);

        System.out.println("\nInorder traversal of binary tree is ");
        tree.printInOrder(tree.root);

        System.out.println("\nPostorder traversal of binary tree is ");
        tree.printPostOrder(tree.root);
    }
}
