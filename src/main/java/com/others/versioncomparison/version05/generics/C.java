package com.others.versioncomparison.version05.generics;

public class C extends B {

    private final int num;

    public C(int num) {
        super(num);
        this.num = num;
    }

    @Override
    public String toString() {
        return "C" + num;
    }

}
