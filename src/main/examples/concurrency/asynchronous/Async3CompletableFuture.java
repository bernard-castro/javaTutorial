package concurrency.asynchronous;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Async3CompletableFuture {

	public static void main(String[] args) {
		log.info("BEGIN1of4");
		CompletableFuture<List<String>> strings = CompletableFuture.supplyAsync(() -> strings());
		log.info("BEGIN2of4");
		CompletableFuture<List<Integer>> ints = CompletableFuture.supplyAsync(() -> ints());
		log.info("BEGIN3of4");
        CompletableFuture.allOf(strings, ints).join();
		log.info("BEGIN4of4");
		while (!strings.isDone() || !ints.isDone()) {
			if ((!strings.isDone()))
				System.out.println("strings is not finished yet...");
			if ((!ints.isDone()))
				System.out.println("ints is not finished yet...");
		}
		List<String> resultStrs = new ArrayList<>();
		try {
			resultStrs = strings.get();
		} catch (InterruptedException e) {
			e.printStackTrace();
		} catch (ExecutionException e) {
			e.printStackTrace();
		}
		log.info(resultStrs.toString());
		List<Integer> resultInts = new ArrayList<>();
		try {
			resultInts = ints.get();
		} catch (InterruptedException e) {
			e.printStackTrace();
		} catch (ExecutionException e) {
			e.printStackTrace();
		}
		log.info(resultInts.toString());
		log.info("END");
	}

	private static List<String> strings() {
		 List<String> strs = new ArrayList<>();

		sleep();
		String str = "zero";
		strs.add(str);
		log.info(str);
		sleep();
		str = "one";
		strs.add(str);
		log.info(str);
		sleep();
		str = "two";
		strs.add(str);
		log.info(str);
		sleep();
		str = "three";
		strs.add(str);
		log.info(str);
		sleep();
		str = "four";
		strs.add(str);
		log.info(str);
		sleep();
		str = "five";
		strs.add(str);
		log.info(str);

		return strs;
	}

	private static List<Integer> ints() {
		List<Integer> ints = new ArrayList<>();

		sleep();
		Integer i = Integer.valueOf(0);
		for (int x=0; i<6; x++) {
			i = Integer.valueOf(x);
			ints.add(i);
			log.info(i.toString());
			//sleep();
		}

		return ints;
	}

	private static void sleep() {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
