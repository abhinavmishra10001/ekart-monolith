# eKart Monolith

## Objective
This is a monolithic Spring Boot application for an e-commerce platform called eKart. It manages products, users, orders, and payments using Spring Web, Spring Data JPA, MySQL, Lombok, and OpenAPI for API documentation. The goal is to provide a complete backend for an online shopping system.

## Endpoints List
- **GET /api/products**: Retrieve a list of all products.
- **GET /api/products/{id}**: Get details of a specific product by ID.
- **POST /api/products**: Add a new product (requires admin authentication).
- **PUT /api/products/{id}**: Update an existing product.
- **DELETE /api/products/{id}**: Delete a product.
- **POST /api/users/register**: Register a new user.
- **POST /api/users/login**: Authenticate and login a user.
- **GET /api/orders**: List orders for the authenticated user.
- **POST /api/orders**: Create a new order.
- **GET /api/orders/{id}**: Get details of a specific order.

(These are initial endpoints; more can be added as the project evolves.)

## Setup Instructions
- Clone the repository (if remote).
- Configure MySQL database in `application.properties`.
- Run the application using Maven: `mvn spring-boot:run`.
- Access API docs at `/swagger-ui.html`.
