package com.company.infosys;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class BankMain {

    public static void main(String[] args) {
        Bank bank1 = new Bank("abc", Arrays.asList("Poland", "Canada", "France"));
        Bank bank2 = new Bank("xyz", Arrays.asList("India", "Canada", "Spain"));

        LinkedHashSet<String> lhs = new LinkedHashSet<String>();

        bank1.branches.forEach(i -> {
            lhs.add(i);
        });

        bank2.branches.forEach(i -> {
//			if (!lhs.contains(i)) {
            lhs.add(i);
//			}
        });

        lhs.stream().forEach(i -> {
            System.out.println(i);
        });
    }

}
