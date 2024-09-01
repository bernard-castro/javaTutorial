package com.ge.changer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MoneyChanger {

    /**
     * @param args
     */
    public static void main(String[] args) {
        double[][] input = new double[4][2];
        input[2][0] = 15;
        input[2][1] = 0.05;
        input[1][0] = 10;
        input[1][1] = 0.10;
        input[0][0] = 5;
        input[0][1] = 0.25;
        input[3][0] = 80;
        input[3][1] = 0.01;

        change(input, 1.41);

    }

    public static double[][] change(double[][] input, double change) {
        double[][] output = null;
        if (input != null) {
            List<Coin> inputList = new ArrayList<Coin>();
            for (int i = 0; i < input.length; i++) {
                Coin coin = new Coin((int) input[i][0], input[i][1]);
                inputList.add(coin);
            }
            Collections.sort(inputList);
            Collections.reverse(inputList);
            System.out.println(inputList);
            double sum = 0;
            List<Coin> outputList = new ArrayList<Coin>();
            for (int i = 0; i < inputList.size(); i++) {
                Coin coin = inputList.get(i);
                for (int c = 0; c < coin.getCount(); c++) {
                    if (change - sum > coin.getDenom()) {
                        sum += coin.getDenom();
                        if (((c + 1) == coin.getCount()) && sum < change) {
                            outputList.add(new Coin(c + 1, coin.getDenom()));
                        } else if (sum == change) {
                            outputList.add(new Coin(c + 1, coin.getDenom()));
                            break;
                        } else if (((c + 1) < coin.getCount())
                                && ((sum + coin.getDenom()) > change)) {
                            outputList.add(new Coin(c + 1, coin.getDenom()));
                            break;
                        } else if (((c + 1) < coin.getCount())
                                && ((sum + coin.getDenom()) == change)) {
                            outputList.add(new Coin(c + 2, coin.getDenom()));
                            break;
                        }
                    }

                }
            }
            System.out.println(outputList);
        }
        return output;
    }
}
