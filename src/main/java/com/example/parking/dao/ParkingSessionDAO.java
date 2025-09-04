package com.example.parking.dao;

import com.example.parking.model.ParkingSession;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

public class ParkingSessionDAO {

    public void insert(ParkingSession session) {
        String sql = "INSERT INTO parking_session (id_customer, id_spot, entrytime, exittime) VALUES (?, ?, ?, ?)";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, session.getCustomerId());
            stmt.setInt(2, session.getSpotId());
            stmt.setTimestamp(3, Timestamp.valueOf(session.getCheckInTime()));
            stmt.setTimestamp(4, session.getCheckOutTime() != null ? Timestamp.valueOf(session.getCheckOutTime()) : null);

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ParkingSession getById(int id){
        String sql = "SELECT * FROM parking_session WHERE session_id = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new ParkingSession(
                        rs.getInt("session_id"),
                        rs.getInt("id_customer"),
                        rs.getInt("id_spot"),
                        rs.getTimestamp("entrytime").toLocalDateTime(),
                        rs.getTimestamp("exittime") != null ? rs.getTimestamp("exittime").toLocalDateTime() : null
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<ParkingSession> getAll(){
        List<ParkingSession> sessions = new ArrayList<>();
        String sql = "SELECT * FROM parking_session";
        try (Connection conn = DataBaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                sessions.add(new ParkingSession(
                        rs.getInt("session_id"),
                        rs.getInt("id_customer"),
                        rs.getInt("id_spot"),
                        rs.getTimestamp("entrytime").toLocalDateTime(),
                        rs.getTimestamp("exittime") != null ? rs.getTimestamp("exittime").toLocalDateTime() : null
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sessions;
    }

    public void update(ParkingSession session){
        String sql = "UPDATE parking_session SET id_customer = ?, id_spot = ?, entrytime = ?, exittime = ? WHERE session_id = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, session.getCustomerId());
            stmt.setInt(2, session.getSpotId());
            stmt.setTimestamp(3, Timestamp.valueOf(session.getCheckInTime()));
            stmt.setTimestamp(4, session.getCheckOutTime() != null ? Timestamp.valueOf(session.getCheckOutTime()) : null);
            stmt.setInt(6, session.getSessionId());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int id){
        String sql = "DELETE FROM parking_session WHERE session_id = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //parking
    public void updateSpotByPlate(String plate, int newSpotId) {
        String sql = "UPDATE parking_session SET id_spot = ? WHERE id_customer = (SELECT customer_id FROM customer WHERE numberplate = ?)";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, newSpotId);
            stmt.setString(2, plate);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //vip
    public LocalDateTime getLatestSubscriptionExpiry(int customerId) {
        String sql = "select exittime from parking_session where id_customer = ? order by entrytime desc LIMIT 1;";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, customerId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Timestamp exitTimestamp = rs.getTimestamp("exittime");
                if (exitTimestamp != null) {
                    return exitTimestamp.toLocalDateTime();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    //exit & pay
    public ParkingSession getSessionByPlate(String plate) {
        String sql = "select * from parking_session,customer where id_customer=customer_id and numberplate = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, plate);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                ParkingSession session = new ParkingSession();
                session.setSessionId(rs.getInt("session_id"));
                session.setCheckInTime(rs.getTimestamp("entrytime").toLocalDateTime());
                if (rs.getString("hassubscription").equals("NONE")) {
                    session.setCheckOutTime(LocalDateTime.now());
                }
                else {
                    session.setCheckOutTime(rs.getTimestamp("exittime").toLocalDateTime());
                }
                session.setSpotId(rs.getInt("id_spot"));
                session.setCustomerId(rs.getInt("id_customer"));
                return session;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}