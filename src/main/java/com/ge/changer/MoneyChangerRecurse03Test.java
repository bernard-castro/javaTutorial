package com.ge.changer;

import org.junit.Test;

public class MoneyChangerRecurse03Test {

    @Test
    public void test01() {
        float[][] denomArr = new float[][]{
                {
                        5, 0.25f
                }, {
                        5, 0.10f
                }, {
                        5, 0.05f
                }, {
                        5, 0.01f
                }
        };
        float[][] results = MoneyChangerRecurse03.getChange(denomArr, 0.86f);
        print(results);
    }

    @Test
    public void test02() {
        float[][] denomArr = new float[][]{
                {
                        1, 0.25f
                }, {
                        5, 0.10f
                }, {
                        5, 0.05f
                }, {
                        5, 0.01f
                }
        };
        float[][] results = MoneyChangerRecurse03.getChange(denomArr, 0.86f);
        print(results);
    }

    @Test
    public void test03() {
        float[][] denomArr = new float[][]{
                {
                        1, 0.25f
                }, {
                        3, 0.10f
                }, {
                        5, 0.05f
                }, {
                        7, 0.01f
                }
        };
        float[][] results = MoneyChangerRecurse03.getChange(denomArr, 0.86f);
        print(results);
    }

    @Test
    public void test04() {
        float[][] denomArr = new float[][]{
                {
                        1, 0.25f
                }, {
                        2, 0.10f
                }, {
                        3, 0.05f
                }, {
                        4, 0.01f
                }
        };
        float[][] results = MoneyChangerRecurse03.getChange(denomArr, 0.86f);
        print(results);
    }

    private void print(float[][] results) {
        System.out.println("");
        for (int i = 0; i < results.length; i++) {
            System.out.println(results[i][0] + " : " + results[i][1]);
        }
    }

}
