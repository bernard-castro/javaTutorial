package collections;

import java.util.HashMap;

public class HashMapExample {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put(null, "hello");
		map.put(null, null);
		map.put(null, "Hello");
		map.put("s", "es");
		map.put("s", "eses");
		System.out.println(map.get(null));
		System.out.println(map.get("s"));
	}

}
