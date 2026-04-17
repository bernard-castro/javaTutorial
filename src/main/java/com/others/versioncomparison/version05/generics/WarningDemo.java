package com.others.versioncomparison.version05.generics;

public class WarningDemo {

    public static void main(String[] args) {
        Box<Integer> bi = createBox();
        System.out.println("Done");
    }

    static Box createBox() {
        return new Box();
    }
}
