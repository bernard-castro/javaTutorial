package com.others.versioncomparison.version04;

import com.others.versioncomparison.version04.exceptions.ChainedException;

public class ChainedExceptionTest {

    public static void main(String[] args) {
        try {
            new ChainedExceptionTest().method1("a");
        } catch (ChainedException e) {
            e.printStackTrace();
        }
    }

    private int method1(String num) throws ChainedException {
        try {
            return method2(num);
        } catch (NumberFormatException e) {
            throw new ChainedException("NAN", e);
        }
    }

    private int method2(String num) {
        return Integer.parseInt(num);
    }
}
