package com.java.review.binarytree;

public class TreeHeight {

    static int treeHeight(Node n) {

        if (n == null)
            return 0;

        return 1 + Math.max(treeHeight(n.left), treeHeight(n.right));
    }

    public static void main(String[] args) {

        /*
         *                       5
         *              3                 10
         *         1         4        7         12
         *                                            16
         *                                      14
         */
        System.out.println("                            5");
        System.out.println("              3                          10");
        System.out.println("        1           4               7          12");
        System.out.println("                                                     16");
        System.out.println("                                               14");

        Node leaf1 = new Node(1);
        Node leaf4 = new Node(4);
        Node child3 = new Node(leaf1, leaf4, 3);

        Node leaf7 = new Node(7);
        Node leaf14 = new Node(14);
        Node node16 = new Node(leaf14, null, 16);
        Node child12 = new Node(null, node16, 12);
        Node child10 = new Node(leaf7, child12, 10);

        Node root = new Node(child3, child10, 5);

        System.out.println("Tree height: " + treeHeight(root));
    }

}
