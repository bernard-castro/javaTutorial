package com.others.versioncomparison.version05.generics;

public class B extends A {

    private final int num;

    public B(int num) {
        super(num);
        this.num = num;
    }

    @Override
    public String toString() {
        return "B" + num;
    }

}
