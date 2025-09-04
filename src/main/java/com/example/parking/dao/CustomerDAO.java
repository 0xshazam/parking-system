package com.example.parking.dao;

import com.example.parking.model.Customer;
import com.example.parking.model.HistoryEntry;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    //Add a customer to the database
    public int addCustomer(Customer customer) {
        String sql = "INSERT INTO customer (name, type_of_vehicle, numberplate, phonenumber, hassubscription, subscriptionstartdate) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, customer.getName());
            stmt.setString(2, customer.getTypeOfVehicle().name()); // enum to string
            stmt.setString(3, customer.getNumberPlate());
            stmt.setString(4, customer.getPhoneNumber());
            stmt.setString(5, customer.getHasSubscription().name());
            stmt.setTimestamp(6, Timestamp.valueOf(customer.getSubscriptionStartDate()));

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    //Get the customer by its ID
    public Customer getById(int id){
        String sql = "SELECT * FROM customer WHERE customer_id = ?";
        try (Connection conn = DataBaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, id);
            ResultSet res = stmt.executeQuery();
            if (res.next()){
                return new Customer(
                        res.getString("name"),
                        res.getString("type_of_vehicle"),
                        res.getString("numberplate"),
                        res.getString("phonenumber"),
                        res.getString("hassubscription")
                        // Convert String to Enum
                );
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    //Get all the customers from the database
    public List<Customer> getAllCustomers(){
        List<Customer> customers = new ArrayList<>();
        String sql = "select distinct c.* from customer c, parking_session p where p.session_id not in (select id_session from payment) and p.id_customer=c.customer_id";

        try (Connection conn = DataBaseManager.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet res = stmt.executeQuery(sql)){

            while (res.next()){
                customers.add(new Customer(res.getInt("customer_id"),
                                            res.getString("name"),
                                            res.getString("type_of_vehicle"),
                                            res.getString("numberplate"),
                                            res.getString("phonenumber"),
                                            res.getString("hassubscription"), // Convert String to Enum
                                            res.getTimestamp("subscriptionstartdate").toLocalDateTime()
                ));
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }

        return customers;
    }

    //Update customer
    public boolean update(Customer customer,String plate) {
        String sql = "UPDATE customer SET name=?, numberplate=?, phonenumber=?, type_of_vehicle=?, hassubscription=?, subscriptionstartdate=? WHERE numberplate = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, customer.getName());
            stmt.setString(2, customer.getNumberPlate());
            stmt.setString(3, customer.getPhoneNumber());
            stmt.setString(4, customer.getTypeOfVehicle().name());
            stmt.setString(5, customer.getHasSubscription().name());
            stmt.setTimestamp(6, Timestamp.valueOf(customer.getSubscriptionStartDate()));
            stmt.setString(7, plate); // WHERE condition

            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    //Deleting a customer by its ID
    public boolean delete(String plate){
        String sql = "DELETE FROM customer WHERE numberplate = ?";
        try (Connection conn = DataBaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, plate);
            int rows = stmt.executeUpdate();
            return rows > 0;
        }
        catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    //parking
    public int getSpotByPlate(String plate){
        String sql = "SELECT id_spot FROM parking_session, customer WHERE id_customer=customer_id and numberplate = ?";
        try (Connection conn = DataBaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, plate);
            ResultSet res = stmt.executeQuery();
            if(res.next()){
                return res.getInt("id_spot");
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return -1;
    }

    public String getTypeByPlaet(String plate){
        String sql = "SELECT type_of_vehicle FROM customer, parking_session WHERE id_customer=customer_id  and numberplate=?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1,plate);
            ResultSet res = stmt.executeQuery();
            if (res.next()){
                return res.getString("type_of_vehicle");
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return "Error";
    }

    public boolean isPlateExists(String plate){
        String sql = "SELECT 1 FROM customer WHERE numberplate = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, plate);
            ResultSet res = stmt.executeQuery();
            return res.next();
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean isPlateUsedByAnother(String plate, int currentCustomerId) {
        String sql = "SELECT customer_id FROM customer WHERE numberplate = ? AND customer_id != ?";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, plate);
            stmt.setInt(2, currentCustomerId);

            ResultSet rs = stmt.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
            return true;
        }
    }

    //exit & pay
    public List<String> getNumberPlatesByName(String name) {
        List<String> plates = new ArrayList<>();
        String sql = "SELECT numberplate FROM customer WHERE name = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                plates.add(rs.getString("numberplate"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return plates;
    }

    public String getSubscriptionByPlate(String plate) {
        String sql = "SELECT hassubscription FROM customer WHERE numberplate = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, plate);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getString("hassubscription");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


    public Customer getCustomerByPlate(String plate) {
        String sql = "SELECT * FROM customer WHERE numberplate = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, plate);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("type_of_vehicle"),
                        rs.getString("numberplate"),
                        rs.getString("phonenumber"),
                        rs.getString("hassubscription"),
                        rs.getTimestamp("subscriptionstartdate").toLocalDateTime()
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    //history
    public boolean updateExit(int spotId, Timestamp exitTime) {
        String sql = "update parking_session set exittime = ? where id_spot = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setTimestamp(1,exitTime);
            stmt.setInt(2,spotId);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }    public List<HistoryEntry> getPaidSessionHistory() {
        List<HistoryEntry> list = new ArrayList<>();

        String sql = "select distinct c.*, p.exittime, p.session_id, p.id_spot from customer c, parking_session p, payment e where p.session_id=e.id_session and p.id_customer=c.customer_id";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Timestamp exit = rs.getTimestamp("exittime");
                if (exit != null){
                    list.add(new HistoryEntry(
                            rs.getString("name"),
                            rs.getString("numberplate"),
                            rs.getString("type_of_vehicle"),
                            rs.getInt("session_id"),
                            rs.getInt("id_spot"),
                            rs.getString("hassubscription"),
                            rs.getTimestamp("subscriptionstartdate").toLocalDateTime(),
                            exit.toLocalDateTime()
                    ));
                }
                else {
                    list.add(new HistoryEntry(
                            rs.getString("name"),
                            rs.getString("numberplate"),
                            rs.getString("type_of_vehicle"),
                            rs.getInt("session_id"),
                            rs.getInt("id_spot"),
                            rs.getString("hassubscription"),
                            rs.getTimestamp("subscriptionstartdate").toLocalDateTime()
                    ));
                }

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}