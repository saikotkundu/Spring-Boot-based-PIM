# 🛍️ Product Inventory Manager: Spring Boot Edition

A REST API backend for managing products and running a small online store. It started as a lab assignment for the **CSC4163 Advanced Programming with Java** course and grew into a full e-commerce backend with users, cart, orders, invoices and sales reports.

It demonstrates core Java backend concepts: Spring Boot, JDBC, REST API design, role-based security and AOP logging.

## ✨ Features

**Product management**
- **Expiry Alert System:** finds products expiring within 7 days
- **Auto-Discount Engine:** applies a 20% discount to soon-to-expire items
- **Category View:** list products by category

**Store features (v2.0)**
- **Users and roles:** `ADMIN` and `USER`, with BCrypt password hashing
- **Cart:** add products, change quantity, remove items
- **Wishlist:** save products for later
- **Orders:** place an order from the cart and view past orders
- **Invoices:** generate an invoice per order, with discounts applied per item
- **Sales Report:** total revenue, revenue by category, number of orders and best-selling products
- **Activity Logging:** every API, service and repository call is logged with the username and time to `app.log`

## 🛠️ Tech Stack

| Layer        | Technology              | Badge |
|--------------|-------------------------|-------|
| Framework    | Spring Boot 3.5         | ![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat&logo=spring&logoColor=white) |
| Security     | Spring Security         | ![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=flat&logo=springsecurity&logoColor=white) |
| Database     | MySQL 8.0               | ![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat&logo=mysql&logoColor=white) |
| Data Access  | Spring JDBC Template    | ![JDBC](https://img.shields.io/badge/JDBC-007396?style=flat&logo=java&logoColor=white) |
| Logging      | Spring AOP + Logback    | ![AOP](https://img.shields.io/badge/AOP-6DB33F?style=flat&logo=spring&logoColor=white) |
| API Testing  | Postman                 | ![Postman](https://img.shields.io/badge/Postman-FF6C37?style=flat&logo=postman&logoColor=white) |
| API Format   | RESTful JSON            | ![REST](https://img.shields.io/badge/REST-02569B?style=flat&logo=rest&logoColor=white) |
| Build Tool   | Maven                   | ![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat&logo=apache-maven&logoColor=white) |

## 🚀 Quick Start

### Prerequisites
- Java 17+
- MySQL 8.0+
- Maven 3.6+ (or use the included `mvnw` wrapper)

### Installation

1. Clone the repository:
```bash
git clone https://github.com/saikotkundu/Product-Inventory-Manager.git
cd Product-Inventory-Manager
```

2. Create the database:
```sql
CREATE DATABASE product_management;
```
Then create the tables using `src/main/resources/Schema.sql`.

3. Check your database settings in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/product_management
spring.datasource.username=root
spring.datasource.password=
server.port=8089
```

4. Run the application:
```bash
./mvnw spring-boot:run
```
The API will be available at `http://localhost:8089`.

## 📡 API Endpoints

| Area | Base Path | Main Operations |
|------|-----------|-----------------|
| Products | `/api/products` | `GET /view`, `POST /add`, `PATCH /edit/{id}`, `GET /view/expire`, `GET /view/discount`, `GET /view/{productCategory}` |
| Users | `/api/users` | `GET /view`, `GET /view/{id}`, `POST /add` |
| Cart | `/api/cart` | `GET /view`, `GET /view/{user_id}`, `POST /add`, `POST /add/singleProduct`, `PUT /change_quantity/{id}`, `DELETE /delete/{id}` |
| Wishlist | `/api/wishlist` | `GET /view`, `GET /view/{user_id}`, `POST /add` |
| Orders | `/api/order` | `POST /place/{user_id}`, `GET /view/{user_id}` |
| Order Details | `/api/order-details` | `GET /{user_id}` |
| Invoice | `/api/generate_invoice` | `GET /{user_id}/{order_id}` |
| Sales Report | `/api/sales_report` | `GET /view` |

## 🔐 Access Control

| Role | Can access |
|------|------------|
| `USER` | Discounted products, own cart, own wishlist |
| `ADMIN` | Everything else, including invoices and sales reports |

## 🗂️ Project Structure

```
src/main/java/com/example/demo
├── api          # REST controllers
├── service      # Business logic
├── repository   # Database access (JDBC)
├── entity       # Models and DTOs
├── config       # Security configuration
└── aspect       # Logging (AOP)
```

## 🕑 Version History

| Version | Summary |
|---------|---------|
| **v1.0** | Product management only: view, add, edit, filter, discount and category. No login or security. |
| **v2.0** | Full store backend: users and roles, cart, wishlist, orders, invoices, sales report, Spring Security and file logging. Endpoints reorganised by feature (e.g. `/api/products/view`). |

## 📚 What I Learned

- Spring JDBC Template best practices
- Enum handling in persistence layers
- Stream API for business logic
- Role-based security with Spring Security
- Cross-cutting concerns (logging) with Spring AOP
- Clean separation of concerns (API, service, repository)