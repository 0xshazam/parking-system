package com.example.parking.dao;

import com.example.parking.model.Admin;
import java.sql.*;
import java.util.*;

public class AdminDAO {

    public void insert(Admin admin) {
        String sql = "INSERT INTO admin (name,password) VALUES(?,?)";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, admin.getUsername());
            stmt.setString(2, admin.getPassword()); //should be hashed before storing it
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Admin getByUsername(String username){
        String sql = "SELECT * FROM admin where name = ?";
        try (Connection conn = DataBaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);){
            stmt.setString(1,username);
            ResultSet res = stmt.executeQuery();
            if (res.next()){
                return new Admin(res.getInt("id"),res.getString("name"),res.getString("password"));
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public boolean validateAdmin(String email, String password) {
        String sql = "SELECT password FROM admin WHERE email = ?";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            ResultSet res = stmt.executeQuery();

            if (res.next()) {
                String dbPassword = res.getString("password");
                return password.equals(dbPassword);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    public List<Admin> getAll() {
        List<Admin> admins = new ArrayList<>();
        String sql = "SELECT * FROM admin";
        try (Connection conn = DataBaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                admins.add(new Admin(rs.getInt("id"), rs.getString("name"), rs.getString("password")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return admins;
    }

    public void update(Admin admin){
        String sql = "UPDATE admin SET name = ?, password = ? WHERE id = ?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, admin.getUsername());
            stmt.setString(2, admin.getPassword()); //should be hashed before storing it
            stmt.setInt(3, admin.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int id){
        String sql = "DELETE FROM admin where id = ?";
        try (Connection conn = DataBaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1,id);
            stmt.executeUpdate();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }

    //login
    public String getUsernameByEmail(String email){
        String sql = "select name from admin where email=?";
        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1,email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()){
                return rs.getString("name");
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateAdminPassword(String email, String newPassword) {
        String sql = "UPDATE admin SET password = ? WHERE email = ?";

        try (Connection conn = DataBaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newPassword); // You may hash it first!
            stmt.setString(2, email);

            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


}