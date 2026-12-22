# Inventory Management System

A Java-based, database-driven Inventory Management System developed using **Core Java, JDBC, MySQL, and Maven**. The project follows a modular, layered architecture to manage inventory operations while maintaining data consistency and separation of responsibilities.

## Project Status

**Currently Implemented:** Category Management Module

**In Progress:** JUnit Testing

**Planned Modules:** Product Management, Stock Transactions, and Role-Based Access Control.

## Tech Stack

- **Programming Language:** Java 21
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **Build & Dependency Management:** Maven
- **Testing:** JUnit 5 (In Progress)
- **Version Control:** Git and GitHub

## Implemented Features – Category Management

The Category Management module supports:

- **Add Category:** Create categories with a name and optional description.
- **View Categories:** Retrieve and display active categories from the database.
- **Search Category:** Find categories using their unique ID.
- **Update Category:** Modify category details with input validation.
- **Deactivate Category:** Soft-deactivate categories instead of permanently deleting records.
- **Duplicate Prevention:** Prevent duplicate category names.
- **Relational Integrity:** Restrict category deactivation when active products are associated with it.

## Application Architecture

The application follows a layered architecture to separate responsibilities:

- **Model Layer:** Represents category data.
- **DAO Layer:** Handles database operations using JDBC and PreparedStatement.
- **Service Layer:** Implements business logic and validation rules.
- **Menu Layer:** Provides a console-based interface for user interaction.
- **Utility Layer:** Manages database connectivity.

Database resources are managed using Java's try-with-resources mechanism.


## Testing

JUnit 5 testing is currently in progress.

Planned testing coverage includes:
- Service-layer business logic and validation.
- Category management operations.
- Database integration and persistence.

## Future Enhancements

The console-based implementation serves as the foundation for a future Spring Boot version using Spring Data JPA/Hibernate and REST APIs, followed by frontend integration.

