package com.java.review.uber.businessphone.adevent;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// 1. Define the AdEvent structure
class AdEvent {

    String adId;
    EventAdType eventType; // "impression" or "click"
    String date;      // yyy-MM-dd
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public AdEvent(String adId, String eventType, LocalDateTime date) {
        this.adId = adId;
        this.eventType = eventType.equalsIgnoreCase(EventAdType.IMPESSIONS.name())
                ? EventAdType.IMPESSIONS :
                eventType.equalsIgnoreCase(EventAdType.CLICK.name())
                        ? EventAdType.CLICK :
                        null;
        this.date = formatter.format(date);
    }
}