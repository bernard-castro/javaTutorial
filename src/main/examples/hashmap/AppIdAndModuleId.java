package hashmap;

import java.util.HashMap;
import java.util.Map;

public class AppIdAndModuleId {

	public static void main(String[] args) {
		Map<Integer, Integer> appIdsAndModuleId = new HashMap<Integer, Integer>();

		System.out.println(String.format("appIdsAndModuleId: %d", appIdsAndModuleId.size()));
		appIdsAndModuleId.forEach((k, v) -> {
			System.out.println(String.format("AppId: %d, moduleId: %d", k, v));
		});

	}
}
