# Product Catalog API
Support Java Developer - Technical Assessment Task for Cloudfide
REST API for product catalog management built with Spring Boot and Liquibase.

## Tech Stack

- Java 21
- Spring Boot 3.x
- Liquibase
- H2 (in-memory database)
- Maven

## How to Run

### Prerequisites
- Java 21+
- Maven

### Start the application
```bash
mvn spring-boot:run
```

Application starts on `http://localhost:8080`

## API Documentation (Swagger)

After starting the app, open in browser:
```
http://localhost:8080/swagger-ui/index.html
```

## Database Console (H2)
```
http://localhost:8080/h2-console
```
- JDBC URL: `jdbc:h2:mem:catalogdb`
- Username: `admin`
- Password: (empty)

## API Endpoints

### Producers
| Method | URL | Description |
|--------|-----|-------------|
| GET | `/api/producers` | Get all producers |
| POST | `/api/producers` | Create producer |

### Products
| Method | URL | Description |
|--------|-----|-------------|
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by id |
| POST | `/api/products` | Create product |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

## Example Requests

### Create producer
```bash
curl -X POST http://localhost:8080/api/producers \
  -H "Content-Type: application/json" \
  -d '{"name": "Apple", "description": "Tech company"}'
```

### Create product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "iPhone 15",
    "description": "Smartphone",
    "price": 3999.99,
    "producerId": 2,
    "attributes": {
      "color": "black",
      "weight": "150g",
      "storage": "256GB"
    }
  }'
```

### Update product
```bash
curl -X PUT http://localhost:8080/api/products/2 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "iPhone 15 Pro",
    "description": "Pro Smartphone",
    "price": 5999.99,
    "producerId": 2,
    "attributes": {
      "color": "titanium",
      "storage": "512GB"
    }
  }'
```

### Delete product
```bash
curl -X DELETE http://localhost:8080/api/products/2
```

## Database Schema
```
producers
- id (PK)
- name
- description

products
- id (PK)
- name
- description
- price
- producer_id (FK - producers)

product_attributes
- id (PK)
- product_id (FK - products)
- attribute_key
- attribute_value
```