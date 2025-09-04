package com.example.parking.service;

import com.example.parking.dao.ParkingSpotDAO;
import com.example.parking.model.Customer;
import com.example.parking.model.ParkingSpot;

import java.util.List;

public class ParkingSpotService {
    private final ParkingSpotDAO parkingSpotDAO;

    public ParkingSpotService(){
        this.parkingSpotDAO = new ParkingSpotDAO();
    }

    //dashboard
    public int getAvilableSpotsByType(Customer.VehicleType type){
        return parkingSpotDAO.countAvailableSpotsByType(type.name());
    }

}
