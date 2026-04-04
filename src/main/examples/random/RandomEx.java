package random;

import java.util.Arrays;
import java.util.Random;
import java.util.stream.Collectors;

public class 	RandomEx {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		int[] arr = new int[10];

		Random random = new Random();
		for (int i = 0; i < arr.length; i++) {
			// 1 to 10
			arr[i] = random.nextInt(10) + 1;
		}
		System.out.println(Arrays.stream(arr).boxed().collect(Collectors.toList()));

		// 0 to 2
		System.out.println("0 to 2");
		System.out.println("\n" + new Random().nextInt(2+1));
		System.out.println("" + new Random().nextInt(2+1));
		System.out.println("" + new Random().nextInt(2+1));

		// 5 to 10
		System.out.println("\n" + (5 + new Random().nextInt(10-5+1)));
		System.out.println("" + (5 + new Random().nextInt(10-5+1)));
		System.out.println("" + (5 + new Random().nextInt(10-5+1)));

	}
}
