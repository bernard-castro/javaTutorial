package com.ge.node;

public class NodeExample {

    public static void main(String[] args) {
        Node n1 = initNode1();
        print(n1);
        Node n2 = initNode2();
        print(n2);

        //        Node n = NodeExample.merge(n1, n2);
        //        print(n);

        //        Node n = NodeExample.mergeLists(n1, n2);
        //        print(n);

        Node n = NodeExample.mergeLists2(n1, n2);
        print(n);

    }

    public static Node merge(Node n1, Node n2) {
        Node n = new Node(0, null);

        if (n1 == null && n2 == null) {
            n = null;
        } else if (n1 != null) {
            n = n1;
        } else if (n2 != null) {
            n = n2;
        }

        Node temp = n.next;

        if (n1.data < n2.data) {
            n.data = n1.data;
            n1 = n1.next;
        } else if (n2.data < n1.data) {
            n.data = n2.data;
            n2 = n2.next;
        } else {
            n.data = n1.data;
            n1 = n1.next;
        }

        while (n1 != null || n2 != null) {
            Node next = n.next;
            if (n1 != null && n2 == null) {
                next = n1;
                break;
            } else if (n2 != null && n1 == null) {
                next = n2;
                break;
            } else if (n1.data < n2.data) {
                next = new Node(n1.data, null);
                n1 = n1.next;
            } else if (n2.data < n1.data) {
                next = new Node(n2.data, null);
                n2 = n2.next;
            } else {
                next = new Node(n1.data, null);
                n1 = n1.next;
            }
        }
        return n;

    }

    private static Node mergeLists(Node node1, Node node2) {
        if (node1 == null && node2 == null) {
            return null;
        } else if (node1 == null) {
            return node2;
        } else if (node2 == null) {
            return node1;
        }

        if (node1.data < node2.data) {
            node1.next = mergeLists(node1.next, node2);
            return node1;
        } else {
            node2.next = mergeLists(node2.next, node1);
            return node2;
        }
    }

    private static Node mergeLists2(Node node1, Node node2) {
        if (node1 == null && node2 == null) {
            return null;
        } else if (node1 == null) {
            return node2;
        } else if (node2 == null) {
            return node1;
        }

        Node head;
        if (node1.data < node2.data) {
            head = node1;
        } else {
            head = node2;
            node2 = node1;
            node1 = head;
        }
        while (node1.next != null && node2 != null) {
            if (node1.next.data <= node2.data) {
                node1 = node1.next;
            } else {
                Node tmp = node1.next;
                node1.next = node2;
                node2 = tmp;
            }
        }
        if (node1.next == null)
            node1.next = node2;
        return head;
    }

    private static Node initNode1() {
        //        return new Node(1, new Node(3, new Node(5, new Node(7, new Node(8, new Node(9, null))))));
        return new Node(1, new Node(2, new Node(3, null)));
    }

    private static Node initNode2() {
        //        return new Node(0, new Node(2, new Node(4, new Node(6, new Node(8, new Node(10, null))))));
        return new Node(0, new Node(1, new Node(3, new Node(4, null))));
    }

    private static void print(Node n) {
        while (n != null) {
            System.out.println(n.data);
            n = n.next;
        }
        System.out.println("-");
    }
}