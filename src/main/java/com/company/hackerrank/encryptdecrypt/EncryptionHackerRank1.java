package com.company.hackerrank.encryptdecrypt;

import java.util.Scanner;

public class EncryptionHackerRank1 {

    public static String encryption(String s) {
        // Step 1: Remove all spaces from the text
        String stripped = s.replace(" ", "");
        int length = stripped.length();

        // Step 2: Determine grid dimensions
        int columns = (int) Math.ceil(Math.sqrt(length));

        StringBuilder encryptedMessage = new StringBuilder();

        // Step 3: Read columns sequentially
        for (int c = 0; c < columns; c++) {
            for (int r = c; r < length; r += columns) {
                encryptedMessage.append(stripped.charAt(r));
            }
            // Add a space between words, but omit it for the very last word
            if (c < columns - 1) {
                encryptedMessage.append(" ");
            }
        }

        return encryptedMessage.toString();
    }

    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLine()) {
            String s = scanner.nextLine();
            System.out.println(encryption(s));
        }
        scanner.close();
    }
}