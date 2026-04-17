package com.company.workbridge;

// JAVA Code for Find Second largest
// element in an array
class Arrays2ndLargest {

    public static void main(String[] args) {
        int arr[] = {
                12, 35, 1, 10, 34, 1
        };
        print2ndLargest(arr);
    }

    public static void print2ndLargest(int arr[]) {

        /* There should be atleast two elements */
        if (null == arr || arr.length < 2) {
            System.out.print(" Invalid Input ");
            return;
        }

        int highest, second;
        highest = second = Integer.MIN_VALUE;

        for (int num : arr) {
            
            /* If current element is smaller than 
            first then update both first and second */
            if (num > highest) {
                second = highest;
                highest = num;
            } else if (num > second) {
                second = num;
            }

        }

        if (second == Integer.MIN_VALUE)
            System.out.print("There is no second largest" + " element\n");
        else
            System.out.print("The second largest element" + " is " + second);
    }

}