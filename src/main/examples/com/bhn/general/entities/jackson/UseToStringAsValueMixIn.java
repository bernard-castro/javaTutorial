package com.bhn.general.entities.jackson;

import org.codehaus.jackson.annotate.JsonValue;

public interface UseToStringAsValueMixIn {

    @JsonValue @Override public String toString();

}
