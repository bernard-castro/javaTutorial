package collections;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class ConcurrentHashMapExample {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		ConcurrentMap<String, String> map = new ConcurrentHashMap<String, String>();
//		map.put(null, null);
		map.put("s", "es");
		map.put("s", "eses");
		System.out.println(map.get("s"));
	}

}
