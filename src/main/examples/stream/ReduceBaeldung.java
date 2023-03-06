package stream;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ReduceBaeldung {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
		int result1 = numbers.stream().reduce(0, (subtotal, element) -> subtotal + element);
		assertThat(result1).isEqualTo(21);

		int result2 = numbers.stream().reduce(0, Integer::sum);
		assertThat(result2).isEqualTo(21);

		List<String> letters = Arrays.asList("a", "b", "c", "d", "e");
		String result3 = letters.stream().reduce("", (partialString, element) -> partialString + element);
		assertThat(result3).isEqualTo("abcde");

		String result4 = letters.stream().reduce("", String::concat);
		assertThat(result4).isEqualTo("abcde");

		String result5 = letters
				.stream()
				.reduce(
						"", (partialString, element) -> partialString + element.toUpperCase());
		assertThat(result5).isEqualTo("ABCDE");

		List<Integer> ages = Arrays.asList(25, 30, 45, 28, 32);
		int computedAges1 = ages.parallelStream().reduce(0, (a, b) -> a + b, Integer::sum);
		assertThat(computedAges1).isEqualTo(160);

		// uncomment to see the error with combiner
//		List<User> users1 = Arrays.asList(new User("John", 30), new User("Julie", 35));
//		int computedAges2 =
//				users1.stream().reduce(0, (partialAgeResult, user) -> partialAgeResult + user.getAge());

		List<User> users2 = Arrays.asList(new User("John", 30), new User("Julie", 35));
		int computedAges3 =
				users2.stream().reduce(0, (partialAgeResult, user) -> partialAgeResult + user.getAge(), Integer::sum);
		assertThat(computedAges3).isEqualTo(65);

	}

}

class User {
	private String name;
	private int age;

	public User(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public int getAge() {
		return age;
	}
}