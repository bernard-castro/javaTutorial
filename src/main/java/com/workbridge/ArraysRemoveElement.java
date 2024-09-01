package com.workbridge;

import java.util.Arrays;

// remove an item from an array of int
public class ArraysRemoveElement {

    public static void main(String[] args) {
        int[] test1 = new int[]{ 101, 102, 103, 104, 105};
//        System.arraycopy(src, srcPos, dest, destPos, length);

        System.out.println("Original Array : size : " + test1.length );
        System.out.println("Contents : " + Arrays.toString(test1));

        int remIndex = 2;

        for ( int i = remIndex ; i < test1.length - 1 ; i++ )
        {
           test1[ i ] = test1[ i + 1 ] ; 
        }

        int[] test2 = Arrays.copyOf(test1, test1.length - 1);

        System.out.println("New Array : size : " + test2.length );
        System.out.println("Contents : " + Arrays.toString(test2));
        
    }
}
