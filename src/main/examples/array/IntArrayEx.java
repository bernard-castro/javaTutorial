package array;

import java.util.ArrayList;
import java.util.List;

public class IntArrayEx {

    public static void main(String[] args) {
        int[] arr = oddNumbers(1, 9);
        for (int i = 0; i < arr.length ; i++) {
            System.out.println(arr[i]);
        }
    }

    static int[] oddNumbers(int l, int r) {
        if (l >= r) {
            return new int[]{};
        } else {
            List<Integer> list = new ArrayList<>();
            for (int i = l; i <= r ; i++) {
                if ((i%2) > 0) {
                    list.add(i);
                }
            }
            int[] arr = new int[list.size()];
            for (int i = 0; i < arr.length ; i++) {
                arr[i] = list.get(i).intValue();
            }
            return arr;
        }
    }
}
