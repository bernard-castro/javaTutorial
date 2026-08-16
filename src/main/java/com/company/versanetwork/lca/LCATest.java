package com.company.versanetwork.lca;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/*
  LCA - Lowest Common Ancestor
  https://www.geeksforgeeks.org/lowest-common-ancestor-in-a-binary-tree/
  Common Lowest Ancestor
 */
public class LCATest {

    TreeNode root;
    TreeNode B;
    TreeNode C;
    TreeNode D;
    TreeNode E;
    TreeNode F;
    TreeNode G;
    TreeNode I;

    @BeforeEach
    public void setUp() {
        /*
                 A
             B        C
          D     E  F     G
            I
         */
        root = new TreeNode("A");
        B = new TreeNode("B");
        C = new TreeNode("C");
        D = new TreeNode("D");
        E = new TreeNode("E");
        F = new TreeNode("F");
        G = new TreeNode("G");
        I = new TreeNode("I");
        root.left = B;
        root.right = C;
        B.left = D;
        B.right = E;
        C.left = F;
        C.right = G;
        D.right = I;
    }

    static TreeNode lowestCommonAncestor(TreeNode root, TreeNode first, TreeNode second) {
        if (root == null || root == first || root == second) {
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, first, second);
        TreeNode right = lowestCommonAncestor(root.right, first, second);

        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }

    @Test
    void testLCA() {
        /*
                 A
             B        C
          D     E  F     G
            I
         */
        TreeNode lca = lowestCommonAncestor(root, B, I);
        assertEquals("B", lca.value);

        lca = lowestCommonAncestor(root, D, F);
        assertEquals("A", lca.value);

        lca = lowestCommonAncestor(root, F, G);
        assertEquals("C", lca.value);

        TreeNode lca2 = lowestCommonAncestor2(root, B, I);
        assertEquals("B", lca2.value);

        lca2 = lowestCommonAncestor2(root, D, F);
        assertEquals("A", lca2.value);

        lca2 = lowestCommonAncestor2(root, F, G);
        assertEquals("C", lca2.value);

    }

    private TreeNode lowestCommonAncestor2(TreeNode root, TreeNode first, TreeNode second) {
        if (root == null || root == first || root == second) return root;
        TreeNode left = lowestCommonAncestor2(root.left, first, second);
        TreeNode right = lowestCommonAncestor2(root.right, first, second);
        if (left != null && right != null) return root;
        return left != null ? left : right;
    }

}
