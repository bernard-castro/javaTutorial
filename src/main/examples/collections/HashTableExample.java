package collections;

import java.util.Hashtable;

public class HashTableExample {

	public static void main(String[] args) {
		Hashtable<String, String> map = new Hashtable<String, String>();
//		map.put(null, null);
		map.put("hello", "Yello");
		map.put("hello", "Hello");
		String s = map.get("hello");
		System.out.println(s);
	}

}
