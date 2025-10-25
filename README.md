# Order Processing System (Spring Boot)

## Overview
Simple Spring Boot backend for order processing using PostgreSQL.

## Requirements
- Java 25 SDK installed
- Maven
- PostgreSQL running with:
  - database: `orderdb`
  - username: `postgres`
  - password: `root`

## Run
1. Update DB credentials in `src/main/resources/application.properties` if needed.
2. Build and run:
   ```bash
   mvn clean package
   mvn spring-boot:run
   ```
3. API base: `http://localhost:8080/api/orders`

## Example curl
Create:
```bash
curl -X POST http://localhost:8080/api/orders \
 -H "Content-Type: application/json" \
 -d '{
   "items": [
     {"sku":"SKU-1", "name":"Item 1", "quantity":2, "price": 9.99}
   ]
 }'
```

List:
```bash
curl http://localhost:8080/api/orders
```

Cancel:
```bash
curl -X POST http://localhost:8080/api/orders/{id}/cancel
```
# order-processing
