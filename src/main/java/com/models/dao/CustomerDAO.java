package com.models.dao;

import com.models.entity.Customer;
import com.utils.DAO; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerDAO {
    public boolean emailExists(String email) throws Exception {
        String sql = "SELECT COUNT(*) FROM Customer WHERE email = ?";
        try (Connection conn = new DAO().connection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0; 
                }
            }
        }
        return false;
    }
    public boolean usernameExists(String username) throws Exception {
        String sql = "SELECT COUNT(*) FROM Customer WHERE username = ?";
        try (Connection conn = new DAO().connection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0; 
                }
            }
        }
        return false;
    }
    public void save(Customer customer) throws Exception {
        String sql = "INSERT INTO Customer (username, password, fullname, email, phoneNumber, status, address) VALUES (?, ?, ?, ?, ?, ?,?)";
        try (Connection conn = new DAO().connection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, customer.getUsername());
            ps.setString(2, customer.getPassword()); 
            ps.setString(3, customer.getFullname());
            ps.setString(4, customer.getEmail());
            ps.setString(5, customer.getPhoneNumber());
            ps.setString(6, customer.getStatus());
            ps.setString(7, customer.getAddress());
            ps.executeUpdate();
        }
    }
}