package com.company.uber.adevent;

// 1. Define the AdEvent structure
class AdEvent {

    String adId;
    EventAdType eventType; // "impression" or "click"
    String date;      // yyyy-MM-dd
    //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    //public AdEvent(String adId, String eventType, LocalDateTime date) {
    public AdEvent(String adId, String eventType, String date) {
        this.adId = adId;
        this.eventType = eventType.equalsIgnoreCase(EventAdType.IMPRESSION.name())
                ? EventAdType.IMPRESSION :
                eventType.equalsIgnoreCase(EventAdType.CLICK.name())
                ? EventAdType.CLICK :
                null;
        //this.date = formatter.format(date);
        this.date = date;
    }
}