package com.ge.changer;


public class MoneyChangerRecurse {

    public static void main(String[] args) {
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
        getChange(denomArr, 86, 1);
    }

    private static void getChange(int[][] denomArr, int totalCents, int level)
    {
        System.out.print("totalCents : " + totalCents);
        System.out.print("\ttotalCents : " + level);
        if (totalCents >= 25) {
           System.out.println("\tdenom: 0.25");
           getChange(denomArr, totalCents - 25, ++level);
        } else if (totalCents >= 10) {
            System.out.println("\tdenom: 0.10");
            getChange(denomArr, totalCents - 10, ++level);
        } else if (totalCents >= 5) {
            System.out.println("\tdenom: 0.05");
            getChange(denomArr, totalCents - 5, ++level);
        } else if (totalCents >= 1) {
            System.out.println("\tdenom: 0.01");
            getChange(denomArr, totalCents - 1, ++level);
        }
    }
}
