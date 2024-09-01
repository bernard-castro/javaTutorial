package jackson;

import java.io.File;
import java.io.IOException;
import java.util.Map;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jackson.type.TypeReference;

public class DataBindingGenerics {

	public static void main(String[] args) throws JsonParseException, JsonMappingException, IOException {
		ObjectMapper mapper = new ObjectMapper();

		Map<String,User> result = mapper.readValue(new File(".\\resource", "user.json"), new TypeReference<Map<String,User>>() { });

		mapper.writeValue(new File(".\\resource", "user-data-binding-generics.json"), result);

	}

}
