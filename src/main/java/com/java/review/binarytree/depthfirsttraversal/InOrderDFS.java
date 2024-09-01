package com.java.review.binarytree.depthfirsttraversal;

import com.java.review.binarytree.Node;

public class InOrderDFS {

    // Root of Binary Tree
    Node root;
    int value;

    InOrderDFS(int value) {
        this.value = value;
    }

    /* Given a binary tree, compare its nodes in inorder*/
    Node printInOrder(Node node) {
        System.out.println("node " + node);
        if (node == null)
            return null;

        /* first recur on left child */
        Node tempNode = printInOrder(node.left);
        if (tempNode != null) {
            return tempNode;
        }

        /* deal with the node */
        if (value == node.value) {
            return node;
        }

        /* now recur on right child */
        tempNode = printInOrder(node.right);
        if (tempNode != null) {
            return tempNode;
        }

        return null;
    }

    // Driver method
    public static void main(String[] args) {

        InOrderDFS tree = new InOrderDFS(55);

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

        Node node = tree.printInOrder(tree.root);
        System.out.println("\nInorder traversal of binary tree is " + node.value);
    }

	@Override
	public String toString() {

		return super.toString();
	}

    
}
