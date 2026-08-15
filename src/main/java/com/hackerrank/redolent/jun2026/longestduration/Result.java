package com.hackerrank.redolent.jun2026.longestduration;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import com.google.gson.Gson;

class Result {

    /*
     * Complete the 'longestDuration' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts the following parameters:
     * 1. STRING organizer
     * 2. STRING genre
     * API URL: https://jsonmock.hackerrank.com/api/events?organized_by==<organizer>
     */
    public static String longestDuration(String organizer, String genre) {
        try {
            String encodedOrganizer = URLEncoder.encode(organizer, StandardCharsets.UTF_8);
            String baseUrl = "https://jsonmock.hackerrank.com/api/events?organized_by=" + encodedOrganizer;
            Gson gson = new Gson();
            String bestId = "-1";
            int highestDuration = -1;
            int page = 1;
            int totalPages = 1;
            while (page <= totalPages) {
                String json = getJson(baseUrl + "&page=" + page);
                ApiResponse response = gson.fromJson(json, ApiResponse.class);
                totalPages = response.total_pages;
                for (Event event : response.data) {
                    if (event.genres != null && event.genres.contains(genre)) {
                        if (event.duration > highestDuration) {
                            highestDuration = event.duration;
                            bestId = event.id;
                        } else if (event.duration == highestDuration && event.id.compareTo(bestId) < 0) {
                            bestId = event.id;
                        }
                    }
                }
                page++;
            }
            return bestId;
        } catch (Exception e) {
            return "-1";
        }
    }

    private static String getJson(String url) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

}
