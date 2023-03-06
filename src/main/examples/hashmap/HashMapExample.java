package hashmap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class HashMapExample {

	public static void main(String[] args) {
		Map<String, String> fields = new HashMap<String, String>();
		fields.put("key1", "1");
		System.out.println("fields.get(\"key2\"): " + fields.get("key2"));

		
        List<String> requestIds1 = new ArrayList<String>();
        requestIds1.add("requestId1");
		Map<String, Object> map = new LinkedHashMap<>();
		map.put("REQ_IDS", requestIds1);

		List<String> requestIds2 = (List<String>) map.get("REQ_IDS");
		System.out.println(requestIds2);
	}

}
