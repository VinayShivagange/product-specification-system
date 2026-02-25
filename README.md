# Product Specification System

A Spring Boot REST API for managing products with specifications. Supports products with up to 200 key-value pair specifications.

## Features

- **Add Product API**: Create products with name, description, keywords, and specifications
- **Specifications**: Key-value pairs (e.g., "Android" -> "16", "Screen Size" -> "5.5 inch")
- **Search Functionality**: Search by keywords, name, or specification values
- **Validation**: Maximum 200 specifications per product
- **PostgreSQL Database**: Uses JPA/Hibernate ORM

## Prerequisites

- Java 17+
- Maven 3.6+
- PostgreSQL 12+

## Setup

### 1. Database Setup

```sql
CREATE DATABASE product_db;
```

### 2. Configuration

Update `application.yml` with your PostgreSQL credentials:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/product_db
    username: your_username
    password: your_password
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

## API Endpoints

### Add Product

```http
POST /api/products
Content-Type: application/json

{
  "name": "Pixel 8",
  "description": "Google Pixel 8 smartphone with advanced features",
  "keywords": "pixel, google, android, smartphone, mobile",
  "specifications": [
    {
      "key": "Android",
      "value": "16"
    },
    {
      "key": "Screen Size",
      "value": "5.5 inch"
    },
    {
      "key": "CPU",
      "value": "Tensor G3"
    },
    {
      "key": "RAM",
      "value": "8 GB"
    },
    {
      "key": "Storage",
      "value": "128 GB"
    },
    {
      "key": "Camera",
      "value": "50 MP"
    }
  ]
}
```

**Response:**
```json
{
  "id": 1,
  "name": "Pixel 8",
  "description": "Google Pixel 8 smartphone with advanced features",
  "keywords": "pixel, google, android, smartphone, mobile",
  "specificationCount": 6,
  "specifications": [
    {
      "id": 1,
      "key": "Android",
      "value": "16"
    },
    {
      "id": 2,
      "key": "Screen Size",
      "value": "5.5 inch"
    },
    {
      "id": 3,
      "key": "CPU",
      "value": "Tensor G3"
    },
    {
      "id": 4,
      "key": "RAM",
      "value": "8 GB"
    },
    {
      "id": 5,
      "key": "Storage",
      "value": "128 GB"
    },
    {
      "id": 6,
      "key": "Camera",
      "value": "50 MP"
    }
  ]
}
```

### Get Product

```http
GET /api/products/{productId}
```

### Get All Products

```http
GET /api/products
```

### Search Products

```http
GET /api/products/search?q=android
```

Searches in:
- Product keywords
- Product name
- Specification keys
- Specification values

## Database Schema

### Products Table
- `id` (PK, BIGSERIAL)
- `name` (VARCHAR(255), NOT NULL)
- `description` (TEXT, NOT NULL)
- `keywords` (TEXT, NOT NULL) - Comma-separated keywords
- Indexes: `name`, `keywords`

### Specifications Table
- `id` (PK, BIGSERIAL)
- `product_id` (FK, BIGINT, NOT NULL)
- `spec_key` (VARCHAR(255), NOT NULL) - e.g., "Android", "Screen Size"
- `spec_value` (TEXT, NOT NULL) - e.g., "16", "5.5 inch"
- Unique constraint: `(product_id, spec_key)` - No duplicate keys per product
- Indexes: `product_id`, `spec_key`

## Business Rules

1. **Maximum Specifications**: Each product can have up to 200 specifications
2. **Unique Keys**: A product cannot have duplicate specification keys
3. **Required Fields**: Name, description, keywords, and at least one specification are required
4. **Search**: Case-insensitive search across keywords, name, and specifications

## Validation Rules

- Product name: Required, max 255 characters
- Description: Required
- Keywords: Required, max 1000 characters (comma-separated)
- Specifications: 1-200 specifications required
- Specification key: Required, max 255 characters, unique per product
- Specification value: Required, max 1000 characters

## Example Usage

### Example 1: Pixel 8

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Pixel 8",
    "description": "Google Pixel 8 smartphone",
    "keywords": "pixel, google, android, smartphone",
    "specifications": [
      {"key": "Android", "value": "16"},
      {"key": "Screen Size", "value": "5.5 inch"},
      {"key": "CPU", "value": "Tensor G3"},
      {"key": "RAM", "value": "8 GB"}
    ]
  }'
```

### Example 2: iPhone 15

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "iPhone 15",
    "description": "Apple iPhone 15 with A17 chip",
    "keywords": "iphone, apple, ios, smartphone",
    "specifications": [
      {"key": "iOS", "value": "17"},
      {"key": "Screen Size", "value": "6.1 inch"},
      {"key": "CPU", "value": "A17 Bionic"},
      {"key": "RAM", "value": "6 GB"},
      {"key": "Storage", "value": "128 GB"},
      {"key": "Camera", "value": "48 MP"}
    ]
  }'
```

### Search Example

```bash
# Search for products with "android" in keywords or specs
curl http://localhost:8080/api/products/search?q=android

# Search for products with "tensor" in specs
curl http://localhost:8080/api/products/search?q=tensor
```

## Error Handling

The API returns appropriate HTTP status codes:
- `200 OK`: Successful GET request
- `201 CREATED`: Successful POST request
- `400 BAD_REQUEST`: Validation errors or business rule violations
- `500 INTERNAL_SERVER_ERROR`: Server errors

### Example Error Response

```json
{
  "errors": {
    "name": "Product name is required",
    "specifications": "Product must have between 1 and 200 specifications"
  },
  "status": "BAD_REQUEST"
}
```

## Performance Considerations

1. **Indexes**: Added on frequently queried columns (name, keywords, spec_key)
2. **Lazy Loading**: Specifications loaded on-demand
3. **Batch Operations**: Use transactions for bulk operations
4. **Search Optimization**: Uses database indexes for search queries

## Future Enhancements

- Update product API
- Delete product API
- Pagination for product listing
- Advanced filtering (by specification key/value)
- Product categories
- Image support
- Bulk import/export
