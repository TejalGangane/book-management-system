# Book Management System (Java + JDBC + MySQL)

A console-based Java application to add, update, delete, search, sort, and display
book records, backed by a MySQL database via JDBC.

## Features
- Add / Update / Delete book records
- Search books by title, author, or genre
- Display all books sorted by ID, title, author, price, or quantity
- Input validation and exception handling for all operations
- Clean OOP structure: `Book` (model), `BookDAO` (data access), `DBConnection` (connection manager), `Main` (console UI)

## Tech Stack
- Java 17+ (uses `switch` expressions)
- JDBC (`java.sql`)
- MySQL 8+
- MySQL Connector/J (JDBC driver)

## Project Structure
```
BookManagementSystem/
├── src/com/tejal/bms/
│   ├── Book.java          # Model class
│   ├── DBConnection.java  # JDBC connection manager
│   ├── BookDAO.java       # CRUD operations (PreparedStatements)
│   └── Main.java          # Console menu / entry point
├── schema.sql             # Database + table creation script
└── README.md
```

## Setup & Run

### 1. Create the database
Open MySQL and run:
```bash
mysql -u root -p < schema.sql
```
This creates the `book_management_db` database with a `books` table and a few sample rows.

### 2. Download the MySQL JDBC driver
Download **mysql-connector-j** (the `.jar` file) from:
https://dev.mysql.com/downloads/connector/j/

### 3. Update DB credentials
Edit `src/com/tejal/bms/DBConnection.java` and set your MySQL username/password:
```java
private static final String URL = "jdbc:mysql://localhost:3306/book_management_db";
private static final String USER = "root";
private static final String PASSWORD = "your_mysql_password";
```

### 4. Compile
```bash
cd src
javac com/tejal/bms/*.java
```

### 5. Run (with the driver jar on classpath)
**Windows:**
```bash
java -cp .;mysql-connector-j-8.x.x.jar com.tejal.bms.Main
```
**macOS / Linux:**
```bash
java -cp .:mysql-connector-j-8.x.x.jar com.tejal.bms.Main
```

## Sample Menu
```
1. Add Book
2. Display All Books (sorted)
3. Update Book
4. Delete Book
5. Search Book
6. Exit
```

## Author
Tejal Rajesh Gangane
