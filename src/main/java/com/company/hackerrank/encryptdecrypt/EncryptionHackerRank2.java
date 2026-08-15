package com.company.hackerrank.encryptdecrypt;

import java.util.Scanner;

public class EncryptionHackerRank2 {

    //if a man was meant to stay on the ground god sould have given us roots
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.next();
        in.close();
        String[] split = s.split("");

        int len = s.length();
        int roundX = (int) Math.round(Math.sqrt(len));
        int ceilY = (int) Math.ceil(Math.sqrt(len));
        // to create a matrix with x and y dimension
        String[][] matrix = new String[roundX][ceilY];
        int index = 1;
        // splits the matrix with the required x rows and y columns
        for (int i = 0; i < roundX; i++) {

            for (int j = 0; j < ceilY; j++) {
                if ((index - 1) == len) {
                    break;
                }
                matrix[i][j] = split[index];
                index++;
            }
        }
        // printing the matrix column wise
        for (int i = 0; i < ceilY; i++) {

            String res = "";
            for (int j = 0; j < roundX; j++) {
                if (matrix[j][i] != null) {
                    res = res + matrix[j][i];
                }

            }
            System.out.print(res);
            if (i != ceilY - 1) {
                System.out.print(" ");
            }

        }
    }
}