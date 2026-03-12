# LatronStore Backend 🛒

A complete **E-Commerce REST API** built with **Java & Spring Boot**. This backend powers an online shopping platform with user authentication, product management, shopping cart, order processing, and payment simulation.

---

## 🚀 Tech Stack

| Technology       | Purpose                        |
|------------------|--------------------------------|
| Java 17+         | Core language                  |
| Spring Boot 3.3  | Application framework          |
| Spring Security  | JWT-based authentication       |
| Spring Data JPA  | Database ORM                   |
| H2 Database      | In-memory database (dev)       |
| Swagger/OpenAPI  | API documentation              |
| Maven            | Build & dependency management  |

---

## 📦 Features

- **User Authentication** – Register, login, JWT token-based security with BCrypt password hashing
- **Role-Based Access** – `ADMIN` and `USER` roles with protected endpoints
- **Product Management** – CRUD operations with category support, search & pagination
- **Category Management** – Organize products by category
- **Shopping Cart** – Add, update, remove items from cart
- **Order Processing** – Place orders from cart items with automatic total calculation
- **Payment Simulation** – Simulated payment processing on order placement
- **API Documentation** – Interactive Swagger UI with JWT support

---

## 🛠️ Prerequisites

Before running the app, make sure you have:

- **Java 17** or higher installed → [Download](https://adoptium.net/)
- **Maven** (included via Maven Wrapper, no separate install needed)
- **Git** (to clone the repo)

> **Note:** No external database setup is needed! The app uses an in-memory H2 database that starts automatically.

---

## ▶️ How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/LatronStoreBackend.git
cd LatronStoreBackend
```

### 2. Run the Application

**On Windows:**
```bash
.\mvnw spring-boot:run
```

**On macOS / Linux:**
```bash
./mvnw spring-boot:run
```

### 3. Access the App

| Resource            | URL                                          |
|---------------------|----------------------------------------------|
| **API Base**        | `http://localhost:8081`                       |
| **Swagger UI**      | `http://localhost:8081/swagger-ui/index.html` |
| **H2 Console**      | `http://localhost:8081/h2-console`            |
| **API Docs (JSON)** | `http://localhost:8081/v3/api-docs`           |

#### H2 Console Login Details:
- **JDBC URL:** `jdbc:h2:mem:latron_store`
- **Username:** `sa`
- **Password:** *(leave empty)*

---

## 🔑 API Endpoints

### Authentication
| Method | Endpoint              | Access | Description           |
|--------|-----------------------|--------|-----------------------|
| POST   | `/api/auth/register`  | Public | Register a new user   |
| POST   | `/api/auth/login`     | Public | Login & get JWT token |

### Products
| Method | Endpoint                           | Access | Description               |
|--------|------------------------------------|--------|---------------------------|
| GET    | `/api/products`                    | Public | List all products (paged) |
| GET    | `/api/products/{id}`               | Public | Get product by ID         |
| GET    | `/api/products/search?name=`       | Public | Search products by name   |
| GET    | `/api/products/category/{catId}`   | Public | Products by category      |
| POST   | `/api/products`                    | Admin  | Add a new product         |
| PUT    | `/api/products/{id}`               | Admin  | Update a product          |
| DELETE | `/api/products/{id}`               | Admin  | Delete a product          |

### Categories
| Method | Endpoint               | Access | Description            |
|--------|------------------------|--------|------------------------|
| GET    | `/api/categories`      | Public | List all categories    |
| POST   | `/api/categories`      | Admin  | Create a category      |
| PUT    | `/api/categories/{id}` | Admin  | Update a category      |
| DELETE | `/api/categories/{id}` | Admin  | Delete a category      |

### Shopping Cart
| Method | Endpoint           | Access        | Description              |
|--------|--------------------|---------------|--------------------------|
| GET    | `/api/cart`        | Authenticated | View cart items           |
| POST   | `/api/cart/add`    | Authenticated | Add item to cart          |
| PUT    | `/api/cart/update` | Authenticated | Update item quantity      |
| DELETE | `/api/cart/{id}`   | Authenticated | Remove item from cart     |

### Orders
| Method | Endpoint                          | Access        | Description          |
|--------|-----------------------------------|---------------|----------------------|
| POST   | `/api/orders`                     | Authenticated | Place an order       |
| PUT    | `/api/orders/{orderId}/status`    | Admin         | Update order status  |

---

## 📝 Quick Start Guide

### Step 1: Register an Admin User

```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","email":"admin@latron.com","password":"password123","role":"admin"}'
```

### Step 2: Login to Get JWT Token

```bash
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"password123"}'
```

Copy the `token` value from the response.

### Step 3: Create a Category (requires Admin JWT)

```bash
curl -X POST http://localhost:8081/api/categories \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{"name":"Electronics","description":"Gadgets and devices"}'
```

### Step 4: Add a Product

```bash
curl -X POST http://localhost:8081/api/products \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{"name":"Latron X1","description":"Flagship smartphone","price":999.00,"stockQuantity":50,"category":{"id":1}}'
```

### Step 5: Browse Products (no auth required)

```bash
curl http://localhost:8081/api/products
```

---

## 🧪 Testing with Swagger UI

1. Open `http://localhost:8081/swagger-ui/index.html`
2. Use the **POST /api/auth/login** endpoint to get a JWT token
3. Click the **Authorize** button (🔒) at the top right
4. Paste your token in the value field and click **Authorize**
5. Now you can test all protected endpoints directly from the UI

---

## 📁 Project Structure

```
src/main/java/com/latron/store/
├── config/
│   └── SwaggerConfig.java          # OpenAPI/Swagger configuration
├── controller/
│   ├── AuthController.java          # Login & registration endpoints
│   ├── CartController.java          # Shopping cart endpoints
│   ├── CategoryController.java      # Category CRUD endpoints
│   ├── OrderController.java         # Order management endpoints
│   └── ProductController.java       # Product CRUD endpoints
├── dto/
│   ├── LoginRequest.java            # Login request body
│   ├── LoginResponse.java           # JWT token response
│   └── RegisterRequest.java         # Registration request body
├── model/
│   ├── CartItem.java                # Cart item entity
│   ├── Category.java                # Category entity
│   ├── Order.java                   # Order entity
│   ├── OrderItem.java               # Order line item entity
│   ├── Payment.java                 # Payment entity
│   ├── Product.java                 # Product entity
│   └── User.java                    # User entity
├── repository/
│   ├── CartItemRepository.java
│   ├── CategoryRepository.java
│   ├── OrderRepository.java
│   ├── PaymentRepository.java
│   ├── ProductRepository.java
│   └── UserRepository.java
├── security/
│   ├── JwtFilter.java               # JWT authentication filter
│   ├── JwtUtil.java                 # JWT token utilities
│   ├── SecurityConfig.java          # Spring Security configuration
│   ├── UserDetailsImpl.java         # UserDetails implementation
│   └── UserDetailsServiceImpl.java  # User loading service
├── service/
│   ├── CartService.java             # Cart business logic
│   ├── CategoryService.java         # Category business logic
│   ├── OrderService.java            # Order & payment logic
│   └── ProductService.java          # Product business logic
└── LatronStoreBackendApplication.java  # Main entry point
```

---

## ⚙️ Configuration

Key settings in `src/main/resources/application.properties`:

| Property                    | Value                         | Description              |
|-----------------------------|-------------------------------|--------------------------|
| `server.port`               | `8081`                        | Server port              |
| `spring.datasource.url`     | `jdbc:h2:mem:latron_store`    | H2 in-memory database    |
| `spring.h2.console.enabled` | `true`                        | Enable H2 web console    |
| `jwt.expiration`            | `86400000` (24 hours)         | JWT token validity       |

---

## 📌 Notes

- The app uses an **in-memory H2 database** — all data resets when the app restarts.
- To switch to **MySQL/PostgreSQL**, update `application.properties` with your DB connection details and add the appropriate driver dependency to `pom.xml`.
- Default server port is **8081**. Change it in `application.properties` if needed.

---

## 📄 License

This project is for educational purposes.

---

**Built with ❤️ using Spring Boot**
