package com.others.versioncomparison.version07.forkjoin;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

//define your class
class Incrementor extends RecursiveTask<Integer> {

    int theNumber;

    public Incrementor(int x) {
        theNumber = x;
    }

    @Override
    protected Integer compute() {
        return theNumber + 1;
    }

    public static void main(String[] args) {
        int fortyThree = ForkJoinPool.commonPool().invoke(new Incrementor(42));
        System.out.println(fortyThree);
    }
}
// then in some method in your program use the global pool we made above:
// int fortyThree = ForkJoinPool.commonPool().invoke(new Incrementor(42));