# Hibernate HQL Lab - Experiment 3

## Overview
This project demonstrates advanced data retrieval using Hibernate Query Language (HQL) including sorting, pagination, filtering, and aggregate functions.

## Project Structure
```
exp-3/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── hibernate/
│       │           ├── entity/
│       │           │   └── Product.java
│       │           ├── util/
│       │           │   └── HibernateUtil.java
│       │           ├── InsertProducts.java
│       │           └── HQLQueries.java
│       └── resources/
│           └── hibernate.cfg.xml
└── pom.xml
```

## Prerequisites
- Java 11 or higher
- MySQL 8.0
- Maven

## Database Setup
1. Create a MySQL database:
```sql
CREATE DATABASE hibernate_db;
```

2. Update database credentials in `src/main/resources/hibernate.cfg.xml`:
```xml
<property name="hibernate.connection.username">your_username</property>
<property name="hibernate.connection.password">your_password</property>
```

## Running the Project

### 1. Insert Sample Products
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.hibernate.InsertProducts"
```

### 2. Execute HQL Queries
```bash
mvn exec:java -Dexec.mainClass="com.hibernate.HQLQueries"
```

## HQL Operations Implemented

### Task 3: Sorting by Price
- Ascending order: `FROM Product ORDER BY price ASC`
- Descending order: `FROM Product ORDER BY price DESC`

### Task 4: Sorting by Quantity
- `FROM Product ORDER BY quantity DESC`

### Task 5: Pagination
- First 3 products: `setFirstResult(0)` and `setMaxResults(3)`
- Next 3 products: `setFirstResult(3)` and `setMaxResults(3)`

### Task 6: Aggregate Functions
- Count total products: `SELECT COUNT(p) FROM Product p`
- Count products with quantity > 0: `SELECT COUNT(p) FROM Product p WHERE p.quantity > 0`
- Count grouped by description: `SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description`
- Min/Max price: `SELECT MIN(p.price), MAX(p.price) FROM Product p`

### Task 7: GROUP BY
- `SELECT p.description, COUNT(p), AVG(p.price) FROM Product p GROUP BY p.description`

### Task 8: WHERE Clause (Price Range)
- `FROM Product WHERE price BETWEEN 1000 AND 20000`

### Task 9: LIKE Queries
- Starting with 'M': `FROM Product WHERE name LIKE 'M%'`
- Ending with 'e': `FROM Product WHERE name LIKE '%e'`
- Containing 'art': `FROM Product WHERE name LIKE '%art%'`
- Exact length: `FROM Product WHERE LENGTH(name) = 5`

## Sample Products
The project includes 8 sample products:
1. Laptop - Electronics - ₹45000 - Qty: 10
2. Mouse - Electronics - ₹500 - Qty: 50
3. Keyboard - Electronics - ₹1500 - Qty: 30
4. Monitor - Electronics - ₹12000 - Qty: 15
5. Headphones - Electronics - ₹2000 - Qty: 0
6. Smartphone - Electronics - ₹25000 - Qty: 20
7. Tablet - Electronics - ₹18000 - Qty: 8
8. Smartwatch - Accessories - ₹8000 - Qty: 12

## Author
Joshika Bhavanam
