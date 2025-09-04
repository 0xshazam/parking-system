package com.example.parking.service;

import com.example.parking.dao.DataBaseManager;
import com.example.parking.dao.ParkingSessionDAO;
import com.example.parking.dao.ParkingSpotDAO;
import com.example.parking.dao.PaymentDAO;
import com.example.parking.model.Customer;
import com.example.parking.model.ParkingSession;
import com.example.parking.model.Payment;
import com.example.parking.model.RevenueDetail;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.Year;
import java.time.YearMonth;
import java.util.*;

public class PaymentService {

    private final PaymentDAO paymentDAO;
    private final ParkingSessionDAO parkingSessionDAO;
    private final ParkingSpotDAO parkingSpotDAO;

    public PaymentService(){
        this.paymentDAO = new PaymentDAO();
        this.parkingSessionDAO = new ParkingSessionDAO();
        this.parkingSpotDAO = new ParkingSpotDAO();
    }

    //dashboard
    public Map<String, Double> getMonthlyIncome() {
        Map<String, Double> income = new LinkedHashMap<>(); // Keep order

        String sql = "SELECT DATE_FORMAT(paymentdate, '%M') AS month, SUM(bill) AS total FROM payment GROUP BY month ORDER BY MIN(paymentdate)";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                String month = rs.getString("month");
                double total = rs.getDouble("total");
                income.put(month, total);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return income;
    }

    public Map<String, Double> getDailyIncome() {
        Map<String, Double> dailyIncome = new LinkedHashMap<>();
        String sql = "SELECT DATE(paymentdate) as day, SUM(bill) as total FROM payment GROUP BY day ORDER BY day ASC";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String day = rs.getDate("day").toString();  // "YYYY-MM-DD"
                double total = rs.getDouble("total");
                dailyIncome.put(day, total);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return dailyIncome;
    }

    //exit & pay
    public double calculateBillAmount(Customer customer, ParkingSession session) {
        String type = customer.getTypeOfVehicle().name();
        String subs = customer.getHasSubscription().name();
        long hours = java.time.Duration.between(session.getCheckInTime(), session.getCheckOutTime()).toHours();

        double total = 0;
        switch (subs) {
            case "NONE" -> {
                if (type.equals("TWO_WHEELER")) total = hours * 0.4;
                else if (type.equals("FOUR_WHEELER")) total = hours * 0.5;
                else total = hours * 0.6;
            }
            case "WEEKLY" -> {
                if (type.equals("TWO_WHEELER")) total = 168 * 0.3;
                else if (type.equals("FOUR_WHEELER")) total = 168 * 0.4;
                else total = 168 * 0.5;
            }
            case "MONTHLY" -> {
                if (type.equals("TWO_WHEELER")) total = 672 * 0.2;
                else if (type.equals("FOUR_WHEELER")) total = 672 * 0.3;
                else total = 672 * 0.4;
            }
            case "YEARLY" -> {
                if (type.equals("TWO_WHEELER")) total = 8000 * 0.1;
                else if (type.equals("FOUR_WHEELER")) total = 8000 * 0.2;
                else total = 8000 * 0.3;
            }
        }
        return total;
    }

    public boolean processPaymentByPlate(String plateNumber) {
        ParkingSession session = parkingSessionDAO.getSessionByPlate(plateNumber);
        double total = 0;
        if (session == null) return false;

        if (paymentDAO.getPaymentBySessionId(session.getSessionId()) != null) {
            System.out.println("Already paid");
            return false;
        }
        else {
            String sql = "select type_of_vehicle,hassubscription from customer, parking_session where customer_id = id_customer and session_id = ?";
            try (Connection conn = DataBaseManager.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1,session.getSessionId());
                ResultSet rs = stmt.executeQuery();
                if (rs.next()){
                    String type = rs.getString("type_of_vehicle");
                    String subs = rs.getString("hassubscription");
                    java.time.Duration duration = java.time.Duration.between(session.getCheckInTime(), session.getCheckOutTime());
                    if (subs.equals(Customer.SubscriptionType.NONE.toString()))
                        if (type.equals(Customer.VehicleType.TWO_WHEELER.toString())){
                            total = duration.toHours() * 0.4;
                        } else if (type.equals(Customer.VehicleType.FOUR_WHEELER.toString())) {
                            total = duration.toHours() * 0.5;
                        } else {
                            total = duration.toHours() * 0.6;
                        }
                    else if (subs.equals(Customer.SubscriptionType.WEEKLY.toString())) {
                        if (type.equals(Customer.VehicleType.TWO_WHEELER.toString())){
                            total = 168 * 0.3;
                        } else if (type.equals(Customer.VehicleType.FOUR_WHEELER.toString())) {
                            total = 168 * 0.4;
                        } else {
                            total = 168 * 0.5;
                        }
                    } else if (subs.equals(Customer.SubscriptionType.MONTHLY.toString())) {
                        if (type.equals(Customer.VehicleType.TWO_WHEELER.toString())){
                            total = 672 * 0.2;
                        } else if (type.equals(Customer.VehicleType.FOUR_WHEELER.toString())) {
                            total = 672 * 0.3;
                        } else {
                            total = 672 * 0.4;
                        }
                    }
                    else {
                        if (type.equals(Customer.VehicleType.TWO_WHEELER.toString())){
                            total = 8000 * 0.1;
                        } else if (type.equals(Customer.VehicleType.FOUR_WHEELER.toString())) {
                            total = 8000 * 0.2;
                        } else {
                            total = 8000 * 0.3;
                        }
                    }
                }

            }
            catch (Exception e){
                e.printStackTrace();
            }
        }
        //insert the payment now and free the spot
        boolean isFreed = parkingSpotDAO.freeSpotById(session.getSpotId());
        if (!isFreed){
            System.out.println("error while freeing the spot");
        }
        Payment payment = new Payment();
        payment.setSessionId(session.getSessionId());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setPaid(true);
        payment.setBillAmount(total);

        return paymentDAO.insert(payment);
    }

    //revenue
    public double getTotalRevenue() {
        String sql = "SELECT SUM(bill) FROM payment";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public double getDailyAverageRevenue() {
        String sql = "SELECT SUM(bill)/COUNT(DISTINCT DATE(paymentdate)) AS avg_daily FROM payment";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getDouble("avg_daily");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public double getVIPRevenue(YearMonth ym) {
        String sql = "select sum(bill) from payment, parking_session, customer where id_session=session_id and id_customer=customer_id and hassubscription!='NONE' and month(paymentdate) = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, ym.getMonthValue());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public double getRevenueGrowthRate() {
        String sql = "select month(paymentdate) as month, sum(bill) as total from payment where paymentdate >= date_sub(curdate(), interval 2 month) group by month(paymentdate) order by month desc limit 2";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            List<Double> totals = new ArrayList<>();
            while (rs.next()) totals.add(rs.getDouble("total"));
            if (totals.size() == 2 && totals.get(1) != 0)
                return ((totals.get(0) - totals.get(1)) / totals.get(1)) * 100;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public Map<String, Double> getRevenueDistributionByCustomerType() {
        Map<String, Double> map = new HashMap<>();
        String sql = "select case when hassubscription='NONE' then 'Standard' else 'VIP' end as category, sum(bill) as total from payment, parking_session, customer where id_session=session_id and id_customer=customer_id group by category";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next())
                map.put(rs.getString("category"), rs.getDouble("total"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return map;
    }

    public Map<String, Map<String, Double>> getRevenueByVehicleAndCustomerType() {
        Map<String, Map<String, Double>> data = new HashMap<>();

        String sql = "select type_of_vehicle as VehicleType, case when hassubscription='NONE' then 'Standard' else 'VIP' end as CustomerType, sum(bill) as total from payment, parking_session, customer where id_session=session_id and id_customer=customer_id group by VehicleType, CustomerType";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String vehicleType = rs.getString("VehicleType");
                String customerType = rs.getString("customerType");
                double total = rs.getDouble("total");

                data.putIfAbsent(vehicleType, new HashMap<>());
                data.get(vehicleType).put(customerType, total);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }

    public List<RevenueDetail> getRevenueGroupedByDay() {
        List<RevenueDetail> list = new ArrayList<>();
        String sql = "select date(paymentdate) as day, sum(bill) as total, sum(CASE WHEN hassubscription = 'NONE' THEN bill ELSE 0 END) as standard, sum(CASE WHEN hassubscription != 'NONE' THEN bill ELSE 0 END) as vip, count(*) as occupancy, round(sum(bill)/count(*), 2) as performance from payment, parking_session, customer where id_session=session_id and id_customer=customer_id group by day order by day desc";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(new RevenueDetail(
                        rs.getString("day"),
                        rs.getDouble("total"),
                        rs.getDouble("standard"),
                        rs.getDouble("vip"),
                        rs.getDouble("occupancy"),
                        rs.getDouble("performance")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<RevenueDetail> getRevenueByVehicleType() {
        List<RevenueDetail> result = new ArrayList<>();
        String sql = "select type_of_vehicle as vehicleType, sum(bill) as total, sum(CASE WHEN hassubscription = 'NONE' THEN bill ELSE 0 END) as standard, sum(CASE WHEN hassubscription != 'NONE' THEN bill ELSE 0 END) as vip, count(*) as occupancy, round(sum(bill)/count(*), 2) as performance from payment, parking_session, customer where id_session=session_id and id_customer=customer_id group by vehicleType order by total";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                result.add(new RevenueDetail(
                        rs.getString("vehicleType"),            // label (used for "DATE" or "Vehicle Type" dynamically)
                        rs.getDouble("total"),
                        rs.getDouble("standard"),
                        rs.getDouble("vip"),
                        rs.getDouble("occupancy"),
                        rs.getDouble("performance")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    public double getRevenueByMonth(YearMonth ym){
        String sql = "select sum(bill) as total from payment where year(paymentdate) = ? and month(paymentdate) = ?";
        try(Connection conn = DataBaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, ym.getYear());
            stmt.setInt(2, ym.getMonthValue());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()){
                return rs.getDouble("total");
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return 0;
    }

}