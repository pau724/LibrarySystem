package service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseService {
    private static Connection connection;

    public static void connect() {
        try {
            if (connection == null || connection.isClosed()) {
                String url = "jdbc:sqlite:library.db";
                connection = DriverManager.getConnection(url);
                System.out.println("✅ Database connected successfully.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Database connection failed.");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        return connection;
    }

    public static void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("🔒 Database connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
