package treeset;

import java.util.NavigableSet;
import java.util.TreeSet;

public class TreeSetEx {

	public static void main(String[] args) {

		TreeSet<Integer> tsA = new TreeSet<>();
		tsA.add(1);
		tsA.add(3);
		tsA.add(5);
		tsA.add(7);
		tsA.add(9);
		tsA.add(2);
		tsA.add(4);
		tsA.add(6);
		tsA.add(8);
		System.out.println(tsA);
		NavigableSet<Integer> tsD = tsA.descendingSet();
		System.out.println(tsD);
	}

}
