package com.others.versioncomparison.version14;

import com.google.gson.Gson;

public record UserRecordPreview(int id, String name, String email) {
    // constructor, getters, equals, hashCode and toString methods
    // are added automatically

    // avoided toString() format - UserRecordPreview[id=1, name=John, email=john.doe@email.com]
    @Override
    public String toString() {
        return new Gson().toJson(this);
    }
}
