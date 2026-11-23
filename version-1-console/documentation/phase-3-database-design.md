# Inventory Management System — Database Design

**Project:** Inventory Management System  
**Version:** 1.0 — Console Application  
**Database:** MySQL  
**Status:** Schema implemented and initial verification completed

---

## 1. Overview

The Inventory Management System uses a relational MySQL database to manage product categories, users, product information, current stock levels, and inventory transaction history.

The database consists of four tables:

1. `categories`
2. `users`
3. `products`
4. `stock_transactions`

The design uses primary keys, foreign keys, unique constraints, check constraints, default values, and indexes to maintain data integrity and support common application queries.

## 2. Database Structure

### 2.1 Categories

**Purpose:** Stores product categories used to classify inventory items.

| Column | Data type | Constraints |
|---|---|---|
| category_id | INT | Primary key, auto-increment |
| name | VARCHAR(100) | NOT NULL, UNIQUE |
| description | TEXT | Optional |
| active | BOOLEAN | NOT NULL, DEFAULT TRUE |

**Design decisions:**
- Category names must be unique.
- Categories are deactivated instead of physically deleted when they should no longer be used.
- Existing products retain their category references.

### 2.2 Users

**Purpose:** Stores user login information and access roles.

| Column | Data type | Constraints |
|---|---|---|
| user_id | INT | Primary key, auto-increment |
| username | VARCHAR(100) | NOT NULL, UNIQUE |
| password_hash | VARCHAR(255) | NOT NULL |
| role | VARCHAR(20) | NOT NULL, CHECK |
| active | BOOLEAN | NOT NULL, DEFAULT TRUE |

**Allowed roles:**
- `ADMIN`
- `EMPLOYEE`

**Design decisions:**
- Multiple administrators and employees are allowed.
- Usernames must be unique.
- Passwords are stored as secure password hashes, not plain text.
- Users can be deactivated without deleting their records or historical references.

### 2.3 Products

**Purpose:** Stores product details, prices, stock balances, reorder levels, and category associations.

| Column | Data type | Constraints |
|---|---|---|
| product_id | INT | Primary key, auto-increment |
| product_name | VARCHAR(150) | NOT NULL |
| product_price | DECIMAL(10,2) | NOT NULL, CHECK >= 0 |
| current_stock | INT | NOT NULL, DEFAULT 0, CHECK >= 0 |
| reorder_level | INT | NOT NULL, DEFAULT 0, CHECK >= 0 |
| category_id | INT | NOT NULL, foreign key |
| active | BOOLEAN | NOT NULL, DEFAULT TRUE |

**Design decisions:**
- Each product belongs to one existing category.
- A category can contain multiple products.
- Product prices use `DECIMAL(10,2)` to represent monetary values.
- Stock quantities and reorder levels must be nonnegative whole numbers.
- `current_stock` represents the latest available stock balance.
- Normal product updates must not directly modify the stock balance.
- Inactive products retain their transaction history.

### 2.4 Stock Transactions

**Purpose:** Maintains a historical record of inventory movements.

| Column | Data type | Constraints |
|---|---|---|
| transaction_id | INT | Primary key, auto-increment |
| product_id | INT | NOT NULL, foreign key |
| user_id | INT | NOT NULL, foreign key |
| type | VARCHAR(20) | NOT NULL, CHECK |
| quantity | INT | NOT NULL, CHECK > 0 |
| created_at | DATETIME | NOT NULL, DEFAULT CURRENT_TIMESTAMP |

**Allowed transaction types:**
- `OPENING_STOCK`
- `STOCK_IN`
- `STOCK_OUT`

**Design decisions:**
- Each transaction belongs to an existing product and user.
- Transaction quantities must be positive.
- The timestamp is generated automatically when a transaction is inserted without an explicit timestamp.
- Transaction records are historical records and should not be physically deleted during normal application operations.
- A stock transaction records the movement; application logic is responsible for updating the product's current stock balance.

---

## 3. Entity Relationships

| Relationship | Cardinality | Foreign key |
|---|---|---|
| Categories → Products | One-to-many | products.category_id |
| Products → Stock Transactions | One-to-many | stock_transactions.product_id |
| Users → Stock Transactions | One-to-many | stock_transactions.user_id |

### Relationship explanation

- One category can contain multiple products.
- Each product belongs to one category.
- One product can have multiple stock transactions.
- One user can perform multiple stock transactions.
- Each stock transaction references one product and one user.

---

## 4. Constraints and Data Integrity

The database implements the following constraints:

| Constraint | Implementation | Purpose |
|---|---|---|
| Primary key | All four tables | Unique record identification |
| Auto-increment | All primary keys | Automatic ID generation |
| NOT NULL | Mandatory columns | Prevent missing required values |
| UNIQUE | categories.name, users.username | Prevent duplicate values |
| CHECK | users.role | Restrict allowed roles |
| CHECK | products.product_price | Prevent negative prices |
| CHECK | products.current_stock | Prevent negative stock |
| CHECK | products.reorder_level | Prevent negative reorder levels |
| CHECK | stock_transactions.type | Restrict transaction types |
| CHECK | stock_transactions.quantity | Require positive quantities |
| Foreign key | products.category_id | Enforce valid categories |
| Foreign key | stock_transactions.product_id | Enforce valid products |
| Foreign key | stock_transactions.user_id | Enforce valid users |
| DEFAULT | active columns | Set records active by default |
| DEFAULT | stock columns | Initialize stock and reorder level to zero |
| DEFAULT | created_at | Automatically record transaction time |

Foreign-key relationships use the default restrictive behavior rather than cascading deletes. This protects historical references.

---

## 5. Index Design

The following indexes were identified during index verification.

| Table | Index | Column |
|---|---|---|
| categories | PRIMARY | category_id |
| categories | UNIQUE | name |
| users | PRIMARY | user_id |
| users | UNIQUE | username |
| products | PRIMARY | product_id |
| products | Foreign-key index | category_id |
| stock_transactions | PRIMARY | transaction_id |
| stock_transactions | Foreign-key index | product_id |
| stock_transactions | Foreign-key index | user_id |

The following additional indexes are planned for common queries:

| Index | Column | Query purpose |
|---|---|---|
| idx_product_name | products.product_name | Product-name lookup |
| idx_transaction_created_at | stock_transactions.created_at | Date-based transaction history and reports |

Primary-key, unique, and foreign-key indexes are not duplicated unnecessarily.

---

## 6. Important Business Rules

1. Product stock cannot be negative.
2. Stock transaction quantity must always be greater than zero.
3. Opening stock must be recorded as an `OPENING_STOCK` transaction when initial stock is provided.
4. Stock-in transactions increase the current stock.
5. Stock-out transactions decrease the current stock.
6. A stock-out operation must not exceed the available stock.
7. The current stock balance and corresponding transaction record must be updated together.
8. Inactive products cannot receive normal stock movements.
9. Inactive users cannot log in.
10. Product, category, and user deactivation must preserve historical records.
11. Category deactivation must not leave active products assigned to an unusable category.
12. Product prices and inventory quantities must satisfy their database constraints.

---

## 7. Database Transaction Requirement

Operations that modify both a product's stock balance and its transaction history must be performed atomically.

For example, a stock-in operation should:
1. Update the product's current stock.
2. Insert a corresponding stock transaction.
3. Commit both operations together.

If either operation fails, the application should roll back the database transaction.

This will be implemented in the JDBC business-logic layer.

---

## 8. Verification Performed

The following initial checks were performed in MySQL Workbench:

- Created all four tables.
- Inserted sample categories.
- Inserted sample users.
- Inserted sample products.
- Inserted sample stock transactions.
- Verified table structures using `DESCRIBE`.
- Inspected table definitions using `SHOW CREATE TABLE`.
- Inspected indexes using `SHOW INDEX`.
- Tested primary-key and unique-value behavior.
- Tested foreign-key references.
- Tested product price and stock constraints.
- Tested transaction quantity and type constraints.

**Sample transaction data:** The database contains opening-stock, stock-in, and stock-out examples. These sample history records were inserted directly for schema testing; they do not themselves update `products.current_stock`.

---

## 9. Project SQL Files

The schema is maintained in:

`version-1-console/sql/inventory_schema.sql`

This file contains the database selection, table creation statements, constraints, and additional indexes.

Sample data may be maintained separately in:

`version-1-console/sql/sample_data.sql`

Keeping schema creation separate from sample data makes the database easier to recreate and test.

---

## 10. Scope and Future Implementation

The database supports the Version 1 console application's planned modules:

- Category management
- Product management
- User management
- Inventory stock management
- Transaction history
- Inventory reports

The Java application will later connect to this database through JDBC and implement authentication, authorization, stock validation, and transactional updates.

The database schema is the foundation for the next implementation phase.