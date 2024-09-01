package jackson;

import java.io.File;
import java.io.IOException;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;

public class FullDataBinding {

	public static void main(String[] args) throws JsonParseException, JsonMappingException, IOException {
		ObjectMapper mapper = new ObjectMapper();
		File file = new File(".\\resource","user.json");
		User user = mapper.readValue(file, User.class);
		System.out.println(user);
		mapper.writeValue(new File(".\\resource","user-full-data-binding.json"), user);
	}

}
