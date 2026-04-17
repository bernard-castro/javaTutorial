package com.company.chase;

import java.util.HashSet;
import java.util.Set;

public class Problem6_FindDups {
    static int[] numArray = {1, 2, 3, 3, 4, 5, 6, 7, 8, 5, 4, 1, 1, 0, 54, 23, 45, 21, 6, 54};

    //INSTRUCTIONS: Write an algorithm which operates in O(n), which prints out all duplicate values in the array
    public void printOutDups() {
        Set<Integer> set = new HashSet<Integer>();
        StringBuilder sb = new StringBuilder();
        for (int i : numArray) {
            boolean inserted = set.add(i);
            if (!inserted) {
                sb.append(i).append(", ");
            }
        }
        sb.delete(sb.length() - 2, sb.length());
        System.out.println(String.format("\"%s\"", sb.toString()));

    }

    public static void main(String[] args) {
        Problem6_FindDups p6 = new Problem6_FindDups();
        p6.printOutDups();
    }
}