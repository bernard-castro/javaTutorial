package json.gson;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.io.IOException;


public class NeMessagingUtil {

    private static final Logger logger = LoggerFactory.getLogger(NeMessagingUtil.class);

    /**
     * A static and final instance of Gson
     */
    public static final Gson gson = new Gson();

    /**
     * A static and final instance of Object Mapper
     */
    private static ObjectMapper mapper = new ObjectMapper();

    static {
        NeMessagingUtil.mapper.addMixIn(ResponseEntity.class, ResponseEntityMixin.class);
        NeMessagingUtil.mapper.addMixIn(HttpStatus.class, HttpStatusMixIn.class);
    }
    /**
     * Converts ResourceMessagePayload to JSON string
     *
     * @param messagePayload The ResourceMessagePayload object
     * @return ResourceMessagePayload in JSON string format
     */
    public static String toJsonString(ResourceMessagePayload messagePayload) {
        if (null != messagePayload) {
            return NeMessagingUtil.gson.toJson(messagePayload);
        } else {
            return "{}";
        }
    }

    /**
     * Retrieves the value of an attribute from a JSON string
     *
     * @param jsonString The JSON string
     * @param fieldName  The attribute name
     * @return The attribute value
     */
    public static String getValue(String jsonString, String fieldName) {
        JsonObject jsonObject = NeMessagingUtil.gson.fromJson(jsonString, JsonObject.class);
        JsonElement jsonElement = jsonObject.get(fieldName);
        if (null != jsonElement) {
            return jsonElement.getAsString();
        } else {
            return null;
        }
    }

    /**
     * Retrieves the value of an attribute from a JSON object
     *
     * @param jsonObj   The JSON object
     * @param fieldName The attribute name
     * @return The attribute value
     */
    public static String getValue(Object jsonObj, String fieldName) {
        JsonObject jsonObject = NeMessagingUtil.gson.fromJson(NeMessagingUtil.gson.toJson(jsonObj), JsonObject.class);
        JsonElement jsonElement = jsonObject.get(fieldName);
        if (null != jsonElement) {
            return jsonElement.getAsString();
        } else {
            return null;
        }
    }

    /**
     * Converts ResponseEntity to desired object reference type.
     *
     * @param responseEntity The response entity
     * @param t Object reference type
     * @param <T> The object reference type
     *
     * @return
     */
    public static <T> T readValue(ResponseEntity responseEntity, TypeReference<T> t) {
        T result = null;
        try {
            result = mapper.readValue(NeMessagingUtil.mapper.writeValueAsString(responseEntity.getBody()), t);
        } catch (IOException e) {
            logger.error(e.getMessage());
        }
        return result;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private class ResponseEntityMixin {
        @JsonCreator
        public ResponseEntityMixin(@JsonProperty("body") Object body,
                                   @JsonDeserialize(as = LinkedMultiValueMap.class) @JsonProperty("headers") MultiValueMap<String, String> headers,
                                   @JsonProperty("statusCodeValue") HttpStatus status) {
        }
    }

    private class HttpStatusMixIn {

        @JsonCreator
        public HttpStatus resolve(int statusCode) {
            return HttpStatus.NO_CONTENT;
        }
    }
}
