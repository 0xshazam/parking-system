package com.example.parking.dao;

import com.example.parking.model.Customer;
import com.example.parking.model.ParkingSession;
import com.example.parking.service.ParkingSessionService;
import com.example.parking.service.PaymentService;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {
        CustomerDAO customerDAO = new CustomerDAO();
        ParkingSessionService parkingSessionService = new ParkingSessionService();
        PaymentService paymentService = new PaymentService();
        PaymentDAO paymentDAO = new PaymentDAO();
//        Customer customer1 = new Customer("ALi", "TWO_WHEELER", "AB-AB", "0606060606", "NONE", LocalDateTime.now());
//        boolean success = parkingSessionService.checkInNewCustomer(customer1, LocalDateTime.now());
//        System.out.println(success);
//        List<Customer> customers = customerDAO.getAllCustomers();
//        System.out.println(customers.get(0));
        ParkingSessionDAO parkingSessionDAO = new ParkingSessionDAO();
//        List<ParkingSession> sessions = parkingSessionDAO.getAll();
//        System.out.println(sessions.get(2).getCheckOutTime());
        List<Customer> vipCustomers = customerDAO.getAllCustomers().stream()
                .filter(c -> c.getHasSubscription() != Customer.SubscriptionType.NONE)
                .collect(Collectors.toList());
        System.out.println(vipCustomers.get(0));
//        boolean isValid = vipCustomers.get(0).setExpiringDate(vipCustomers.get(0).getCustomerId(),LocalDateTime.now().plusDays(1));
//        System.out.println(isValid);
//        for (Customer customer : vipCustomers) {
//            LocalDateTime expiry = parkingSessionDAO.getLatestSubscriptionExpiry(customer.getCustomerId());
//            if (expiry == null && customer.getHasSubscription() != Customer.SubscriptionType.NONE) {
//                System.out.println("No expiry found for VIP customer ID: " + customer.getCustomerId());
//            }
//            customer.setExpiringDate(customer.getCustomerId(),expiry);
//        }
//        System.out.println(vipCustomers.get(0).getExpiringDate(vipCustomers.get(0).getCustomerId()));

//        boolean isVliad = paymentService.processPaymentByPlate(vipCustomers.get(0).getNumberPlate());
//        System.out.println(isVliad);
        System.out.println(YearMonth.now());
        boolean isValid = customerDAO.updateExit(41, Timestamp.valueOf(LocalDateTime.now()));
        System.out.println(isValid);
    }
}
