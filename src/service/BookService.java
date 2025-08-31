package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookService {

    
    public void addBook(String title, String author, int year) {
        String sql = "INSERT INTO books (title, author, year, available) VALUES (?, ?, ?, ?)";

        try {
            Connection conn = DatabaseService.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.setInt(3, year);
            stmt.setBoolean(4, true); // nuevo libro siempre disponible

            stmt.executeUpdate();
            System.out.println("✅ Book added successfully!");

        } catch (SQLException e) {
            System.out.println("❌ Error adding book: " + e.getMessage());
        }
    }

    
    public void listBooks() {
        String sql = "SELECT id, title, author, year, available FROM books";

        try {
            Connection conn = DatabaseService.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            System.out.println("\n=== BOOK LIST ===");
            while (rs.next()) {
                System.out.printf("ID: %d | %s by %s (%d) | %s%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("year"),
                        rs.getBoolean("available") ? "Available" : "Borrowed");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error listing books: " + e.getMessage());
        }
    }
}

