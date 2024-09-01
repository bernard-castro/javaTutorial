package com.java.review;

import java.util.List;

public class SumAvg {

    public List<SumAvg> children;
    public int ctr = 0;

    public int sum() {
        int sum = 0;
        for (SumAvg i : children) {
            sum += i.sum();
            ctr++;
        }
        return sum;
    }

    public int avg() {
        ctr = 0;
        return this.sum() / ctr;
    }

}
