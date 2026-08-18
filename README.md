# Order Management System

A Spring Boot REST API for managing users and orders.

## Features

- Create users
- Get all users
- Find users by email
- Prevent duplicate emails
- Create orders
- Get all orders
- Find orders by order number
- Update order status
- Delete orders
- Request validation
- Global exception handling
- MySQL database integration
- Unit testing with JUnit 5 and Mockito
- Spring Boot Actuator health monitoring

## Technologies Used

- Java 17
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Data JPA
- Hibernate
- MySQL
- Jakarta Validation
- Maven
- JUnit 5
- Mockito
- Spring Boot Actuator

## Project Structure

```text
src
|-- main
|   |-- java
|   |   `-- order_management_system
|   |       |-- controller
|   |       |   |-- HomeController.java
|   |       |   |-- OrderController.java
|   |       |   `-- UserController.java
|   |       |-- dto
|   |       |   |-- CreateOrderRequest.java
|   |       |   |-- CreateUserRequest.java
|   |       |   |-- OrderResponse.java
|   |       |   |-- UpdateOrderStatusRequest.java
|   |       |   `-- UserResponse.java
|   |       |-- entity
|   |       |   |-- Order.java
|   |       |   `-- User.java
|   |       |-- exception
|   |       |   |-- DuplicateEmailException.java
|   |       |   |-- DuplicateOrderException.java
|   |       |   |-- GlobalExceptionHandler.java
|   |       |   |-- OrderNotFoundException.java
|   |       |   `-- UserNotFoundException.java
|   |       |-- repository
|   |       |   |-- OrderRepository.java
|   |       |   `-- UserRepository.java
|   |       |-- service
|   |       |   |-- OrderService.java
|   |       |   `-- UserService.java
|   |       `-- OrderManagementSystemApplication.java
|   `-- resources
|       `-- application.properties
`-- test
    `-- java
        `-- order_management_system
            `-- service
                |-- OrderServiceTest.java
                `-- UserServiceTest.java
```

## Database Configuration

The application uses MySQL as the database.

Database name:

```text
order_management_db
```

Example configuration in `src/main/resources/application.properties`:

```properties
spring.application.name=order-management-system

spring.datasource.url=jdbc:mysql://localhost:3306/order_management_db?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false

server.port=8080
```

> Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password before running the application.

## Build and Run

### Prerequisites

Make sure the following are installed:

- Java 17
- Maven
- MySQL 8

### Build the Project

From the project root, run:

```bash
mvn clean package
```

A successful build should produce:

```text
BUILD SUCCESS
```

The executable JAR will be generated at:

```text
target/order-management-system-0.0.1-SNAPSHOT.jar
```

### Run the Application

Run:

```bash
java -jar target/order-management-system-0.0.1-SNAPSHOT.jar
```

The application starts on port `8080`.

### Health Check

Use:

```http
GET /actuator/health
```

A healthy application returns a status of:

```json
{
  "status": "UP"
}
```

## API Endpoints

Base URL:

```text
http://localhost:8080
```

### User APIs

#### Create User

```http
POST /users
```

Example request:

```json
{
  "username": "newuser",
  "email": "newuser@example.com",
  "password": "password123"
}
```

Successful response:

```text
201 Created
```

Example response:

```json
{
  "id": 3,
  "username": "newuser",
  "email": "newuser@example.com"
}
```

#### Get All Users

```http
GET /users
```

Successful response:

```text
200 OK
```

#### Get User by Email

```http
GET /users/email/{email}
```

Example:

```http
GET /users/email/akanksha@example.com
```

Successful response:

```text
200 OK
```

If the user does not exist:

```text
404 Not Found
```

### Order APIs

#### Create Order

```http
POST /orders
```

Example request:

```json
{
  "orderNumber": "ORD-1001",
  "productName": "Laptop",
  "quantity": 1,
  "price": 75000,
  "status": "PENDING",
  "userId": 1
}
```

Successful response:

```text
201 Created
```

Example response:

```json
{
  "id": 1,
  "orderNumber": "ORD-1001",
  "productName": "Laptop",
  "quantity": 1,
  "price": 75000.00,
  "status": "PENDING",
  "userId": 1
}
```

#### Get All Orders

```http
GET /orders
```

Successful response:

```text
200 OK
```

#### Get Order by Order Number

```http
GET /orders/number/{orderNumber}
```

Example:

```http
GET /orders/number/ORD-1001
```

Successful response:

```text
200 OK
```

If the order does not exist:

```text
404 Not Found
```

#### Update Order Status

```http
PUT /orders/number/{orderNumber}/status
```

Example request:

```json
{
  "status": "CONFIRMED"
}
```

Successful response:

```text
200 OK
```

#### Delete Order

```http
DELETE /orders/{id}
```

Example:

```http
DELETE /orders/1
```

Successful response:

```text
204 No Content
```

## Validation

The application validates incoming requests.

User validation includes:

- Username is required.
- Email is required and must have a valid format.
- Password is required.
- Password must contain at least 6 characters.

Order validation includes:

- Order number is required.
- Product name is required.
- Quantity must be at least 1.
- Price must be greater than 0.
- Status is required.
- User ID is required.

## Error Handling

The application uses centralized exception handling through `GlobalExceptionHandler`.

Common HTTP responses include:

| Status | Meaning |
| --- | --- |
| `200 OK` | Request completed successfully |
| `201 Created` | Resource created successfully |
| `204 No Content` | Resource deleted successfully |
| `400 Bad Request` | Request validation failed |
| `404 Not Found` | Requested resource was not found |
| `409 Conflict` | Duplicate resource detected |

Example duplicate email response:

```json
{
  "error": "Email already exists"
}
```

Example duplicate order response:

```json
{
  "error": "Order number already exists"
}
```

Example invalid quantity response:

```json
{
  "error": "Quantity must be at least 1"
}
```

Example invalid price response:

```json
{
  "error": "Price must be greater than 0"
}
```

Example missing user response:

```json
{
  "error": "User not found with ID: 9999"
}
```

## Testing

Unit tests are implemented using JUnit 5 and Mockito.

Test classes:

```text
src/test/java/order_management_system/service/UserServiceTest.java
src/test/java/order_management_system/service/OrderServiceTest.java
```

Run all tests with:

```bash
mvn test
```

Current test result:

```text
Tests run: 14
Failures: 0
Errors: 0
Skipped: 0
BUILD SUCCESS
```

## Packaging

Create the executable Spring Boot JAR with:

```bash
mvn clean package
```

Generated artifact:

```text
target/order-management-system-0.0.1-SNAPSHOT.jar
```

Run the packaged application with:

```bash
java -jar target/order-management-system-0.0.1-SNAPSHOT.jar
```