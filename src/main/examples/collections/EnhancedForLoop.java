package collections;

import java.util.ArrayList;
import java.util.List;

public class EnhancedForLoop {

	public static void main(String args[]) {
		List<String> list = new ArrayList<String>();
		list.add("1");
		list = null;
		print(list);
	}

	static void print(List<String> list) {
		for (String str: list) {
			System.out.println(str);
		}
	}
}
