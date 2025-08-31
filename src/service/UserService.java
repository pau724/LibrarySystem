package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserService {

    public void registerUser(String name, String email, boolean admin) {
        String sql = "INSERT INTO users(name, email, admin) VALUES (?, ?, ?)";

        try {
            Connection conn = DatabaseService.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setBoolean(3, admin);

            stmt.executeUpdate();
            System.out.println("✅ User registered successfully!");

        } catch (SQLException e) {
            System.out.println("❌ Error registering user: " + e.getMessage());
        }
    }

    public void listUsers() {
        String sql = "SELECT id, name, email, admin FROM users";

        try {
            Connection conn = DatabaseService.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            System.out.println("\n=== USER LIST ===");
            while (rs.next()) {
                System.out.printf("ID: %d | Name: %s | Email: %s | Admin: %s%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getBoolean("admin") ? "Yes" : "No");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error listing users: " + e.getMessage());
        }
    }
}
