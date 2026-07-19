# CommitGraph: Local Code Metrics Analytics

A lightweight, automated Java command-line utility that dynamically parses local source code files, tracks productivity metrics (lines of execution, methods, classes), and safely logs progress into a MySQL database over time.

## 🛠️ Tech Stack & Concepts Covered
- **Java SE:** Object-Oriented Design, I/O Streams (`BufferedReader`), and Exception Handling.
- **Database Architecture:** MySQL schema design for relational data tracking.
- **JDBC (Java Database Connectivity):** `PreparedStatement` optimization, connection lifecycle control, and automated key retrieval.
- **Robust Design Patterns:** Properties-driven database configuration and automated Change Guards to prevent duplicate metric insertion.

## 📊 Core Features
1. **Automated Code Parsing:** Identifies code blocks while natively filtering out code comments and empty lines.
2. **Historical Delta Analysis:** Computes actual lines-of-code growth trends across multi-session runs.
3. **Data Integrity Guard:** Compares live metrics against the latest database snapshot to prevent duplicate writes.
