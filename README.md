# Gift Shop Ordering System

A database-focused academic project that models the core operations of a gift shop, including customers, gifts, categories, orders, payments, delivery, coupons, and gift customization. The project covers relational database design, Java persistence with JPA/Hibernate, and PostgreSQL database programming.

## Project Overview

The system is designed to represent a gift shop ordering workflow, from managing the gift catalog and customer information to recording orders, payments, delivery details, and personalized gift options.

This repository is organized into two project phases:

- **Phase 1 – Database Design:** requirements documentation, ERD, relational schema, and PostgreSQL table creation.
- **Phase 2 – Implementation & Advanced Database Features:** Java 21 application using JPA/Hibernate, sample data seeding, CRUD operations, Flyway migrations, and advanced PostgreSQL objects.

> **Project scope:** This is a database and Java persistence project. It is not a deployed e-commerce website or a production payment-processing system.

## Main Features

- Relational data model for customers, phone numbers, categories, gifts, coupons, orders, order items, customizations, payments, and deliveries.
- Primary keys, foreign keys, composite keys, unique constraints, and check constraints.
- Java entity mapping with Jakarta Persistence (JPA) and Hibernate ORM.
- Sample data seeding across the system's main entities.
- Gift maintenance operations to update gift price and stock.
- Coupon deletion using JPA transactions.
- Versioned database migrations with Flyway.
- PostgreSQL functions, stored procedures, views, materialized views, and indexes.
- Screenshots documenting database structure and execution results.

## Technology Stack

| Technology | Usage |
| --- | --- |
| Java 21 | Application implementation |
| PostgreSQL | Relational database |
| SQL / PL/pgSQL | Schema definition and database logic |
| Jakarta Persistence (JPA) 3.1 | Object-relational mapping API |
| Hibernate ORM 6.4 | JPA implementation |
| Maven | Dependency and build management |
| Flyway 11 | Database schema migrations |
| pgAdmin | Database inspection and screenshots |
| NetBeans | Java project development |

## Database Design

The database model includes the following main entities:

| Entity | Purpose |
| --- | --- |
| Customer | Customer profile and address information |
| Customer Phone | Customer phone numbers, using a composite key |
| Category | Gift categories |
| Gift | Gift catalog, pricing, and stock |
| Coupon | Discount codes and validity rules |
| Orders | Customer orders and order status |
| Order Item | Gifts and quantities included in each order |
| Customization | Personalized messages and wrapping options |
| Payment | Payment method, status, and amount |
| Delivery | Delivery status, tracking number, and fees |

The schema uses relational constraints to maintain data integrity, including positive-value checks, valid status values, uniqueness rules, and referential actions.

## Advanced Database Objects

The project includes PostgreSQL database objects for business logic and reporting:

- **Function – `calculate_order_total`:** calculates an order's total using its items, applicable discount, and delivery fee.
- **Stored Procedure – `confirm_order_and_deduct_stock`:** validates an order and available inventory before updating the order status and deducting stock.
- **View – `vw_order_full_details`:** combines order, customer, coupon, payment, and delivery information.
- **Materialized View – `mv_category_sales_report`:** provides category-level sales information.
- **Indexes:** support common lookups involving order status, customers, gift categories, and prices.

The SQL files under `Phase-2/Advanced-DB-Objects` contain the standalone definitions of these objects. The Flyway migration scripts are maintained separately under the Java project's resources.

## Repository Structure

```text
Gift-Shop-Ordering-System/
├── Phase-1/
│   ├── ERD_Diagram.drawio.png
│   ├── Relational_Schema.png
│   ├── GiftStoreDB.sql
│   ├── Mainstream_101_Gift_Shop_Ordering_System.pdf
│   ├── Project_Assumptions_Document.pdf
│   └── Team_Tasks_Phase1.md
│
├── Phase-2/
│   ├── Advanced-DB-Objects/
│   │   ├── functions.sql
│   │   ├── procedures.sql
│   │   ├── views.sql
│   │   └── indexes.sql
│   │
│   └── GiftShopOrderingSystem/
│       ├── pom.xml
│       └── src/
│           └── main/
│               ├── java/giftshop/
│               │   ├── entity/
│               │   ├── seed/
│               │   ├── service/
│               │   ├── util/
│               │   ├── FlywayMigrationRunner.java
│               │   └── GiftShopOrderingSystem.java
│               └── resources/
│                   ├── META-INF/persistence.xml
│                   └── db/migration/
│
├── Screenshots/
│   ├── 1_Codefirst_Schema/
│   ├── 2_Advanced_DB_Objects/
│   └── 3_Bonus_Deliverables/
│
└── README.md
```

## Screenshots

### Database Schema & Sample Data

![Database tables](Screenshots/1_Codefirst_Schema/01_pgadmin_10_tables.png)

![Seeded database tables](Screenshots/1_Codefirst_Schema/02_seeded_data_tables.png)

### Advanced Database Objects

![Function execution](Screenshots/2_Advanced_DB_Objects/01_function_execute.png)

![Stored procedure execution](Screenshots/2_Advanced_DB_Objects/02_procedure_execute.png)

![Database view result](Screenshots/2_Advanced_DB_Objects/03_standard_view_select.png)

![Materialized view result](Screenshots/2_Advanced_DB_Objects/04_materialized_view_select.png)

### Additional Operations

![Java update and delete output](Screenshots/3_Bonus_Deliverables/01_netbeans_update_delete_output.png)

![Flyway migration output](Screenshots/3_Bonus_Deliverables/04_flyway_netbeans_output.png)

## Getting Started

### Prerequisites

- JDK 21
- Apache Maven
- PostgreSQL
- An IDE such as NetBeans or IntelliJ IDEA (optional)

### 1. Clone the Repository

```bash
git clone https://github.com/ahmedsaidgad1/Gift-Shop-Ordering-System.git
cd Gift-Shop-Ordering-System
```

### 2. Configure PostgreSQL

Create a local PostgreSQL database and configure the connection settings used by the Java project in:

```text
Phase-2/GiftShopOrderingSystem/src/main/resources/META-INF/persistence.xml
```

The Flyway migration runner has its own database connection configuration in `FlywayMigrationRunner.java`. Configure it for the database you intend to migrate before running that entry point.

**Security note:** Database connection credentials are currently stored in source-controlled configuration files. Replace them with local environment-based configuration before using or sharing the project, and rotate any credentials that have already been committed. Never commit real passwords.

### 3. Build the Java Project

From the Java project directory:

```bash
cd Phase-2/GiftShopOrderingSystem
mvn clean package
```

### 4. Run the Application

Open `Phase-2/GiftShopOrderingSystem` as a Maven project in your IDE and run:

```text
giftshop.GiftShopOrderingSystem
```

The application seeds sample records when the database is empty, then demonstrates gift price/stock updates and coupon deletion.

To run the database migrations separately, use the `giftshop.FlywayMigrationRunner` entry point after configuring its PostgreSQL connection. Run migrations against a suitable database; do not point them at a database containing data you need to preserve without reviewing the migration scripts first.

## Learning Outcomes

This project demonstrates practical experience with:

- ER modeling and relational schema design.
- Mapping relational tables to Java entities.
- Managing entity relationships and composite primary keys.
- Database constraints and referential integrity.
- Transaction handling and CRUD operations with JPA.
- Writing PostgreSQL functions and stored procedures.
- Creating views, materialized views, and indexes.
- Managing schema changes with Flyway.

## Contributors

**Team 101 – Gift Shop Ordering System**

See [Phase 1 Team Contributions](Phase-1/Team_Tasks_Phase1.md) for the task allocation and contributions.

---

Developed as an academic database project.
