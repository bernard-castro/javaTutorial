//package stream;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import org.openjdk.jmh.annotations.Benchmark;
//import org.openjdk.jmh.annotations.Scope;
//import org.openjdk.jmh.annotations.State;
//
//import static org.assertj.core.api.Assertions.assertThat;
//
//public class ReduceBaeldung2 {
//
//	public ReduceBaeldung2() {
//		userList = createUsers();
//	}
//
//	public static void main(String[] args) throws Exception {
//		org.openjdk.jmh.Main.main(args);
//	}
//
//	@State(Scope.Thread)
//	private final List<User2> userList;
//
//	@Benchmark
//	public Integer executeReduceOnParallelizedStream() {
//	    return this.userList
//	      .parallelStream()
//	      .reduce(
//	        0, (partialAgeResult, user) -> partialAgeResult + user.getAge(), Integer::sum);
//	}
//
//	@Benchmark
//	public Integer executeReduceOnSequentialStream() {
//	    return this.userList
//	      .stream()
//	      .reduce(
//	        0, (partialAgeResult, user) -> partialAgeResult + user.getAge(), Integer::sum);
//	}
//
//	private List<User2> createUsers() {
//		List<User2> users = new ArrayList<>();
//		users.add(new User2("Abe", 25));
//		users.add(new User2("Ben", 30));
//		users.add(new User2("Charlie", 45));
//		users.add(new User2("Dick", 28));
//		users.add(new User2("Eric", 32));
//		return users;
//	}
//
//}
//
//class User2 {
//	private String name;
//	private int age;
//
//	public User2(String name, int age) {
//		this.name = name;
//		this.age = age;
//	}
//
//	public int getAge() {
//		return age;
//	}
//}
