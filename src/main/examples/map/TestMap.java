package map;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class TestMap {

	private static ObjectMapper mapper = new ObjectMapper();
	public static void main(String[] args) {
		Map<String, Object> roleMap = new HashMap<String, Object>();
		Object obj = roleMap.get("something");
		System.out.println(obj);
		obj = roleMap.get(null);
		System.out.println(obj);

		roleMap.put("key1", "value1");
		roleMap.put("key2", "value2");
		roleMap.put("key3", true);
		roleMap.put("key4", 12);
		System.out.println(roleMap);
		try {
			System.out.println(mapper.writeValueAsString(roleMap));
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		roleMap.put("Display_Success_Msg", true);

		// if (roleMap.get("Display_Success_Msg"))

		Map<String, String> sampleMap = new HashMap<>();
		System.out.println("sampleMap: " + sampleMap);
	}

}
