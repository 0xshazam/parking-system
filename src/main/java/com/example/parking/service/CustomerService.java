package com.example.parking.service;

import com.example.parking.dao.CustomerDAO;
import com.example.parking.dao.ParkingSessionDAO;
import com.example.parking.dao.ParkingSpotDAO;
import com.example.parking.model.Customer;
import com.example.parking.model.ParkingSession;

import java.time.LocalDateTime;
import java.util.List;

public class CustomerService {
    private final CustomerDAO customerDAO;
    private final ParkingSpotDAO parkingSpotDAO = new ParkingSpotDAO();
    private final ParkingSessionDAO parkingSessionDAO = new ParkingSessionDAO();

    public CustomerService() {
        this.customerDAO = new CustomerDAO();
    }

    public void createCustomer(String name, String typeOfVehicle, String phoneNumber, String vehiclePlate, String subscriptionType) {
        Customer customer = new Customer(name, typeOfVehicle, phoneNumber, vehiclePlate, subscriptionType);
        customer.setName(name);
        customer.setPhoneNumber(phoneNumber);
        customer.setTypeOfVehicle(typeOfVehicle);
        customer.setNumberPlate(vehiclePlate);
        customer.setHasSubscription(subscriptionType);
        customerDAO.addCustomer(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerDAO.getAllCustomers();
    }

    public Customer getCustomerById(int id) {
        return customerDAO.getById(id);
    }

    public Customer findCustomerByPlate(String plate) {
        List<Customer> customers = customerDAO.getAllCustomers();
        for (Customer c : customers) {
            if (c.getNumberPlate().equalsIgnoreCase(plate)) {
                return c;
            }
        }
        return null;
    }

    //dashboard
    public int getTotalCustomers(){
        List<Customer> customers = customerDAO.getAllCustomers();
        return customers.size();
    }

    //parking
    public boolean deleteCustomer(String plate) {
        int spotId = customerDAO.getSpotByPlate(plate);
        boolean isDeleted = customerDAO.delete(plate);
        if (isDeleted == true){
            return parkingSpotDAO.freeSpotById(spotId);
        }
        else {
            return false;
        }
    }

    public boolean updateCustomer(Customer customer, String plate) {
        String oldType = customerDAO.getTypeByPlaet(plate);
        String newType = customer.getTypeOfVehicle().name();
        int oldSpotId = customerDAO.getSpotByPlate(plate);
        boolean isUpdated = customerDAO.update(customer, plate);

        if (isUpdated) {
            if (!oldType.equals(newType)) {
                // Step 1: Free old spot
                parkingSpotDAO.freeSpotById(oldSpotId);
                // Step 2: Get new available spot ID
                int newSpotId = parkingSpotDAO.assignFreeSpot(newType);
                // Step 3: Update the session to use the new spot
                parkingSessionDAO.updateSpotByPlate(plate, newSpotId);
            }
            return true;
        }
        return false;
    }

    //vip
    public int getTotalVIPCustomers(){
        List<Customer> customers = customerDAO.getAllCustomers();
        int count = 0;
        for (Customer customer : customers){
            if (customer.getHasSubscription()!= Customer.SubscriptionType.NONE){
                count++;
            }
        }
        return count;
    }

    public int getVIPCustomersByMonth(int year, int month) {
        List<Customer> customers = customerDAO.getAllCustomers();
        int count = 0;
        for (Customer customer : customers) {
            if (customer.getHasSubscription() != Customer.SubscriptionType.NONE) {
                LocalDateTime subStart = customer.getSubscriptionStartDate();
                if (subStart != null && subStart.getYear() == year && subStart.getMonthValue() == month) {
                    count++;
                }
            }
        }
        return count;
    }

    public double getMonthlyRevenue(int year, int month){
        List<Customer> customers = customerDAO.getAllCustomers();
        double revenue = 0;
        for (Customer customer : customers) {
            if (customer.getHasSubscription() != Customer.SubscriptionType.NONE) {
                LocalDateTime subStart = customer.getSubscriptionStartDate();
                if (subStart != null && subStart.getYear() == year && subStart.getMonthValue() == month) {
                    switch (customer.getHasSubscription()) {
                        case WEEKLY: revenue += 100; break;
                        case MONTHLY: revenue += 300; break;
                        case YEARLY: revenue += 3000; break;
                    }
                }
            }
        }
        return revenue;
    }

    //helper to calculate expiry date
    public LocalDateTime getExpiryDate(Customer customer) {
        return parkingSessionDAO.getLatestSubscriptionExpiry(customer.getCustomerId());
    }

    public int getExpiringSoonCustomers(int daysLimit) {
        List<Customer> customers = customerDAO.getAllCustomers();
        int count = 0;
        LocalDateTime now = LocalDateTime.now();
        for (Customer customer : customers) {
            if (customer.getHasSubscription() != Customer.SubscriptionType.NONE) {
                LocalDateTime expiryDate = getExpiryDate(customer); // Now reads from session

                if (expiryDate != null &&
                        !expiryDate.isBefore(now) && // not already expired
                        expiryDate.isBefore(now.plusDays(daysLimit))) {
                    count++;
                }
            }
        }
        return count;
    }

    //exit & pay
    public List<String> getNumberPlatesByName(String name) {
        return customerDAO.getNumberPlatesByName(name);
    }

    public String getSubscriptionByPlate(String plate) {
        return customerDAO.getSubscriptionByPlate(plate);
    }

    public Customer getCustomerByPlate(String plate) {
        return customerDAO.getCustomerByPlate(plate);
    }

}
