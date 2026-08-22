package com.company.uber.adevent;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 3. Ad Tracker System
public class AdTracker {
    // Map<AdId, Map<Date, Metrics>>
    private final Map<String, Map<String, Metrics>> dataStore = new HashMap<>();
    private final int MAX_WINDOW = 3;
    private final int MAX_CLICKS = 5;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public void consumeAdEvent(List<AdEvent> events) {
        for (AdEvent event : events) {
            dataStore.putIfAbsent(event.adId, new HashMap<>());
            dataStore.get(event.adId).putIfAbsent(event.date, new Metrics());

            Metrics m = dataStore.get(event.adId).get(event.date);
            if (EventAdType.IMPRESSION == event.eventType) {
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

    // Example logic: Identifies ads with >= X impressions but 0 clicks
    public boolean hasLowPerformance(String adId, String date, int minImpressions) {
        Metrics m = dataStore.getOrDefault(adId, new HashMap<>()).get(date);
        return m != null && m.impressions >= minImpressions && m.clicks == 0;
    }

    static void main(String[] args) {
        List<AdEvent> adEvents = new ArrayList<>();
//        adEvents.add(new AdEvent("ad1", "impression", LocalDateTime.parse("2023-10-01")));
//        adEvents.add(new AdEvent("ad1", "click", LocalDateTime.parse("2023-10-01")));
//        adEvents.add(new AdEvent("ad1", "impression", LocalDateTime.parse("2023-10-01")));
//        adEvents.add(new AdEvent("ad2", "click", LocalDateTime.parse("2023-10-01")));
//        adEvents.add(new AdEvent("ad2", "impression", LocalDateTime.parse("2023-10-01")));
        adEvents.add(new AdEvent("ad1", "impression", "2023-10-01"));
        adEvents.add(new AdEvent("ad1", "click", "2023-10-01"));
        adEvents.add(new AdEvent("ad1", "impression", "2023-10-01"));
        adEvents.add(new AdEvent("ad1", "click", "2023-10-01"));
        adEvents.add(new AdEvent("ad2", "impression", "2023-10-02"));
        adEvents.add(new AdEvent("ad2", "click", "2023-10-02"));
        adEvents.add(new AdEvent("ad3", "impression", "2023-10-03"));
        adEvents.add(new AdEvent("ad3", "impression", "2023-10-03"));
        adEvents.add(new AdEvent("ad3", "impression", "2023-10-03"));

        AdTracker tracker = new AdTracker();
        // consume all events
        tracker.consumeAdEvent(adEvents);

        // Simulating incoming events
        System.out.println("--- Ad 1 Metrics ---");
        tracker.getHistoricalMetrics("ad1");
        System.out.println("--- Ad 2 Metrics ---");
        tracker.getHistoricalMetrics("ad2");
        System.out.println("--- Ad 3 Metrics ---");
        tracker.getHistoricalMetrics("ad3");

        System.out.println();

        System.out.println("--- Low Performance Check (Ad 1) ---");
        boolean lowPerf1 = tracker.hasLowPerformance("ad1", "2023-10-01", 2);
        System.out.println("Ad 1 is low performing: " + lowPerf1);

        System.out.println("--- Low Performance Check (Ad 2) ---");
        boolean lowPerf2 = tracker.hasLowPerformance("ad2", "2023-10-02", 2);
        System.out.println("Ad 2 is low performing: " + lowPerf2);

        System.out.println("--- Low Performance Check (Ad 3) ---");
        boolean lowPerf3 = tracker.hasLowPerformance("ad3", "2023-10-03", 2);
        System.out.println("Ad 3 is low performing: " + lowPerf3);

    }

}