package com.example.parking.dao;

import com.example.parking.model.Payment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    public boolean insert(Payment payment) {
        String sql = "INSERT INTO payment (id_session, paymentdate, ispaid, bill) VALUES (?, ?, ?, ?)";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, payment.getSessionId());
//            stmt.setString(2, payment.getPaymentMethod().name());
            stmt.setTimestamp(2, Timestamp.valueOf(payment.getPaymentDate()));
            stmt.setBoolean(3, payment.isPaid());
            stmt.setDouble(4, payment.getBillAmount());

            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Payment getById(int id){
        String sql = "SELECT * FROM payment WHERE payment_id = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Payment(
                        rs.getInt("payment_id"),
                        rs.getInt("id_session"),
//                        rs.getString("paymentmethod"),
                        rs.getTimestamp("paymentdate").toLocalDateTime(),
                        rs.getBoolean("ispaid"),
                        rs.getDouble("bill")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Payment getPaymentBySessionId(int sessionId) {
        Payment payment = null;
        String sql = "SELECT * FROM payment WHERE id_session = ?";

        try (Connection connection = DataBaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, sessionId);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                payment = new Payment(
                        rs.getInt("payment_id"),
                        rs.getInt("id_session"),
//                        rs.getString("paymentmethod"),
                        rs.getTimestamp("paymentdate").toLocalDateTime(),
                        rs.getBoolean("ispaid"),
                        rs.getDouble("bill")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return payment;
    }


    public List<Payment> getAll(){
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT * FROM payment";
        try (Connection conn = DataBaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                payments.add(new Payment(
                        rs.getInt("payment_id"),
                        rs.getInt("id_session"),
//                        rs.getString("paymentmethod"),
                        rs.getTimestamp("paymentdate").toLocalDateTime(),
                        rs.getBoolean("ispaid"),
                        rs.getDouble("bill")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return payments;
    }

    public void update(Payment payment) {
        String sql = "UPDATE payment SET id_session = ?, paymentdate = ?, ispaid = ? WHERE payment_id = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, payment.getSessionId());
//            stmt.setString(2, payment.getPaymentMethod().name());
            stmt.setTimestamp(3, Timestamp.valueOf(payment.getPaymentDate()));
            stmt.setBoolean(4, payment.isPaid());
            stmt.setInt(5, payment.getPaymentId());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM payment WHERE payment_id = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
