# Textile E-Commerce Platform

A modern e-commerce platform built with **Java Spring Boot**, **React TypeScript**, and **PostgreSQL**.

## 🎯 Features

- Product catalog with search and filtering
- Shopping cart & order management
- Order workflow (pending → confirmed → shipped → delivered)
- RESTful API with clean architecture
- TDD with 80%+ test coverage
- DDD principles
- Docker containerization

## 🛠️ Tech Stack

**Backend:**
- Java 17
- Spring Boot 3.1
- JPA/Hibernate
- PostgreSQL
- JUnit 5, Mockito

**Frontend:**
- React 18
- TypeScript
- Axios
- React Router

## 🚀 Getting Started

### Prerequisites
- Docker & Docker Compose
- Java 17+ (if running without Docker)
- Node 18+ (if running without Docker)

### Run with Docker

```bash
docker-compose up --build
```

- Frontend: http://localhost:3000
- Backend: http://localhost:8080
- Database: localhost:5432

## 📚 API Endpoints

### Products
- `GET /api/products` - Get all active products
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/search?q=query` - Search products
- `GET /api/products/category/{category}` - Get by category
- `POST /api/products` - Create product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Soft delete product

### Orders
- `POST /api/orders` - Create order
- `GET /api/orders/{id}` - Get order
- `GET /api/orders/number/{orderNumber}` - Get by order number
- `GET /api/orders/customer/{email}` - Get customer orders
- `PUT /api/orders/{id}/confirm` - Confirm order
- `PUT /api/orders/{id}/ship` - Ship order
- `PUT /api/orders/{id}/deliver` - Deliver order

## 🧪 Running Tests

```bash
cd backend
mvn test
```

Test coverage: **80%+**

## 📝 DDD & Craft

- **Domain-Driven Design**: Clear domain modeling with Aggregates and Value Objects
- **Test-Driven Development**: Tests first, implementation second
- **SOLID Principles**: Clean, maintainable code
- **Clean Architecture**: Separation of concerns

## 📄 License

MIT