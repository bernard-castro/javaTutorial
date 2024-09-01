package array;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ArrayBinarySearch {

	public static void main(String[] args) {
		int [] array = {45,12,85,32,89,39,69,44,42,1,6,8};
		Arrays.sort(array);
		List<Integer> list = Arrays.stream(array).boxed().collect(Collectors.toList());
		System.out.println(list);
		int i = Arrays.binarySearch(array, 39);
		System.out.println(i);

	}

	
}
