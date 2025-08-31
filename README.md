# LibrarySystem 📚

A simple but complete **Java console application** that simulates a small library system with real database integration.  
Built to showcase **OOP**, **JDBC with SQLite**, and basic **CRUD operations** — ideal for a student portfolio (Werkstudent applications).

---

## ✨ Features
- **User management**
  - Register users (normal or admin)
  - List all registered users
- **Book management**
  - Add new books
  - List available books
- **Loan management**
  - Borrow books (only if available)
  - Return books (update loan record)
  - List active loans

---

## 🛠 Tech Stack
- Java 21
- SQLite (local file-based database)
- JDBC
- Runs in **Eclipse** or via terminal

---

## 📂 Project Structure
src/
├── main/
│ └── Main.java
├── util/
│ └── Menu.java
├── model/ (future expansion)
└── service/
├── DatabaseService.java
├── UserService.java
├── BookService.java
└── LoanService.java
---

## ▶️ How to Run

### Option A — Eclipse
1. Import / open the project in Eclipse.
2. Run `Main` (Right click → **Run As → Java Application**).

### Option B — Terminal
From the project root:

```bash
# Compile all sources to /out
mkdir -p out
javac -d out $(find src -name "*.java")

# Run
java -cp out main.Main
Requires Java 17+ (tested with Java 21).✅ Database connected successfully.

=== LIBRARY SYSTEM ===
1. List books
2. Add book
3. Register user
4. Borrow book
5. Return book
6. Admin mode
7. List users
8. List active loans
0. Exit
Choose an option: 3
=== REGISTER USER ===
Enter name: Paula
Enter email: paula@mail.com
Is admin? (true/false): true
✅ User registered successfully!

Choose an option: 2
=== ADD BOOK ===
Enter title: Inception
Enter author: Christopher Nolan
Enter year: 2010
✅ Book added successfully!

Choose an option: 4
=== BORROW BOOK ===
Enter user ID: 1
Enter book ID: 1
✅ Book borrowed successfully!

Choose an option: 8
=== ACTIVE LOANS ===
Loan ID: 1 | User: Paula | Book: Inception | Date: 2025-08-28
Roadmap / Next Steps
Input validation
Persistence improvements (WAL mode / config)
Export reports (CSV or JSON)
Unit tests (JUnit 5)
Optional: GUI (JavaFX) or REST API (Spring Boot)
👩🏻‍💻 Author
Paula Espinoza — Computer Science student.
This project is part of my portfolio for Werkstudent positions.
