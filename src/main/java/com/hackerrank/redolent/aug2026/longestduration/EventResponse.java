package com.hackerrank.redolent.aug2026.longestduration;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class EventResponse {
    //int page;
    //@JsonProperty("per_page")
    //int perPage;
    //int total;
    @JsonProperty("total_pages")
    int totalPages;
    List<Data> data;

    static void main() {
        String event = """
                {
                  "page": 1,
                  "per_page": 20,
                  "total": 100,
                  "total_pages": 5,
                  "data": [
                    {
                    "id": "cf52291f-dbcf-4f88-9fd9-1eb0e8ab3c4a"
                    "name": "jbirEOtmfU",
                    "genres": [
                      "Reggae",
                      "Electronic",
                    ],
                    "ticket_prices": [
                      23,
                      50,
                      157
                    ],
                    "capacity_left": 2717,
                    "people_registered": 168,
                    "duration": 5,
                    "date": "2024-05-11T13:20:42.118Z",
                    "country": "Argentina"
                    ,
                    "organized
                    _
                    by": "empower integrated markets"
                    ,
                    "type": "outdoor"
                    },
                  ]
                }
                """;
    }
}
