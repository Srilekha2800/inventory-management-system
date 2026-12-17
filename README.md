
# Inventory Management System

A console-based inventory management backend built with Java and MySQL.

This project is being developed as a practical learning project to understand real-world Java backend development, backend architecture, database integration, business logic, and eventually Spring Boot REST API development.

## Current Status

Phase 1 — Requirements & Project Documentation

## Technology Stack

- Java 21
- Core Java
- MySQL
- JDBC
- Spring Boot — planned future version

## JDBC database configuration

The console application reads its database settings from environment variables. In
PowerShell, set them in the same terminal before starting Java:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/database_name"
$env:DB_USERNAME = "your_mysql_username"
$env:DB_PASSWORD = "your_mysql_password"
```

Run the connection check from `version-1-console` with:

```powershell
mvn compile exec:java "-Dexec.mainClass=com.inventory.DBConnectionCheck"
```

## Project Goal

To build an inventory management backend while learning how real-world backend systems are designed, structured, implemented, tested, and eventually exposed through REST APIs.
=======


