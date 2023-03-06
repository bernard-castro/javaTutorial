package com.ge.changer;

public class MoneyChangerRecurse02 {

    public static int[][] getChange(int[][] denomArr, int change) {
        int[][] results = new int[denomArr.length][2];
        for (int i = 0; i < denomArr.length; i++) {
            int count = denomArr[i][0];
            int denom = denomArr[i][1];
            results[i][0] = 0;
            results[i][1] = denom;
            for (int j = 0; j < count; j++) {
                if (change >= denom) {
                    results[i][0] = j +1;
                    change -= denom;
                } else {
                    break;
                }
            }
        }
        return results;
    }
}
