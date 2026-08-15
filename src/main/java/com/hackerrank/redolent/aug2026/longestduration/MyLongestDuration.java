package com.hackerrank.redolent.aug2026.longestduration;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import com.google.gson.Gson;

public class MyLongestDuration {
    private final String BASE_URL = "https://jsonmock.hackerrank.com/api/events";
    private final HttpClient HTTP_CLIENT = HttpClient.newHttpClient();
    private final Gson GSON = new Gson();

    public String findLongestDuration(String organizer, String genre) {
        String returnEventId = "-1";
        if (organizer == null || genre == null) {
            return returnEventId;
        }
        String encodedOrganizer = URLEncoder.encode(organizer, StandardCharsets.UTF_8);
        int page = 1;
        int totalPages = 1;
        int maxEventDuration = 0;
        while (page <= totalPages) {
            EventResponse response = callAPI(encodedOrganizer, page);
            if (page == 1) {
                totalPages = response.totalPages;
            }
            if (response.data != null && !response.data.isEmpty()) {
                for (Data event : response.data) {
                    if (event.genres != null && event.genres.contains(genre)) {
                        if (event.duration > maxEventDuration) {
                            maxEventDuration = event.duration;
                            returnEventId = event.id;
                        } else if (event.duration == maxEventDuration) {
                            if (event.id.compareTo(returnEventId) < 0) {
                                returnEventId = event.id;
                            }
                        }
                    }
                }
            }
            page++;
        }
        return returnEventId;
    }

    private EventResponse callAPI(String organizer, int page) {
        String url = BASE_URL + "?organized_by=" + organizer + "&page=" + page;
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response;
        try {
            response = HTTP_CLIENT.send(httpRequest, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
        return GSON.fromJson(response.body(), EventResponse.class);
    }
}
