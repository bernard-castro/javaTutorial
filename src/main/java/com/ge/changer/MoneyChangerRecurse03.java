package com.ge.changer;

public class MoneyChangerRecurse03 {

    public static float[][] getChange(float[][] denomArr, float change) {
        float[][] results = new float[denomArr.length][2];
        for (int i = 0; i < denomArr.length; i++) {
            float count = denomArr[i][0];
            float denom = denomArr[i][1];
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
