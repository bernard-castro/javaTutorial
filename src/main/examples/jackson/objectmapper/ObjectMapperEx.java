package jackson.objectmapper;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ObjectMapperEx {

	public static void main(String[] args) {
		ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> metaDataMap = new HashMap<>();
        metaDataMap.put("project_uuid", "1234567890");
        System.out.println("metaDataMap: " + metaDataMap);
        JsonNode metaData = objectMapper.valueToTree(metaDataMap);
        System.out.println("metaData: " + metaData);
        JsonNode jsonNode = metaData.findValue("project_uuid");
        System.out.println("jsonNode: " + jsonNode);
        if (null != jsonNode)
        	System.out.println("jsonNode.asText(): " + jsonNode.asText());
        jsonNode = metaData.findValue("non_existence");
        System.out.println("jsonNode: " + jsonNode);
	}

}
