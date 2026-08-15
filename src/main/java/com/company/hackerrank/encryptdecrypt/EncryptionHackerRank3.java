package com.company.hackerrank.encryptdecrypt;

// https://www.hackerrank.com/challenges/encryption/problem

public class EncryptionHackerRank3 {

    //if a man was meant to stay on the ground go would have given us roots
    public static String encryption(String s) {
        // Step 1: Remove all spaces from the text
        String stripped = s.replace(" ", "");
        int length = stripped.length();

        // Step 2: Determine grid dimensions
        int rows = (int) Math.floor(Math.sqrt(length));
        int columns = (int) Math.ceil(Math.sqrt(length));
        //System.out.println("rows: " + rows + " columns: " + columns + " length: " + length);
        if (rows * columns < length) {
            rows++;
        }

        String[][] matrix = new String[rows][columns];

        int idx = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns && idx < length; c++) {
                matrix[r][c] = String.valueOf(stripped.charAt(idx));
                idx++;
            }
        }

        //System.out.println(Arrays.deepToString(matrix));
        for (int i = 0; i < matrix.length; i++) { // Loops through each row
            for (int j = 0; j < matrix[i].length; j++) { // Loops through each column
                System.out.print(matrix[i][j] + " "); // Print elements on same line
            }
            System.out.println(); // Prints a new line after each row finishes
        }

        int rowLen = matrix.length;
        StringBuilder stringBuilder = new StringBuilder();
        int colLen = matrix[0].length;
        for (int c = 0; c < colLen; c++) {
            for (int r = 0; r < rowLen; r++) {
                if (null != matrix[r][c]) {
                    stringBuilder.append(matrix[r][c]);
                }
            }
            stringBuilder.append(" ");
        }

        return stringBuilder.toString().stripTrailing();
    }

    static void main(String[] args) {
        System.out.println();
        System.out.println("'" + encryption("if man was meant to stay on the ground god would have given us roots") + "'");
        System.out.println("'imtgdvs fearwer mayoogo anouuio ntnnlvt wttddes aohghn sseoau'");
        System.out.println();
        System.out.println("haveaniceday");
        System.out.println("'" + encryption("haveaniceday") + "'");
        System.out.println("'hae and via ecy'");
        System.out.println();
        System.out.println("feedthedog");
        System.out.println("'" + encryption("feedthedog") + "'");
        System.out.println("'fto ehg ee dd'");
        System.out.println();
        System.out.println("chillout");
        System.out.println("'" + encryption("chillout") + "'");
        System.out.println("'clu hlt io'");
    }
}