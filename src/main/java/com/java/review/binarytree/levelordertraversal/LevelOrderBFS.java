package com.java.review.binarytree.levelordertraversal;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


public class LevelOrderBFS {

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size(); // Number of nodes at current level
            List<Integer> currentLevel = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                TreeNode currentNode = queue.poll();
                currentLevel.add(currentNode.val);

                // Add children to the queue for the next level
                if (currentNode.left != null) queue.add(currentNode.left);
                if (currentNode.right != null) queue.add(currentNode.right);
            }
            result.add(currentLevel);
        }
        return result;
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

        TreeNode root = new TreeNode(40);

        root.left = new TreeNode(20);
        root.right = new TreeNode(60);

        root.left.left = new TreeNode(10);
        root.left.right = new TreeNode(30);
        root.right.left = new TreeNode(50);
        root.right.right = new TreeNode(70);

        root.right.left.left = new TreeNode(45);
        root.right.left.right = new TreeNode(55);

        System.out.println("result: " + new LevelOrderBFS().levelOrder(root));
    }
}