package com.company.hackerrank.tests;

import java.util.ArrayList;
import java.util.List;

public class CardinalitySorting {

    public static void main(String[] args) {
        //List<Integer> input = List.of(1,2,3,4);
        List<Integer> input = List.of(31, 15, 7, 3, 2);
        System.out.println("Input: " + input);
        List<int[]> list = new ArrayList<>();
        for (int idx = 0; idx < input.size(); idx++) {
            String output = Integer.toBinaryString(input.get(idx));
            list.add(new int[]{input.get(idx), (int) output.chars().filter(c -> c == '1').count()});
        }
        list.sort((x1, x2) -> Integer.compare(x1[1], x2[1]));
        List<Integer> returnList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
//            System.out.println(list.get(i)[0] + " : " + list.get(i)[1]);
            returnList.add(list.get(i)[0]);
        }
        System.out.println("Output: " + returnList);
    }
}

