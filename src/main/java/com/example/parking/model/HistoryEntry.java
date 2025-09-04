package com.example.parking.model;

import java.time.LocalDateTime;

public class HistoryEntry {
    private String name;
    private String numberPlate;
    private String type;
    private int sessionId;
    private int spotId;
    private String subscription;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;

    // Constructor + Getters

    public HistoryEntry(String name, String numberPlate, String type, int sessionId, int spotId, String subscription, LocalDateTime checkIn, LocalDateTime checkOut) {
        this.name = name;
        this.numberPlate = numberPlate;
        this.type = type;
        this.sessionId = sessionId;
        this.spotId = spotId;
        this.subscription = subscription;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public HistoryEntry(String name, String numberPlate, String type, int sessionId, int spotId, String subscription, LocalDateTime checkIn) {
        this.name = name;
        this.numberPlate = numberPlate;
        this.type = type;
        this.sessionId = sessionId;
        this.spotId = spotId;
        this.subscription = subscription;
        this.checkIn = checkIn;
    }

    public String getName() {
        return name;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public String getType() {
        return type;
    }

    public int getSessionId() {
        return sessionId;
    }

    public int getSpotId() {
        return spotId;
    }

    public String getSubscription() {
        return subscription;
    }

    public LocalDateTime getCheckIn() {
        return checkIn;
    }

    public LocalDateTime getCheckOut() {
        return checkOut;
    }
}

