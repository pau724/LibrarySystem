package util;

import java.util.Scanner;
import service.UserService;
import service.BookService;
import service.LoanService;

public class Menu {
    private Scanner scanner = new Scanner(System.in);

    public void showMainMenu() {
        int option = -1;
        while (option != 0) {
            System.out.println("\n=== LIBRARY SYSTEM ===");
            System.out.println("1. List books");
            System.out.println("2. Add book");
            System.out.println("3. Register user");
            System.out.println("4. Borrow book");
            System.out.println("5. Return book");
            System.out.println("6. Admin mode");
            System.out.println("7. List users");
            System.out.println("8. List active loans");
            System.out.println("0. Exit");

            System.out.print("Choose an option: ");
            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                option = -1;
            }

            switch (option) {
                case 1 -> {
                    BookService bookService = new BookService();
                    bookService.listBooks();
                }
                case 2 -> {
                    System.out.println("=== ADD BOOK ===");
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter year: ");
                    int year = Integer.parseInt(scanner.nextLine());

                    BookService bookService = new BookService();
                    bookService.addBook(title, author, year);
                }
                case 3 -> {
                    System.out.println("=== REGISTER USER ===");
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();
                    System.out.print("Is admin? (true/false): ");
                    boolean admin = Boolean.parseBoolean(scanner.nextLine());

                    UserService userService = new UserService();
                    userService.registerUser(name, email, admin);
                }
                case 4 -> {
                    System.out.println("=== BORROW BOOK ===");
                    System.out.print("Enter user ID: ");
                    int userId = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter book ID: ");
                    int bookId = Integer.parseInt(scanner.nextLine());

                    LoanService loanService = new LoanService();
                    loanService.borrowBook(userId, bookId);
                }
                case 5 -> {
                    System.out.println("=== RETURN BOOK ===");
                    System.out.print("Enter loan ID: ");
                    int loanId = Integer.parseInt(scanner.nextLine());

                    LoanService loanService = new LoanService();
                    loanService.returnBook(loanId);
                }
                case 6 -> {
                    System.out.println("Entering admin mode... (to implement)");
                }
                case 7 -> {
                    UserService userService = new UserService();
                    userService.listUsers();
                }
                case 8 -> {
                    LoanService loanService = new LoanService();
                    loanService.listActiveLoans();
                }
                case 0 -> {
                    System.out.println("Goodbye!");
                    service.DatabaseService.close();
                }
                default -> System.out.println("Invalid option, try again.");
            }
        }
    }
}
