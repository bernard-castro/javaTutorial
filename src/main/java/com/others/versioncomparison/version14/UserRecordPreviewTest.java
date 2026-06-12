package com.others.versioncomparison.version14;

import org.junit.jupiter.api.Test;

public class UserRecordPreviewTest {

    @Test
    public void testUserRecord() {
        UserRecordPreview userRecordPreview1 = new UserRecordPreview(1, "John", "john.doe@email.com");
        System.out.println(userRecordPreview1);
        System.out.println("id: " + userRecordPreview1.id());
        System.out.println("name: " + userRecordPreview1.name());
        System.out.println("email: " + userRecordPreview1.email());

        UserRecordPreview userRecordPreview2 = new UserRecordPreview(1, "John", "john.doe@email.com");
        System.out.println("equals: " + userRecordPreview1.equals(userRecordPreview2));

        System.out.println("hashCode1: " + userRecordPreview1.hashCode());
        System.out.println("hashCode2: " + userRecordPreview2.hashCode());

    }
}
