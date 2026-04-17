package com.company.infosys;

public class SecondRound {

    public static void main(String[] args) {
        String s = "The quick brown fox jumped over the lazy dog.";
        int idx = s.indexOf("quick");
        System.out.println(idx);
        String s1 = "quick";

        for (int i = 0; i < s.length(); i++) {
            if (s.substring(i).startsWith(s1)) {
                System.out.println(i);
                break;
            }
        }
    }

}
