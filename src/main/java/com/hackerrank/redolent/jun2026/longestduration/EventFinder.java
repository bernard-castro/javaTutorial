package com.hackerrank.redolent.jun2026.longestduration;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class EventFinder {

    private static final String BASE_URL = "https://jsonmock.hackerrank.com/api/events";
    private static final HttpClient CLIENT = HttpClient.newHttpClient();

    public String longestDuration(String organizer, String genre) throws Exception {
        int page = 1;

        // Initial request to get total_pages
        String initialUrl = BASE_URL + "?organized_by=" + organizer + "&page=" + page;
        JSONObject initialResponse = fetchJson(initialUrl);
        int totalPages = initialResponse.getInt("total_pages");

        int maxDuration = 0;
        JSONObject maxDurationEvent = null;

        while (true) {
            String url = BASE_URL + "?organized_by=" + organizer + "&page=" + page;
            JSONObject response = fetchJson(url);
            JSONArray data = response.getJSONArray("data");

            for (int i = 0; i < data.length(); i++) {
                JSONObject event = data.getJSONObject(i);
                JSONArray genres = event.getJSONArray("genres");
                int duration = event.getInt("duration");

                boolean hasGenre = genresContains(genres, genre);

                if (hasGenre && duration > maxDuration) {
                    maxDuration = duration;
                    maxDurationEvent = event;
                } else if (hasGenre && duration == maxDuration && maxDurationEvent != null) {
                    if (organizer.compareTo(maxDurationEvent.getString("name")) < 0) {
                        maxDurationEvent = event;
                    }
                }
            }

            if (page > totalPages) break;
            page++;
        }

        if (maxDurationEvent == null) {
            return "-1";
        }
        return String.valueOf(maxDurationEvent.get("id"));
    }

    private boolean genresContains(JSONArray genres, String genre) throws JSONException {
        for (int i = 0; i < genres.length(); i++) {
            if (genres.getString(i).equals(genre)) {
                return true;
            }
        }
        return false;
    }

    private JSONObject fetchJson(String url) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
        return new JSONObject(response.body());
    }

    static void main(String[] args) throws Exception {
        EventFinder finder = new EventFinder();
        String result = finder.longestDuration("SomeOrganizer", "SomeGenre");
        System.out.println(result);
    }
}