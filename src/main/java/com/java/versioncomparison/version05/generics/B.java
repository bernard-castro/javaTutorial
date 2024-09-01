package com.java.versioncomparison.version05.generics;

public class B extends A {

    private int num;

    public B(int num) {
        super(num);
        this.num = num;
    }

    @Override
    public String toString() {
        return "B" + num;
    }

}
