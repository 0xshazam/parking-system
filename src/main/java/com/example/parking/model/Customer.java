package com.example.parking.model;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class Customer {
    private int customerId;
    private String name;
    private VehicleType typeOfVehicle; // Enum alternative as String
    private String numberPlate;
    private String phoneNumber;
    private SubscriptionType hasSubscription;// Enum alternative as String
    private LocalDateTime subscriptionStartDate;

    public enum VehicleType{
        FOUR_WHEELER, TWO_WHEELER, TRUCK
    }

    public enum SubscriptionType{
        NONE, WEEKLY, MONTHLY, YEARLY;

        public boolean equalsIgnoreCase(String value) {
            if (value == null) return false;
            return this.name().equalsIgnoreCase(value);
        }
    }

    // Constructor with id for fetching
    public Customer(int customerId, String name, String typeOfVehicle, String numberPlate,
                    String phoneNumber, String hasSubscription, LocalDateTime subscriptionStartDate) {
        this.customerId = customerId;
        this.name = name;
        // Safe enum conversion for vehicle type
        try {
            this.typeOfVehicle = VehicleType.valueOf(typeOfVehicle.toUpperCase());
        } catch (IllegalArgumentException e) {
            // Set a default or throw a more specific exception
            System.out.println(e.getMessage());
        }
        this.numberPlate = numberPlate;
        this.phoneNumber = phoneNumber;
        // Safe enum conversion for subscription type
        try {
            this.hasSubscription = SubscriptionType.valueOf(hasSubscription.toUpperCase());
        } catch (IllegalArgumentException e) {
            // Set a default or throw a more specific exception
            System.out.println(e.getMessage());
        }
        this.subscriptionStartDate = subscriptionStartDate;
    }

    // Constructor without id for inserts
    public Customer(String name, String typeOfVehicle, String numberPlate, String phoneNumber, String hasSubscription, LocalDateTime subscriptionStartDate) {
        this.name = name;
        this.typeOfVehicle = VehicleType.valueOf(typeOfVehicle);
        this.numberPlate = numberPlate;
        this.phoneNumber = phoneNumber;
        this.hasSubscription = SubscriptionType.valueOf(hasSubscription);
        this.subscriptionStartDate = subscriptionStartDate;
    }

    //In service
    public Customer(String name, String typeOfVehicle, String numberPlate, String phoneNumber, String hasSubscription) {
        this.name = name;
        this.typeOfVehicle = VehicleType.valueOf(typeOfVehicle);
        this.numberPlate = numberPlate;
        this.phoneNumber = phoneNumber;
        this.hasSubscription = SubscriptionType.valueOf(hasSubscription);
    }

    // Getters & Setters
    public int getCustomerId() { return customerId; };
    public void setCustomerId(int customerId) { this.customerId = customerId ;}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public VehicleType getTypeOfVehicle() { return typeOfVehicle; }
    public void setTypeOfVehicle(String typeOfVehicle) { this.typeOfVehicle = VehicleType.valueOf(typeOfVehicle); }

    public String getNumberPlate() { return numberPlate; }
    public void setNumberPlate(String numberPlate) { this.numberPlate = numberPlate; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public SubscriptionType getHasSubscription() { return hasSubscription; }
    public void setHasSubscription(String hasSubscription) { this.hasSubscription = SubscriptionType.valueOf(hasSubscription); }

    public LocalDateTime getSubscriptionStartDate() { return subscriptionStartDate; }
    public void setSubscriptionStartDate(LocalDateTime subscriptionStartDate) { this.subscriptionStartDate = subscriptionStartDate; }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId=" + customerId +
                ", name='" + name + '\'' +
                ", typeOfVehicle=" + typeOfVehicle +
                ", numberPlate='" + numberPlate + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", hasSubscription=" + hasSubscription +
                ", subscriptionStartDate=" + subscriptionStartDate +
                '}';
    }

    // Not stored in DB – used only for display
    private Map<Integer, LocalDateTime> expiringDates = new HashMap<>();
    public void setExpiringDate(int customerId, LocalDateTime date) {
        expiringDates.put(customerId, date);
    }
    public LocalDateTime getExpiringDate(int customerId) {
        return expiringDates.get(customerId);
    }
}