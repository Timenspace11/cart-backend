# cart-backend


# Shopping Cart Backend

## Overview
This is a **microservices-based backend** for a shopping cart application, built with Spring Boot. It consists of three independent services that communicate via REST APIs, enabling scalable e-commerce functionality. The project follows a modular architecture for easy maintenance and deployment.

## Architecture
- **Microservices Design**: Each service runs independently with its own database and API endpoints.
- **Service Discovery**: Services can be registered with Eureka (optional, for production scaling).
- **API Gateway**: Use Spring Cloud Gateway for routing (not implemented yet).
- **Database**: Each service uses its own database (e.g., MySQL/PostgreSQL) for data isolation.

## Services

### 1. User Service (`user-service/`)
- **Purpose**: Manages user accounts, authentication, profiles, addresses, and phone numbers.
- **Port**: 8081
- **Key Features**:
  - User registration and login.
  - Profile management with addresses and contacts.
  - JWT-based authentication (if implemented).
- **Entities**: User, Address, PhoneNumber.
- **APIs**: See `api-documentation/user-service-apis.md` for endpoints.

### 2. Product Service (`product-service/`)
- **Purpose**: Handles product catalog, categories, and inventory.
- **Port**: 8080
- **Key Features**:
  - Product CRUD operations.
  - Category management.
  - Search and filtering (basic implementation).
- **Entities**: Product, Category.
- **APIs**: See `api-documentation/product-service-apis.md` for endpoints.

### 3. Order-Cart Service (`order-cart-service/`)
- **Purpose**: Manages shopping carts, orders, and checkout processes.
- **Port**: 8082
- **Key Features**:
  - Cart management (add/remove items).
  - Order placement and history.
  - Integration with User and Product services.
- **Entities**: Cart, CartItem, Order, OrderItem.
- **APIs**: See `api-documentation/order-cart-service-apis.md` for endpoints.

## Tech Stack
- **Language**: Java 21
- **Framework**: Spring Boot 3.x
- **ORM**: JPA/Hibernate
- **Build Tool**: Maven
- **Database**: H2 (for development) or MySQL/PostgreSQL (for production)
- **Documentation**: SpringDoc OpenAPI (for Swagger UI, if added)
- **Testing**: JUnit, Mockito
- **Version Control**: Git

## Prerequisites
- **Java**: JDK 21 or later
- **Maven**: 3.8+
- **Git**: Latest version
- **Database**: MySQL/PostgreSQL (configure in `application.yml`)
- **IDE**: IntelliJ IDEA, Eclipse, or VS Code with Java extensions

## Setup and Installation

### 1. Clone the Repository
```
git clone https://github.com/Timenspace11/cart-backend.git
cd shopping-cart-backend
```

### 2. Configure Databases
- Each service has its own `application.yml` or `application.properties`.
- Update database URLs, usernames, and passwords.
- Example for User Service (`user-service/user-service/src/main/resources/application.yml`):
  ```yaml
  spring:
    datasource:
      url: jdbc:mysql://localhost:3306/user_db
      username: your_username
      password: your_password
    jpa:
      hibernate:
        ddl-auto: update
  ```

### 3. Build and Run Each Service
For each service (run in separate terminals):

1. Navigate to the service folder:
   ```
   cd user-service/user-service  # or product-service/product-service, order-cart-service/order-cart-service
   ```

2. Build the project:
   ```
   mvn clean install
   ```

3. Run the application:
   ```
   mvn spring-boot:run
   ```
   - Or use the Maven wrapper: `.\mvnw.cmd spring-boot:run`

4. Verify: Check the console for "Started [ServiceName]Application" and access `http://localhost:[port]/actuator/health` for health checks.

### 4. Access APIs
- Use Postman or curl to test endpoints.
- Import collections from `api-documentation/` folder.
- Example: `GET http://localhost:8081/users/all` (User Service).

## API Documentation
- Detailed endpoint lists are in the `api-documentation/` folder.
- Each service's APIs are documented with methods, URLs, parameters, and responses.
- For interactive docs, add SpringDoc OpenAPI dependency and access `/swagger-ui.html`.

## Configuration
- **Ports**: Configured in `application.yml` (default: 8080, 8081, 8082).
- **Profiles**: Use `application-dev.yml`, `application-prod.yml` for environments.
- **Environment Variables**: Set DB credentials via env vars for security.

## Testing
- Unit tests: Run `mvn test` in each service.
- Integration tests: Use TestContainers for DB testing.
- API tests: Use Postman collections from `api-documentation/`.

## Deployment
- **Docker**: Add Dockerfiles for containerization.
- **Kubernetes**: Use Helm charts for orchestration.
- **CI/CD**: Integrate with GitHub Actions for automated builds.

## Contributing
1. Fork the repo.
2. Create a feature branch: `git checkout -b feature/your-feature`.
3. Commit changes: `git commit -m "Add your feature"`.
4. Push and create a PR.

## License
This project is licensed under the MIT License. See `LICENSE` for details.

## Contact
- **Maintainer**: Timenspace11
- **Issues**: Open on GitHub.
- **Email**: 

---
**Note**: This is a development setup. For production, we will add security (OAuth2, API Gateway), monitoring (Actuator, Prometheus), and logging (ELK stack). Services are designed to be stateless and scalable.
