# 💰 Expense Tracker Application

A desktop Expense Tracker built with **Java Swing** and **MySQL** using **JDBC** for database connectivity.

## Prerequisites

1. **JDK 8+** installed ([Download JDK](https://www.oracle.com/java/technologies/downloads/))
2. **MySQL Server** installed and running ([Download MySQL](https://dev.mysql.com/downloads/mysql/))
3. **MySQL Connector/J** JAR file ([Download](https://dev.mysql.com/downloads/connector/j/))
   - Download the **Platform Independent** ZIP file
   - Extract and place `mysql-connector-j-X.X.XX.jar` in the project root folder

## Database Setup

1. Open MySQL command line or MySQL Workbench
2. Run the SQL script:
   ```sql
   source C:/Jayesh/Muskan/ExpenseTracker/sql/schema.sql
   ```
   Or copy-paste the contents of `sql/schema.sql` and execute.

## Compile & Run

### Step 1: Open terminal in the project directory
```cmd
cd C:\Jayesh\Muskan\ExpenseTracker
```

### Step 2: Compile all Java files
```cmd
javac -cp ".;src;mysql-connector-j-*.jar" -d out src\Main.java src\model\*.java src\dao\*.java src\service\*.java src\ui\*.java src\util\*.java
```

### Step 3: Run the application
```cmd
java -cp "out;mysql-connector-j-*.jar" Main
```

## Project Structure

```
ExpenseTracker/
├── sql/
│   └── schema.sql              # Database creation script
├── src/
│   ├── Main.java               # Entry point
│   ├── model/
│   │   ├── User.java
│   │   ├── Income.java
│   │   └── Expense.java
│   ├── dao/
│   │   ├── UserDAO.java
│   │   ├── IncomeDAO.java
│   │   └── ExpenseDAO.java
│   ├── service/
│   │   ├── AuthService.java
│   │   ├── IncomeService.java
│   │   ├── ExpenseService.java
│   │   └── ReportService.java
│   ├── ui/
│   │   ├── UIConstants.java
│   │   ├── LoginFrame.java
│   │   ├── RegisterFrame.java
│   │   ├── DashboardFrame.java
│   │   ├── AddIncomeFrame.java
│   │   ├── AddExpenseFrame.java
│   │   ├── ViewTransactionsFrame.java
│   │   └── ReportFrame.java
│   └── util/
│       └── DatabaseConnection.java
└── README.md
```

## Features

- ✅ User Registration & Login
- ✅ Add/Edit/Delete Income entries
- ✅ Add/Edit/Delete Expense entries (with categories)
- ✅ Dashboard with total income, expenses & balance
- ✅ Reports with date range & category filters
- ✅ Modern dark-themed UI
- ✅ MySQL database with foreign key relationships
- ✅ Layered architecture (UI → Service → DAO)

## Database Configuration

Default credentials in `src/util/DatabaseConnection.java`:
- **Host:** localhost:3306
- **Database:** expense_tracker
- **User:** root
- **Password:** 1234

Update these if your MySQL configuration is different.
