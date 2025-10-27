# Production Support Dashboard Backend

A Spring Boot 3.4.x application providing a JWT-secured backend API for managing production incidents. Features include:

- Incident lifecycle management with status workflows
- Audit trails with UTC timestamps for creation and updates
- REST API endpoints secured via JWT authentication
- PostgreSQL persistence with JPA/Hibernate
- Prometheus metrics and actuator integration
- Designed for scalability, security, and real-time production support use cases

This project demonstrates advanced Spring Security with JWT, clean architecture practices, and test-driven development focusing on production support workflows.

## Getting Started

### Prerequisites
- Java 17
- Maven 3.8+
- PostgreSQL database configured with appropriate user and schema
- Postman or equivalent HTTP client for API testing

### Running the Application

Update `src/main/resources/application.properties` with your database connection details and JWT secret (if applicable).

Build and run:

mvn clean spring-boot:run


### Testing

Unit and integration tests cover service logic and REST endpoints. Run tests with:

mvn test
### API Endpoints

- `/api/auth/login` - Obtain JWT token (POST username/password)
- `/api/incidents` - CRUD operations on incidents (secured with JWT)

## Contact

For questions or suggestions, reach out or submit an issue.