# Place Order API (Spring Boot)

Implements the interview task requirements:

- Product CRUD API (with paging)
- Add product to order cart
- Show cart and place (save) order
- REST best practices + validation + consistent errors
- OpenAPI/Swagger UI

(Requirements in task PDF: CRUD w/ paging + cart + placing order)

## Tech

- Java 17, Spring Boot 3
- Spring Web, Spring Data JPA
- Postgresql
- Lombok (optional)
- springdoc-openapi (Swagger UI)

## Database (PostgreSQL - Local Setup)

This application uses a local PostgreSQL database.

### 1. Create Database

Login to PostgreSQL and create a database:

```sql
CREATE DATABASE placeorder;
```

Make sure your PostgreSQL server is running on:

```
localhost:5432
```

## Run

```bash
mvn spring-boot:run
```

### Swagger UI

- http://localhost:8080/swagger-ui.html

## API quick start (curl)

### List products (paged)

```bash
curl "http://localhost:8080/api/v1/products?page=0&size=10&sort=name,asc"
```

### Create product

```bash
curl -X POST "http://localhost:8080/api/v1/products"   -H "Content-Type: application/json"   -d '{"name":"Keyboard","type":"Accessory","price":250000}'
```

### Create cart

```bash
curl -X POST "http://localhost:8080/api/v1/carts"   -H "Content-Type: application/json"   -d '{"customerName":"TomJerry","address":"Jl. Tali 7 No.9, Jakarta Barat"}'
```

### Add item to cart

```bash
curl -X POST "http://localhost:8080/api/v1/carts/1/items"   -H "Content-Type: application/json"   -d '{"productId":1,"quantity":2}'
```

### View cart

```bash
curl "http://localhost:8080/api/v1/carts/1"
```

### Checkout

```bash
curl -X POST "http://localhost:8080/api/v1/carts/1/checkout"
```

## Notes

- When adding same product to a cart, quantity is merged (unique constraint on cart_id + product_id).
- Price is snapshotted into cart items and order items so historic totals stay stable even if product price changes.
