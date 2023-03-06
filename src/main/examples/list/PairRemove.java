package list;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.tuple.Pair;

public class PairRemove {

	public static void main(String[] args) {
		Set<Pair<Integer, Integer>> pairs = new HashSet<>();
		Pair<Integer, Integer> pair = Pair.of(1, 1);
		pairs.add(pair);
		pair = Pair.of(2, 2);
		pairs.add(pair);
		pair = Pair.of(3, 3);
		pairs.add(pair);
		pair = Pair.of(4, 4);
		pairs.add(pair);
		pair = Pair.of(5, 5);
		pairs.add(pair);
		pair = Pair.of(6, 6);
		pairs.add(pair);
		pair = Pair.of(7, 7);
		pairs.add(pair);

		System.out.println(pairs);

		pair = Pair.of(4, 4);
		pairs.add(pair);
		pair = Pair.of(5, 5);
		pairs.add(pair);
		pair = Pair.of(6, 6);
		pairs.add(pair);
		pair = Pair.of(7, 7);
		pairs.add(pair);

		System.out.println(pairs);
		List<Pair<Integer, Integer>> pairsDummy = new ArrayList<>();
		pairs.removeAll(pairsDummy);
		System.out.println(pairs);

		pairs.remove(Pair.of(2, 2));
		pairs.remove(Pair.of(4, 4));
		pairs.remove(Pair.of(6, 6));
		System.out.println(pairs);

		List<Pair<Integer, Integer>> pairsRem = new ArrayList<>();
		Pair<Integer, Integer> pairRem = Pair.of(1, 1);
		pairsRem.add(pairRem);
		pairRem = Pair.of(3, 3);
		pairsRem.add(pairRem);
		pairRem = Pair.of(5, 5);
		pairsRem.add(pairRem);
		pairRem = Pair.of(7, 7);
		pairsRem.add(pairRem);

		pairs.removeAll(pairsRem);
		System.out.println(pairs);

	}
}
