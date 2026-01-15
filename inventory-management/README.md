# Smart Inventory Tracking System

A real-time inventory management API built with Spring Boot, designed to handle concurrent stock updates using Optimistic Locking.

## 🚀 Key Features (Implemented So Far)
* **Optimistic Locking:** Prevents race conditions when multiple users try to buy the last item simultaneously.
* **Data Seeding:** Automatically populates the database with dummy products on startup.
* **REST API:** Endpoints to view products and update stock.
* **Architecture:** Follows a clean Controller-Service-Repository pattern.

## 🛠 Tech Stack
* **Java 21**
* **Spring Boot 3.x** (Web, Data JPA)
* **PostgreSQL** (Database)
* **Lombok** (Boilerplate reduction)

## 🔌 API Endpoints

### 1. Get All Products
* **URL:** `GET /api/products`
* **Description:** Returns a list of all available inventory items.

### 2. Buy Product
* **URL:** `POST /api/products/{id}/buy?amount=1`
* **Description:** Reduces the stock of a specific product.
* **Safety:** Uses optimistic locking to ensure data integrity.

## ⚙️ How to Run
1.  Ensure PostgreSQL is running and you have a database named `inventory_db`.
2.  Update `application.properties` with your database credentials.
3.  Run `InventoryManagementApplication.java`.