package jackson;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;

public class SimpleDataBinding {

	public static void main(String[] args) throws JsonParseException, JsonMappingException, IOException {
		ObjectMapper mapper = new ObjectMapper();

		Map<String, Object> userData = mapper.readValue(new File(".\\resource", "user.json"),
				Map.class);
		mapper.writeValue(new File(".\\resource", "user-simple-data-binding-a.json"), userData);

		userData = new HashMap<String, Object>();
		Map<String, String> nameStruct = new HashMap<String, String>();
		nameStruct.put("first", "Joe");
		nameStruct.put("last", "Sixpack");
		userData.put("name", nameStruct);
		userData.put("gender", "MALE");
		userData.put("verified", Boolean.FALSE);
		userData.put("userImage", "Rm9vYmFyIQ==");
		userData.put("messages", new String[]{"msg 1","msg 2","msg 3"});

		mapper.writeValue(new File(".\\resource", "user-simple-data-binding-b.json"), userData);
	}

}
