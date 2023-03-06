package jsonnode;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class JsonNodeEx {
    public static void main(String []args) {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.convertValue("NewName", JsonNode.class);
        log.info("\"{}\"", node);
        log.info("\"{}\"", "NewName");
    }
}
