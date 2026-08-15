package com.bhn.general.entities.jackson;


import com.fasterxml.jackson.annotation.JsonValue;

public interface UseToStringAsValueMixIn {

    @JsonValue
    @Override
    String toString();

}
