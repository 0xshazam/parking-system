package com.example.parking.model;

public class ParkingSpot {
    private int spotId;
    private boolean isOccupied;

    //Constructors
    public ParkingSpot() {}
    public ParkingSpot(int spotId, boolean isOccupied) {
        this.spotId = spotId;
        this.isOccupied = isOccupied;
    }

    //Getters and Setters
    public int getSpotId() { return spotId; }
    public void setSpotId(int spotId) { this.spotId = spotId; }

    public boolean isOccupied() { return isOccupied; }
    public void setOccupied(boolean occupied) { isOccupied = occupied; }
}