# ShopSphere — Full-Stack E-commerce Platform

A portfolio e-commerce application with a React storefront and Spring Boot REST API. Includes product browsing, search, category filters, cart management, checkout order creation, and an order history endpoint.

## Features
- Product catalogue with search and category filtering
- Product detail view and stock display
- Shopping cart with quantity controls and subtotal
- Checkout form and order creation
- Order history lookup by email
- Seeded sample products on startup
- H2 persistent database
- Docker Compose development setup

## Stack
React, Vite, Java 17, Spring Boot 3, Spring Data JPA, H2, REST API, Docker.

## Run locally
Backend:
```bash
cd backend
mvn spring-boot:run
```
API: http://localhost:8082/api

Frontend:
```bash
cd frontend
npm install
npm run dev
```
Storefront: http://localhost:5174

Docker:
```bash
docker compose up --build
```
Storefront: http://localhost:5174

## API
| Method | Endpoint | Description |
|---|---|---|
| GET | /api/products | Browse products; optional `q`, `category` |
| GET | /api/products/{id} | Product details |
| POST | /api/orders | Create order |
| GET | /api/orders?email=... | Find orders for an email |

Example order:
```json
{
  "customerName": "Sample Customer",
  "email": "customer@example.com",
  "address": "12 Example Street",
  "items": [{"productId": 1, "quantity": 2}]
}
```

## Scope and limitations
This is a learning/portfolio demo. Checkout creates an order but does not process real payments, calculate shipping/tax, or send email. It has no customer accounts, admin dashboard, payment gateway, or production-grade security. Do not use it to accept real orders or payment details.
