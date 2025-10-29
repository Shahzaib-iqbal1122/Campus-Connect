package com.example.myuniversityproject.admin.addEvent.showallEvent;

public class AdminEventModel {
    private int eventId;
    private String eventName;
    private String eventDescription;

    public AdminEventModel(int eventId, String eventName, String eventDescription) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.eventDescription = eventDescription;
    }

    public int getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public String getEventDescription() {
        return eventDescription;
    }
}
