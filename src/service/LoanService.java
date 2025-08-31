package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class LoanService {

    
    public void borrowBook(int userId, int bookId) {
        try {
            Connection conn = DatabaseService.getConnection();

            
            String checkBook = "SELECT available FROM books WHERE id = ?";
            try (PreparedStatement checkStmt = conn.prepareStatement(checkBook)) {
                checkStmt.setInt(1, bookId);
                try (ResultSet rs = checkStmt.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("❌ Book not found.");
                        return;
                    }

                    if (!rs.getBoolean("available")) {
                        System.out.println("❌ Book is already borrowed.");
                        return;
                    }
                }
            }

            
            String insertLoan = "INSERT INTO loans(user_id, book_id, loan_date) VALUES (?, ?, ?)";
            try (PreparedStatement loanStmt = conn.prepareStatement(insertLoan)) {
                loanStmt.setInt(1, userId);
                loanStmt.setInt(2, bookId);
                loanStmt.setString(3, LocalDate.now().toString());
                loanStmt.executeUpdate();
            }

            
            String updateBook = "UPDATE books SET available = false WHERE id = ?";
            try (PreparedStatement updateStmt = conn.prepareStatement(updateBook)) {
                updateStmt.setInt(1, bookId);
                updateStmt.executeUpdate();
            }

            System.out.println("✅ Book borrowed successfully!");

        } catch (SQLException e) {
            System.out.println("❌ Error borrowing book: " + e.getMessage());
        }
    }

    
    public void returnBook(int loanId) {
        try {
            Connection conn = DatabaseService.getConnection();

            int bookId;
            
            String findLoan = "SELECT book_id FROM loans WHERE id = ? AND return_date IS NULL";
            try (PreparedStatement findStmt = conn.prepareStatement(findLoan)) {
                findStmt.setInt(1, loanId);
                try (ResultSet rs = findStmt.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("❌ Loan not found or already returned.");
                        return;
                    }
                    bookId = rs.getInt("book_id");
                }
            }

            
            String updateLoan = "UPDATE loans SET return_date = ? WHERE id = ?";
            try (PreparedStatement updateLoanStmt = conn.prepareStatement(updateLoan)) {
                updateLoanStmt.setString(1, LocalDate.now().toString());
                updateLoanStmt.setInt(2, loanId);
                updateLoanStmt.executeUpdate();
            }

            
            String updateBook = "UPDATE books SET available = true WHERE id = ?";
            try (PreparedStatement updateBookStmt = conn.prepareStatement(updateBook)) {
                updateBookStmt.setInt(1, bookId);
                updateBookStmt.executeUpdate();
            }

            System.out.println("✅ Book returned successfully!");

        } catch (SQLException e) {
            System.out.println("❌ Error returning book: " + e.getMessage());
        }
    }

    
    public void listActiveLoans() {
        String sql = """
            SELECT loans.id, users.name, books.title, loans.loan_date
            FROM loans
            JOIN users ON loans.user_id = users.id
            JOIN books ON loans.book_id = books.id
            WHERE loans.return_date IS NULL
        """;

        try {
            Connection conn = DatabaseService.getConnection();
            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                System.out.println("\n=== ACTIVE LOANS ===");
                while (rs.next()) {
                    System.out.printf("Loan ID: %d | User: %s | Book: %s | Date: %s%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("title"),
                            rs.getString("loan_date"));
                }
            }
        } catch (SQLException e) {
            System.out.println("❌ Error listing active loans: " + e.getMessage());
        }
    }
}
