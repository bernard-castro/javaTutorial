package systemproperties;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class SystemProperties {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		//System.out.println("example.var: " + System.getProperty("example.var"));
		Map<String, String> envMap = System.getenv();
		Set<String> keys = envMap.keySet();
		for (Iterator<String> iter = keys.iterator(); iter.hasNext();) {
			String key = iter.next();
			System.out.println("key: " + key + " value: " + envMap.get(key));
		}
		System.out.println(System.getProperty("java.io.tmpdir"));
		System.out.println(System.getProperty("TMPDIR"));
	}

}
