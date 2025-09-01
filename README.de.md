# LibrarySystem 📚

**LibrarySystem** ist eine kleine Java-Konsolenanwendung zur Simulation eines Bibliothekssystems mit echter Datenbankintegration (SQLite).  
Das Projekt zeigt **OOP (Objektorientierung)**, **JDBC mit SQLite** und einfache **CRUD-Operationen**.  
Es wurde als Teil meines Studenten-Portfolios (Werkstudent-Bewerbungen) entwickelt.

---

## ✨ Funktionen
- **Benutzerverwaltung**
  - Benutzer registrieren (normal oder Admin)
  - Alle registrierten Benutzer anzeigen
- **Bücherverwaltung**
  - Neue Bücher hinzufügen
  - Verfügbare Bücher anzeigen
- **Ausleihen**
  - Bücher ausleihen (nur wenn verfügbar)
  - Bücher zurückgeben
  - Aktive Ausleihen anzeigen

---

## 🛠 Technologie-Stack
- Java 21
- SQLite (lokale Datei-Datenbank)
- JDBC
- Läuft in **Eclipse** oder über die Konsole

---

## 📂 Projektstruktur
src/
├── main/Main.java
├── util/Menu.java
├── model/Book.java, Loan.java, User.java
└── service/DatabaseService, UserService, BookService, LoanService
---

## ▶️ Ausführen

### Option A — Eclipse
1. Projekt in Eclipse importieren.
2. `Main` starten (Rechtsklick → **Run As → Java Application**).

### Option B — Konsole
Vom Projektordner aus:
```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out main.Main
Roadmap / Nächste Schritte
Eingabevalidierung
Verbesserte Persistenz (WAL-Mode / Konfiguration)
Reports exportieren (CSV oder JSON)
Unit Tests (JUnit 5)
Optional: GUI (JavaFX) oder REST API (Spring Boot)👩🏻‍💻 Autorin
Paula Espinoza — Studentin der Informatik
Dieses Projekt ist Teil meines Portfolios für Werkstudent-Stellen.
