package com.example.parking.service;

import com.example.parking.dao.CustomerDAO;
import com.example.parking.dao.ParkingSessionDAO;
import com.example.parking.dao.ParkingSpotDAO;
import com.example.parking.model.Customer;
import com.example.parking.model.ParkingSession;

import java.sql.Timestamp;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;


public class ParkingSessionService {

    private final ParkingSessionDAO sessionDAO;
    private final CustomerDAO customerDAO;
    private final ParkingSpotDAO parkingSpotDAO;

    public ParkingSessionService() {
        this.sessionDAO = new ParkingSessionDAO();
        this.customerDAO = new CustomerDAO();
        this.parkingSpotDAO = new ParkingSpotDAO();
    }

    //Check-in: create a new session
    public void checkIn(int customerId, int spotId) {
        ParkingSession session = new ParkingSession();
        session.setCustomerId(customerId);
        session.setSpotId(spotId);
        session.setCheckInTime(LocalDateTime.now());
        session.setCheckOutTime(null); // Active session: no exit yet

        sessionDAO.insert(session);
    }

    public ParkingSession getById(int id) {
        return sessionDAO.getById(id);
    }

    public List<ParkingSession> getAll() {
        return sessionDAO.getAll();
    }

    //dashboard
    public int countExpiredTickets() {
        List<ParkingSession> sessions = sessionDAO.getAll();
        int count = 0;
        for (ParkingSession session : sessions) {
            // Check if checkout time is before current time
            if (session.getCheckOutTime() != null &&
                    session.getCheckOutTime().isBefore(LocalDateTime.now())) {
                count++;
            }
        }
        return count;
    }

    //parking
    public boolean checkInNewCustomer(Customer customer, LocalDateTime checkInTime) {
        // Step 1: Insert customer into DB
        int customerId = customerDAO.addCustomer(customer);
        if (customerId == -1) return false;
        // Step 2: Assign spot
        String vehicleType = customer.getTypeOfVehicle().name();
        int spotId = parkingSpotDAO.assignFreeSpot(vehicleType);
        if (spotId == -1) return false;
        // Step 3: Insert session
        ParkingSession session = new ParkingSession();
        session.setCustomerId(customerId);
        session.setSpotId(spotId);
        session.setCheckInTime(checkInTime);
        if (customer.getHasSubscription() != Customer.SubscriptionType.NONE) {
            LocalDateTime exitTime = switch (customer.getHasSubscription()) {
                case WEEKLY -> customer.getSubscriptionStartDate().plusWeeks(1);
                case MONTHLY -> customer.getSubscriptionStartDate().plusMonths(1);
                case YEARLY -> customer.getSubscriptionStartDate().plusYears(1);
                default -> null;
            };
            session.setCheckOutTime(exitTime);
        }
        sessionDAO.insert(session);

        return true;
    }

    //exit & pay
    public ParkingSession getSessionByPlate(String plate) {
        return sessionDAO.getSessionByPlate(plate);
    }

}
