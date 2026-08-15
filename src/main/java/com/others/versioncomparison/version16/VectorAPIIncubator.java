//package com.others.versioncomparison.version16;
//
//import org.apache.arrow.vector.IntVector;
//
//public class VectorAPIIncubator {
//
//    static void main() {
//        // Let’s look at how we might traditionally multiply two arrays:
//        int[] a = {1, 2, 3, 4};
//        int[] b = {5, 6, 7, 8};
//
//        var c = new int[a.length];
//
//        for (int i = 0; i < a.length; i++) {
//            c[i] = a[i] * b[i];
//        }
//
//        /*
//           This example of a scalar computation will, for an array of length 4, execute in 4 cycles.
//           Now, let’s look at the equivalent vector-based computation:
//         */
//        int[] a = {1, 2, 3, 4};
//        int[] b = {5, 6, 7, 8};
//
//        var vectorA = IntVector.fromArray(IntVector.SPECIES_128, a, 0);
//        var vectorB = IntVector.fromArray(IntVector.SPECIES_128, b, 0);
//        var vectorC = vectorA.mul(vectorB);
//        vectorC.intoArray(c, 0);
//
//    }
//}
