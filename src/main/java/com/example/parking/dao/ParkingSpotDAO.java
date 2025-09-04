package com.example.parking.dao;

import com.example.parking.model.ParkingSpot;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ParkingSpotDAO {

    public void insert(ParkingSpot spot) {
        String sql = "INSERT INTO parkingspot VALUES";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBoolean(1, spot.isOccupied());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ParkingSpot getById(int id) {
        String sql = "SELECT * FROM parkingspot WHERE spot_id = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new ParkingSpot(
                        rs.getInt("spot_id"),
                        rs.getBoolean("is_occupied")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<ParkingSpot> getAll() {
        List<ParkingSpot> spots = new ArrayList<>();
        String sql = "SELECT * FROM parkingspot";
        try (Connection conn = DataBaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                spots.add(new ParkingSpot(
                        rs.getInt("spot_id"),
                        rs.getBoolean("is_occupied")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return spots;
    }

    public void update(ParkingSpot spot) {
        String sql = "UPDATE parkingspot SET is_occupied = ? WHERE spot_id = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBoolean(1, spot.isOccupied());
            stmt.setInt(2, spot.getSpotId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM parkingspot WHERE spot_id = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //dashboard
    public int countAvailableSpotsByType(String type) {
        String sql = "SELECT COUNT(*) FROM parking_spot WHERE type = ? AND is_occupied = false";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, type);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    //parking
    public int assignFreeSpot(String type) {
        String sql = "SELECT spot_id FROM parking_spot WHERE type = ? AND is_occupied = false ORDER BY spot_id ASC LIMIT 1";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, type);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int spotId = rs.getInt("spot_id");
                // Mark spot as occupied
                String updateSql = "UPDATE parking_spot SET is_occupied = true WHERE spot_id = ?";
                try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                    updateStmt.setInt(1, spotId);
                    updateStmt.executeUpdate();
                }
                return spotId;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean freeSpotById(int spotId) {
        String sql = "UPDATE parking_spot SET is_occupied = 0 WHERE spot_id = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, spotId);
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}