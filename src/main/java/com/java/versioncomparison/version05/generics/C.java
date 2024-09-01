package com.java.versioncomparison.version05.generics;

public class C extends B {

    private int num;

    public C(int num) {
        super(num);
        this.num = num;
    }

    @Override
    public String toString() {
        return "C" + num;
    }

}
