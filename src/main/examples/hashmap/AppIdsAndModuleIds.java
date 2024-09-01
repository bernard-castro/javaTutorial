package hashmap;

import java.util.ArrayList;
import java.util.HashMap;

public class AppIdsAndModuleIds {

	public static void main(String[] args) {
		HashMap<Integer, ArrayList<Integer>> appidsAndModuleids = new HashMap<Integer, ArrayList<Integer>>();

		appidsAndModuleids.forEach((k, v) -> {
			v.forEach(m -> {
				System.out.println(String.format("AppId: %d, moduleId: %d", k, m));
			});
		});

		ArrayList<Integer> moduleIds = new ArrayList<Integer>();
		moduleIds.add(11);
		appidsAndModuleids.put(new Integer(1), moduleIds);

		moduleIds = new ArrayList<Integer>();
		moduleIds.add(21);
		moduleIds.add(22);
		appidsAndModuleids.put(new Integer(2), moduleIds);

		moduleIds = new ArrayList<Integer>();
		moduleIds.add(31);
		moduleIds.add(32);
		moduleIds.add(33);
		appidsAndModuleids.put(new Integer(3), moduleIds);

		appidsAndModuleids.forEach((k, v) -> {
			v.forEach(m -> {
				System.out.println(String.format("AppId: %d, moduleId: %d", k, m));
			});
		});
	}
}
