package json.gson;

import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

import com.fasterxml.jackson.core.type.TypeReference;
import com.google.gson.Gson;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class NeMessagingUtilTest {

    private final Gson gson = new Gson();

    @Test
    public void toJsonStringTest_create() {

        // Arrange
        ResourceMessagePayload message = new ResourceMessagePayload("productReferenceId", "billingAccountId", "Router", "projectId", "Test Router", "ACTIVE");

        // Act
        String result = NeMessagingUtil.toJsonString(message);

        // Assert
        assertEquals(this.gson.toJson(message), result);

    }

    @Test
    public void toJsonStringTest_update() {

        // Arrange
        Map<String, String> payload = new HashMap<>();
        payload.put("key1", "value1");
        payload.put("key2", "value2");
        ResourceMessagePayload message = new ResourceMessagePayload("productReferenceId", "projectId", "1-1234", "0111", "TestRouter_Updated", payload);

        // Act
        String result = NeMessagingUtil.toJsonString(message);

        // Assert
        assertEquals(this.gson.toJson(message), result);

    }

    @Test
    public void toJsonStringTest_delete() {

        // Arrange
        ResourceMessagePayload message = new ResourceMessagePayload("productReferenceId", "projectId");

        // Act
        String result = NeMessagingUtil.toJsonString(message);

        // Assert
        assertEquals(this.gson.toJson(message), result);

    }

    @Test
    public void toJsonStringTest_null() {

        // Arrange
        ResourceMessagePayload message = null;

        // Act
        String result = NeMessagingUtil.toJsonString(message);

        // Assert
        assertEquals("{}", result);

    }

    @Test
    public void getValueTest_string_existing() {

        // Arrange
        String productReferenceId = "productReferenceId1234";
        ResourceMessagePayload message = new ResourceMessagePayload(productReferenceId, "11223344", "Router", "projectId", "Test Router", "ACTIVE");

        // Act
        String result = NeMessagingUtil.getValue(NeMessagingUtil.toJsonString(message), "productReferenceId");

        // Assert
        assertEquals(productReferenceId, result);

    }

    @Test
    public void getValueTest_object_existing() {

        // Arrange
        String productReferenceId = "productReferenceId1234";
        ResourceMessagePayload message = new ResourceMessagePayload(productReferenceId, "11223344", "Router", "projectId", "Test Router", "ACTIVE");

        // Act
        String result = NeMessagingUtil.getValue(message, "productReferenceId");

        // Assert
        assertEquals(productReferenceId, result);

    }

    @Test
    public void getValueTest_string_not_existing() {

        // Arrange
        ResourceMessagePayload message = new ResourceMessagePayload("productReferenceId1234", "11223344", "Router", "projectId", "Test Router", "ACTIVE");

        // Act
        String result = NeMessagingUtil.getValue(NeMessagingUtil.toJsonString(message), "notExistingAttribute");

        // Assert
        assertNull(result);

    }

    @Test
    public void getValueTest_object_not_existing() {

        // Arrange
        ResourceMessagePayload message = new ResourceMessagePayload("productReferenceId1234", "11223344", "Router", "projectId", "Test Router", "ACTIVE");

        // Act
        String result = NeMessagingUtil.getValue(message, "notExistingAttribute");

        // Assert
        assertNull(result);

    }

    @Test
    public void readValue() {

        // Arrange
        ResourceMessagePayload rmp = new ResourceMessagePayload("productReferenceId1234", "11223344", "Router", "projectId", "Test Router", "ACTIVE");
        ResponseEntity responseEntity = new ResponseEntity(rmp, HttpStatus.OK);
        TypeReference tr = new TypeReference<ResourceMessagePayload>() {
        };

        // Act
        ResourceMessagePayload result = (ResourceMessagePayload) NeMessagingUtil.readValue(responseEntity, tr);

        // Assert
        assertNotNull(result);
        assertEquals(rmp.getProductReferenceId(), result.getProductReferenceId());
        assertEquals(rmp.getBillingAccountId(), result.getBillingAccountId());
        assertEquals(rmp.getProductType(), result.getProductType());
        assertEquals(rmp.getProjectId(), result.getProjectId());
        assertEquals(rmp.getName(), result.getName());
        assertEquals(rmp.getStatus(), result.getStatus());

    }

}
