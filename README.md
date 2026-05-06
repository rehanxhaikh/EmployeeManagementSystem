# Employee Management System

A simple Java console-based application developed using Java, JDBC, and MySQL to manage employee records.

## Features
- Add Employee Records
- MySQL Database Connectivity
- JDBC Integration
- Console-Based User Input

## Technologies Used
- Java
- JDBC
- MySQL
- VS Code

## Project Structure

EmployeeManagementSystem/
│
├── lib/
├── src/
│   ├── Employee.java
│   ├── DBConnection.java
│   ├── EmployeeDAO.java
│   └── Main.java
│
├── .gitignore
└── README.md

## Database Setup

```sql
CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100),
    department VARCHAR(50),
    salary DOUBLE
);
```sql

## How to Run

### Compile 

javac -cp ".;lib/mysql-connector-j-9.7.0.jar" src/*.java

### Run

java -cp ".;lib/mysql-connector-j-9.7.0.jar;src" Main
