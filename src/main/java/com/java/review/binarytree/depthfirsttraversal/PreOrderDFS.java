package com.java.review.binarytree.depthfirsttraversal;

import com.java.review.binarytree.Node;

public class PreOrderDFS {

    // Root of Binary Tree
    Node root;
    int value;

    PreOrderDFS(int value) {
        this.value = value;
    }

    /* Given a binary tree, compare its nodes in preorder*/
    Node printPreOrder(Node node) {
        if (node == null)
            return null;

        /* deal with the node */
        if (value == node.value)
            return node;

        /* then recur on left sutree */
        Node tempNode = printPreOrder(node.left);
        if (tempNode != null)
            return tempNode;

        /* now recur on right subtree */
        tempNode = printPreOrder(node.right);
        if (tempNode != null)
            return tempNode;

        return null;
    }

    // Driver method
    public static void main(String[] args) {

        PreOrderDFS tree = new PreOrderDFS(55);

        /*
         *                           40
         *             20                          60
         *       10          30              50              70
         *                              45        55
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

        Node node = tree.printPreOrder(tree.root);
        System.out.println("Preorder traversal of binary tree is " + node.value);

    }
}
