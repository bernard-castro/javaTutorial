package com.util;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class HttpClientExample {

    static void main(String[] args) {
        String result = process("John Doe & Family", "reggae");
    }

    static String process(String organizer, String genre) {
        try {
            String encodedOrganizer = URLEncoder.encode(organizer, StandardCharsets.UTF_8);

            // 3. Assemble the query string
            String queryString = "organizer=" + encodedOrganizer;

            // 4. Construct the full URI string
            String fullUrl = "https://jsonmock.hackerrank.com/aappii/events?" + queryString;
            URI uri = URI.create(fullUrl);

            // 5. Initialize HttpClient and construct the HttpRequest
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .GET()
                    .build();

            // 6. Send the request and print the response body
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Response Status Code: " + response.statusCode());
            System.out.println("Response Body:\n" + response.body());
            return response.body();

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
