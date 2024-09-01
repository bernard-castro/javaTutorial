package com.java.review.binarytree;

public class FindBST {

    static Node findNodeLoop(Node root, int findInt) {

        while (root != null) {

            if (root.value == findInt)
                break;

            if (root.value < findInt) {
                root = root.right;
            } else { // root.value > findInt
                root = root.left;
            }
        }

        return root;
    }

    static Node findNodeRecur(Node root, int findInt) {

        if (root == null)
            return null;

        if (root.value == findInt)
            return root;

        if (root.value < findInt) {
            return findNodeRecur(root.right, findInt);
        } else { // root.value > findInt
            return findNodeRecur(root.left, findInt);
        }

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

        int findInt = 14;

        System.out.println("Find " + findInt + " by looping: " + findNodeLoop(root, findInt));
        System.out.println("Find " + findInt + " by recursion: " + findNodeRecur(root, findInt));
    }

}