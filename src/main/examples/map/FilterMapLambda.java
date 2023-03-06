package map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class FilterMapLambda {

	private static Map<String, Map<String, List<String>>> iamProjectPermissionMap = new HashMap<>();

	static {
		Map<String, List<String>> permissionMap = new HashMap<>();
		permissionMap.put("VIRTUAL_DEVICE", Arrays.asList("CREATE","READ","UPDATE", "DELETE"));
		permissionMap.put("L2-CONNECTION", Arrays.asList("CREATE","READ","UPDATE", "DELETE"));
		permissionMap.put("PORT", Arrays.asList("CREATE","READ","UPDATE", "DELETE"));
		iamProjectPermissionMap.put("project-1", permissionMap);
		permissionMap = new HashMap<>();
		permissionMap.put("VIRTUAL_DEVICE", Arrays.asList("CREATE","READ","UPDATE", "DELETE"));
		permissionMap.put("PORT", Arrays.asList("CREATE","READ","UPDATE", "DELETE"));
		iamProjectPermissionMap.put("project-2", permissionMap);
		permissionMap = new HashMap<>();
		permissionMap.put("VIRTUAL_DEVICE", Arrays.asList("CREATE","READ","UPDATE", "DELETE"));
		permissionMap.put("L2-CONNECTION", Arrays.asList("CREATE","READ","UPDATE", "DELETE"));
		permissionMap.put("PORT", Arrays.asList("CREATE","READ","UPDATE", "DELETE"));
		iamProjectPermissionMap.put("project-3", permissionMap);
	}

	public static void main(String[] args) {

		String resource = "L2-CONNECTION";
		String action = "READ";

		System.out.println(getProjectIds(resource, action));
	}

	public static Set<String> getProjectIds(String resource, String action) {
//		Set<String> projectIds = new HashSet<>();
//		iamProjectPermissionMap.forEach(
//			(k1,v1) -> {
//				v1.forEach(
//					(k2,v2) -> {
//						if (resource.equalsIgnoreCase(k2)&&v2.contains(action)) {
//							projectIds.add(k1);
//						}
//					}
//				);
//			}
//		);
//		return projectIds;

		return iamProjectPermissionMap.keySet().stream()
				.filter(projectId -> iamProjectPermissionMap.getOrDefault(projectId, Collections.emptyMap())
						.getOrDefault(resource, Collections.emptyList()).contains(action))
				.collect(Collectors.toSet());
	}
	
}
