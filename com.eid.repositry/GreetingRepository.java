package com.eid.repositry; 

import com.eid.model.Greetings;
import java.sql.*;

public class GreetingRepository {

    private String url = "jdbc:mysql://localhost:3306/eid_db";
    private String username = "root";
    private String password = "your_password";

    // Save Greeting
    public void saveGreeting(Greetings greeting) {
        String sql = "INSERT INTO greetings (sender_name, receiver_name, message, shareable_link) VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, greeting.getSenderName());
            ps.setString(2, greeting.getReceiverName());
            ps.setString(3, greeting.getMessage());
            ps.setString(4, greeting.getShareableLink());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Retrieve by shareable link
    public Greetings findByLink(String link) {
        String sql = "SELECT * FROM greetings WHERE shareable_link = ?";

        try (Connection con = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, link);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Greetings greeting = new Greetings();
                greeting.setId(rs.getLong("id"));
                greeting.setSenderName(rs.getString("sender_name"));
                greeting.setReceiverName(rs.getString("receiver_name"));
                greeting.setMessage(rs.getString("message"));
                greeting.setShareableLink(rs.getString("shareable_link"));

                return greeting;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
