package string;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringsEx {

	public static void main(String[] args) {
		Set<String> set = Stream.of(UUID.randomUUID().toString(), UUID.randomUUID().toString()).collect(Collectors.toSet());
		String sql = String.format(" and connection_.metadata ->> 'project_uuid' in ('%s') ", !(1!=1) ? String.join("','", set):"invalid projectIds");
		System.out.println(sql);
	}

}
