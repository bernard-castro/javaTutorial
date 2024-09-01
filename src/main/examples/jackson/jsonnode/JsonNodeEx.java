package jackson.jsonnode;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jackson.objectmapper.ObjectMapperUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Slf4j
public class JsonNodeEx {

    public static final String IS_NE_PROVISIONING = "IS_NE_PROVISIONING";
    public static final String ANOTHER_KEY = "ANOTHER_KEY";
    public static final String DUMMY = "DUMMY";

    public static void main(String []args) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.convertValue("NewName", JsonNode.class);
        log.info("\"{}\"", node);
        log.info("\"{}\"", "NewName");

        ConnectionSideAdditionalInfo additionalInfo1 = new ConnectionSideAdditionalInfo();
        additionalInfo1.setKey(IS_NE_PROVISIONING);
        additionalInfo1.setValue("true");

        ConnectionSideAdditionalInfo additionalInfo2 = new ConnectionSideAdditionalInfo();
        additionalInfo2.setKey(ANOTHER_KEY);
        additionalInfo2.setValue("some_key");

        ConnectionSideAdditionalInfo additionalInfo3 = new ConnectionSideAdditionalInfo();
        additionalInfo3.setKey(DUMMY);
        additionalInfo3.setValue("dummy");

        List<ConnectionSideAdditionalInfo> additionalInfoList1 = new ArrayList<>();
        additionalInfoList1.add(additionalInfo1);
        additionalInfoList1.add(additionalInfo2);
        additionalInfoList1.add(additionalInfo3);

        JsonNode additionalInfo = buildAdditionalInfo(additionalInfoList1);
        System.out.println("jsonNode: " + additionalInfo);

        List<AdditionalInfo> additionalInfoList2
                = ObjectMapperUtil.INSTANCE.get().readValue(ObjectMapperUtil.INSTANCE.get().writeValueAsString(additionalInfo),
                new TypeReference<List<AdditionalInfo>>() {
                });
        System.out.println("additionalInfoList2: " + additionalInfoList2);
    }

    public static JsonNode buildAdditionalInfo(List<ConnectionSideAdditionalInfo> additionalInfoList) throws JsonProcessingException {
        System.out.println("additionalInfoList: " + additionalInfoList);
        if (CollectionUtils.isNotEmpty(additionalInfoList)) {
            removeAttributeFromAdditionalInfo(additionalInfoList, DUMMY);
            String jsonString = ObjectMapperUtil.INSTANCE.get().writeValueAsString(additionalInfoList);
            System.out.println("jsonString: " + jsonString);
            return ObjectMapperUtil.INSTANCE.get().readValue(jsonString, JsonNode.class);
        }
        return null;
    }

    public static void removeAttributeFromAdditionalInfo(List<ConnectionSideAdditionalInfo> additionalInfoList, String key) {
        ConnectionSideAdditionalInfo additionalInfo = additionalInfoList.stream().filter(connectionAdditionalInfo1 ->
                key.equalsIgnoreCase(connectionAdditionalInfo1.getKey())).findFirst().orElse(null);
        if (Objects.nonNull(additionalInfo)) {
            additionalInfoList.remove(additionalInfo);
        }
    }
}
