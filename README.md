# 🍔 FoodFlow API

A robust, modern RESTful API for managing food delivery orders. Built with Java 21 and Spring Boot, following enterprise best practices, clean architecture, and standard security controls.

---

## 🚀 About the Project

**FoodFlow** serves as the core backend engine for a delivery ecosystem. It handles user management, product catalog maintenance, order processing, transactional integrity, and role-based access control (RBAC).

---

## 🛠️ Tech Stack & Tools

* **Core:** Java 21 | Spring Boot 3+
* **Security:** Spring Security (BCrypt password encoding)
* **Data Access:** Spring Data JPA | Hibernate
* **Database & Migrations:** PostgreSQL | Flyway
* **Validation:** Jakarta Bean Validation
* **Build Tool:** Gradle
* **Testing:** JUnit 5 | MockMvc
* **Utilities:** Lombok

---

## 📐 Architecture & Key Patterns

* **Layered Architecture:** Strict separation between `Controller`, `Service`, `Repository`, and `Model`.
* **DTO Pattern:** Decouples domain entities from HTTP request/response payloads.
* **Global Exception Handling:** Centralized handling returning standardized HTTP status codes (`400`, `401`, `404`, `422`, `500`).
* **Server-Side Order Calculation:** Order totals are calculated on the backend using validated database pricing to prevent client-side tampering.
* **Database Versioning:** Database schema changes are tracked and executed via Flyway migrations.

---

## 🔒 Access Control & Security (RBAC)

User privileges are managed via the `UserRole` enum:

* **`ROLE_CUSTOMER`**: Can register, browse active products, place orders, and view personal order history.
* **`ROLE_ADMIN`**: Elevated privileges to manage the product catalog, view all system users, and manage system resources.

---

## 📡 API Endpoints

### 🔐 Authentication (`/api/auth`)
* `POST /api/auth/login` — Authenticates user credentials (BCrypt check) and returns user profile data & role.

### 👥 Users (`/api/users`)
* `POST /api/users` — Registers a new user.
* `GET /api/users` — Lists all users (*ADMIN only*).
* `GET /api/users/{id}` — Retrieves user details by ID.
* `PUT /api/users/{id}` — Updates user information.
* `DELETE /api/users/{id}` — Deletes a user (*ADMIN only*).

### 🍕 Products (`/api/products`)
* `GET /api/products` — Lists all registered products.
* `GET /api/products/active` — Lists active products available for order.
* `GET /api/products/{id}` — Fetches product details by ID.
* `GET /api/products/category?category=...` — Filters products by category.
* `POST /api/products` — Creates a new product (*ADMIN only*).
* `PUT /api/products/{id}` — Updates product details (*ADMIN only*).
* `DELETE /api/products/{id}` — Removes a product (*ADMIN only*).

### 📦 Orders (`/api/orders`)
* `POST /api/orders` — Places a new order (validates user, items, stock, and calculates total).
* `GET /api/orders/{id}` — Retrieves order details.
* `GET /api/orders/user/{userId}` — Fetches order history for a specific user.
* `PATCH /api/orders/{id}/status` — Updates order progress status.
* `POST /api/orders/{id}/cancel` — Cancels an order.

---

## ⚙️ How to Run the Backend Locally

### Prerequisites
* Java 21 JDK installed
* PostgreSQL instance running locally

### Configuration
1. Clone the repository:
   ```bash
   git clone [https://github.com/your-username/foodflow-API.git](https://github.com/your-username/foodflow-API.git)
   cd foodflow

2. **Configure database credentials in**  `src/main/resources/application.properties`:
   spring.datasource.url=jdbc:postgresql://localhost:5432/foodflow

   spring.datasource.username=your_postgres_user

   spring.datasource.password=your_postgres_password  

4. **Run automated tests:**

   ./gradlew test

6. **Start the application:**

    ./gradlew bootRun
   
---

## 👨‍💻Author

Developed by **Pedro** 🚀
