package com.java.review.uber.businessphone.adevent;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 3. Ad Tracker System
public class AdTracker {
    // Map<AdId, Map<Date, Metrics>>
    private Map<String, Map<String, Metrics>> dataStore = new HashMap<>();
    private int MAX_WINDOW = 3;
    private int MAX_CLICKS = 5;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public void consumeAdEvent(List<AdEvent> events) {
        for (AdEvent event : events) {
            dataStore.putIfAbsent(event.adId, new HashMap<>());
            dataStore.get(event.adId).putIfAbsent(event.date, new Metrics());

            Metrics m = dataStore.get(event.adId).get(event.date);
            if (EventAdType.IMPESSIONS == event.eventType) {
                m.impressions++;
            } else if (EventAdType.CLICK == event.eventType) {
                m.clicks++;
            }
        }
    }

    public void getHistoricalMetrics(String adId) {
        Map<String, Metrics> adData = dataStore.get(adId);
        if (adData == null) {
            System.out.println("No data for " + adId);
            return;
        }
        for (Map.Entry<String, Metrics> entry : adData.entrySet()) {
            System.out.println("Date: " + entry.getKey() + 
                ", Impressions: " + entry.getValue().impressions + 
                ", Clicks: " + entry.getValue().clicks);
        }
    }

    // Example logic: Identifies ads with > X impressions but 0 clicks
    public boolean hasLowPerformance(String adId, String date, int minImpressions) {
        Metrics m = dataStore.getOrDefault(adId, new HashMap<>()).get(date);
        return m != null && m.impressions >= minImpressions && m.clicks == 0;
    }

    public static void main(String[] args) {
        AdTracker tracker = new AdTracker();
        List<AdEvent> adEvents = new ArrayList<>();
        adEvents.add(new AdEvent("ad1", "impression", LocalDateTime.parse("2023-10-01")));
        adEvents.add(new AdEvent("ad1", "click", LocalDateTime.parse("2023-10-01")));
        adEvents.add(new AdEvent("ad1", "impression", LocalDateTime.parse("2023-10-01")));
        adEvents.add(new AdEvent("ad2", "click", LocalDateTime.parse("2023-10-01")));
        adEvents.add(new AdEvent("ad2", "impression", LocalDateTime.parse("2023-10-01")));

        // Simulating incoming events
        System.out.println("--- Ad 1 Metrics ---");
        tracker.getHistoricalMetrics("ad1");
        
        System.out.println("--- Low Performance Check (Ad 2) ---");
        boolean lowPerf = tracker.hasLowPerformance("ad2", "2023-10-01", 2);
        System.out.println("Ad 2 is low performing: " + lowPerf);
    }
}