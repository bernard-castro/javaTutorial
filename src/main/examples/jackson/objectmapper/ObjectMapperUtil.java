package jackson.objectmapper;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.*;
//import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public enum ObjectMapperUtil {

    INSTANCE;

    private final ObjectMapper mapper;

    ObjectMapperUtil() {
        this.mapper = create();
    }

    private static ObjectMapper create() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        mapper.configure(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT, true);
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        //mapper.registerModule(new JavaTimeModule());

        final DeserializationConfig originalConfig = mapper.getDeserializationConfig();
        final DeserializationConfig newConfig = originalConfig
                .with(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS)
                .with(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES)
                .with(MapperFeature.ACCEPT_CASE_INSENSITIVE_VALUES);
        mapper.setConfig(newConfig);
        return mapper;
    }

    public ObjectMapper get() {
        return this.mapper;
    }


}