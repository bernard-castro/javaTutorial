package com.review;

public class ReversePreserveSpaceBernard {

    // Function to reverse the string
    // and preserve the space position
    static void reverses(String str) {
        // Mark spaces in result
        for (int fIdx = 0, bIdx = str.length() - 1; fIdx < str.length(); fIdx++) {
            if (str.charAt(fIdx) == ' ') {
                System.out.print(" ");
            } else {
                if (str.charAt(bIdx) == ' ') {
                    bIdx--;
                }
                System.out.print(str.charAt(bIdx));
                bIdx--;
            }
        }
    }

    /*
     * internship at geeks for geeks
     * skeegrofsk ee gtapi hsn retni
     */
    // driver function
    public static void main(String[] args) {
        System.out.println("internship at geeks for geeks");
        reverses("internship at geeks for geeks");
    }
}
