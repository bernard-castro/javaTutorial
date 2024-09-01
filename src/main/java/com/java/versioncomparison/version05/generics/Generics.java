package com.java.versioncomparison.version05.generics;

import java.util.ArrayList;
import java.util.List;

public class Generics {

    public static void main(String[] args) {

        Pair<Integer, String> p1 = new Pair<>(1, "apple");
        Pair<Integer, String> p2 = new Pair<>(2, "pear");

        boolean same1 = Util.<Integer, String> compare(p1, p2);
        System.out.println("same1: " + same1);

        boolean same2 = Util.compare(p1, p2);
        System.out.println("same2: " + same2);

        List<A> list = new ArrayList<>(); 
        list.add(new A(1));
        list.add(new B(2));
        list.add(new C(3));

        print(list);
    }

    public static void print(List<? super C> list) {

        for (Object i : list) {
            System.out.println(i.toString());
        }

        
    }
}
