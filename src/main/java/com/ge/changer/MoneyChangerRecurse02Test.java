package com.ge.changer;

import org.junit.Test;

public class MoneyChangerRecurse02Test {

    @Test
    public void test01() {
        int[][] denomArr = new int[][]{
                {
                        5, 25
                }, {
                        5, 10
                }, {
                        5, 5
                }, {
                        5, 1
                }
        };
        int[][] results = MoneyChangerRecurse02.getChange(denomArr, 86);
        print(results);
    }

    @Test
    public void test02() {
        int[][] denomArr = new int[][]{
                {
                        1, 25
                }, {
                        5, 10
                }, {
                        5, 5
                }, {
                        5, 1
                }
        };
        int[][] results = MoneyChangerRecurse02.getChange(denomArr, 86);
        print(results);
    }

    @Test
    public void test03() {
        int[][] denomArr = new int[][]{
                {
                        1, 25
                }, {
                        3, 10
                }, {
                        5, 5
                }, {
                        7, 1
                }
        };
        int[][] results = MoneyChangerRecurse02.getChange(denomArr, 86);
        print(results);
    }

    @Test
    public void test04() {
        int[][] denomArr = new int[][]{
                {
                        1, 25
                }, {
                        2, 10
                }, {
                        3, 5
                }, {
                        4, 1
                }
        };
        int[][] results = MoneyChangerRecurse02.getChange(denomArr, 86);
        print(results);
    }

    private void print(int[][] results) {
        System.out.println("");
        for (int i = 0; i < results.length; i++) {
            System.out.println(results[i][0] + " : " + results[i][1]);
        }
    }

}
