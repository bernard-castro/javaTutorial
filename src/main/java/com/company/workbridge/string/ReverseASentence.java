package com.company.workbridge.string;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class ReverseASentence {

    public static void main(String[] args) {
        String data = "I@live in%Pleasanton";
        StringTokenizer st = new StringTokenizer(data, " @%", true);
        List<String> list = new ArrayList<>();
        while (st.hasMoreElements()) {
            list.add((String) st.nextElement());
        }
        Collections.reverse(list);
        System.out.print("\"");
        list.forEach(System.out::print);
        System.out.print("\"");
        System.out.println();
        // Split based on space. Words are seperated by Spaces only.

        String[] arr = data.split("[ @%]");

        // the below for loop is for reversing the string array.
        System.out.print("\"");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.print("\"");
    }
}
