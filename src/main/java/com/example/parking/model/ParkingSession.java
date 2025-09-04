package com.example.parking.model;

import java.time.LocalDateTime;

public class ParkingSession {
    private int sessionId;
    private int customerId;
    private int spotId;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private double totalFee;

    //Constructors
    public ParkingSession() {};
    public ParkingSession(int sessionId, int customerId, int spotId, LocalDateTime checkInTime, LocalDateTime checkOutTime) {
        this.sessionId = sessionId;
        this.customerId = customerId;
        this.spotId = spotId;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
    }

    //Getters and Setters
    public int getSessionId() {
        return sessionId;
    }
    public void setSessionId(int sessionId) {
        this.sessionId = sessionId;
    }

    public int getCustomerId() {
        return customerId;
    }
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getSpotId() {
        return spotId;
    }
    public void setSpotId(int spotId) {
        this.spotId = spotId;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }
    public void setCheckInTime(LocalDateTime checkInTime) {
        this.checkInTime = checkInTime;
    }

    public LocalDateTime getCheckOutTime() {
        return checkOutTime;
    }
    public void setCheckOutTime(LocalDateTime checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

}
