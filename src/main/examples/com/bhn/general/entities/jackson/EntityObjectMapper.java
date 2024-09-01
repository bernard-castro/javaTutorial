package com.bhn.general.entities.jackson;

import org.codehaus.jackson.map.Module;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jackson.map.SerializationConfig;
import org.codehaus.jackson.map.annotate.JsonSerialize;

import com.bhn.general.util.Guid;

public class EntityObjectMapper extends ObjectMapper {

    public EntityObjectMapper(Module... modules) {
        super();

        // allow empty beans
        disable(SerializationConfig.Feature.FAIL_ON_EMPTY_BEANS);

        // write dates out as string (not milliseconds since epoch <- timestamp)
        disable(SerializationConfig.Feature.WRITE_DATES_AS_TIMESTAMPS);

        // tell Guids to serialize using toString
        getSerializationConfig().addMixInAnnotations(Guid.class, UseToStringAsValueMixIn.class);

        // don't serialize nulls
        disable(SerializationConfig.Feature.WRITE_NULL_MAP_VALUES);
        setSerializationInclusion(JsonSerialize.Inclusion.NON_NULL);
        
        for (Module module : modules) {
            registerModule(module);
        }
    }

    public EntityObjectMapper enableIndent() {
        enable(SerializationConfig.Feature.INDENT_OUTPUT);
        return this;
    }

}
