package com.java.review.binarytree.levelordertraversal;

import com.java.review.binarytree.Node;

import java.util.LinkedList;
import java.util.Queue;

public class BreadthFirstSearchBFS {

    public static void levelOrderTraversal(Node root) {

        Queue<Node> queue = new LinkedList<Node>();
        queue.add(root);

        int currentLevelCount = 1;
        int nextLevelCount = 0;
        while (!queue.isEmpty()) {
            Node tempNode = queue.poll();
            System.out.printf("%d ", tempNode.value);
            if (tempNode.left != null) {
                queue.add(tempNode.left);
                nextLevelCount++;
            }
            if (tempNode.right != null) {
                queue.add(tempNode.right);
                nextLevelCount++;
            }

            currentLevelCount--;
            if(currentLevelCount == 0){
                System.out.println("");
                currentLevelCount = nextLevelCount;
                nextLevelCount = 0;
            }
        }
    }

    public static void main(String[] args) {
        /*
         *                           40
         *             20                          60
         *       10          30              50          70
         *                             45          55
         */
        System.out.println("                           40");
        System.out.println("             20                          60");
        System.out.println("       10          30              50               70");
        System.out.println("                              45        55");

        Node root = new Node(40);

        root.left = new Node(20);
        root.right = new Node(60);

        root.left.left = new Node(10);
        root.left.right = new Node(30);
        root.right.left = new Node(50);
        root.right.right = new Node(70);

        root.right.left.left = new Node(45);
        root.right.left.right = new Node(55);

        levelOrderTraversal(root);
    }

}
