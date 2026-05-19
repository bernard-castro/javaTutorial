package com.bhn.general.entities.jackson;

import static com.fasterxml.jackson.databind.SerializationFeature.*;

import com.bhn.general.util.Guid;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.ObjectMapper;

public class EntityObjectMapper extends ObjectMapper {

    public EntityObjectMapper(Module... modules) {
        super();

        // allow empty beans
        disable(FAIL_ON_EMPTY_BEANS);

        // write dates out as string (not milliseconds since epoch <- timestamp)
        disable(WRITE_DATES_AS_TIMESTAMPS);

        // tell Guids to serialize using toString
        addMixIn(Guid.class, UseToStringAsValueMixIn.class);

        // don't serialize nulls
        //disable(WRITE_NULL_MAP_VALUES);
        //setSerializationInclusion(JsonSerialize.Inclusion.NON_NULL);
        setDefaultPropertyInclusion(JsonInclude.Value.construct(JsonInclude.Include.NON_NULL, JsonInclude.Include.NON_NULL));

        for (Module module : modules) {
            registerModule(module);
        }
    }

    public EntityObjectMapper enableIndent() {
        enable(INDENT_OUTPUT);
        return this;
    }

}
