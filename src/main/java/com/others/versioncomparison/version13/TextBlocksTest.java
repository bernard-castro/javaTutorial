package com.others.versioncomparison.version13;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class TextBlocksTest {

    String JSON_STRING
            = "{\r\n" + "\"name\" : \"Baeldung\",\r\n" + "\"website\" : \"https://www.%s.com/\"\r\n" + "}";
    String TEXT_BLOCK_JSON = """
            {
                "name" : "Baeldung",
                "website" : "https://www.%s.com/"
            }
            """;

    @Test
    public void whenTextBlocks_thenStringOperationsWorkSame() {
        assertTrue(TEXT_BLOCK_JSON.contains("Baeldung"));
        assertTrue(TEXT_BLOCK_JSON.indexOf("www") > 0);
        assertTrue(TEXT_BLOCK_JSON.length() > 0);
    }

}
