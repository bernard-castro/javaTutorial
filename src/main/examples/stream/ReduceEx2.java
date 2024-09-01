package stream;

import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ReduceEx2 {

	public static void main(String[] args) {
		int[] intArr = IntStream.range(1,5).toArray();
		for (int i : intArr)
			System.out.println("i: " + i);
		OptionalInt reduced = IntStream.range(1, 4).reduce((a, b) -> a + b);
		System.out.println("reduced: " + reduced);

		int reducedParams = Stream.of(1, 2, 3).reduce(10, (a, b) -> a + b, (a, b) -> {
			System.out.println("combiner was called");
			return a + b;
		});
		System.out.println("reducedParams: " + reducedParams);
	}
}
