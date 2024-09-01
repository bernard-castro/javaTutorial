package concurrency.future;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CompletableFutureEx {

	public static void main(String[] args) {
		CompletableFuture<List<String>> cf1 = CompletableFuture.supplyAsync(() -> method1());
		CompletableFuture<List<String>> cf2 = CompletableFuture.supplyAsync(() -> method2());
		CompletableFuture<List<String>> cf3 = CompletableFuture.supplyAsync(() -> method3());
		CompletableFuture.allOf(cf1, cf2, cf3);
		System.out.println("Done.");
	}

	private static List<String> method1() {
		List<String> list = new ArrayList<>();
		for (int i = 0; i < 100; i++) {
			System.out.println("AAA"+i);
			list.add("AAA"+i);
		}
		return list;
	}

	private static List<String> method2() {
		List<String> list = new ArrayList<>();
		for (int i = 0; i < 100; i++) {
			System.out.println("BBB"+i);
			list.add("BBB"+i);
		}
		return list;
	}

	private static List<String> method3() {
		List<String> list = new ArrayList<>();
		for (int i = 0; i < 100; i++) {
			System.out.println("CCC"+i);
			list.add("CCC"+i);
		}
		return list;
	}

}
