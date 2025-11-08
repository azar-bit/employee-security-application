# employee-security-application
springboot-employee-management
>>>>>>> 72c4dc7ed3a77b9927e2c78ef8d02c3554fec01e
=======
# Employee Application

A Spring Boot-based employee management application with JWT authentication and role-based access control.

## Features

- User authentication with JWT tokens
- Role-based security (ADMIN, USER)
- CRUD operations for employees
- H2 in-memory database for development
- MySQL support for production
- RESTful API endpoints
- Docker support

## Technologies Used

- **Backend**: Spring Boot 3.5.7
- **Security**: Spring Security, JWT (JJWT 0.12.3)
- **Database**: JPA/Hibernate, MySQL Connector
- **Build Tool**: Maven
- **Java Version**: 17
- **Containerization**: Docker

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL (for production) or H2 (for development)
- Docker (optional, for containerized deployment)

## Setup and Installation

### Local Development

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd employee_application
   ```

2. **Configure Database**:
   - For development (H2): No additional setup required.
   - For production (MySQL): Update `src/main/resources/application.properties` with your MySQL credentials:
     ```properties
     spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
     spring.datasource.username=your_username
     spring.datasource.password=your_password
     spring.jpa.hibernate.ddl-auto=update
     ```

3. **Build and Run**:
   ```bash
   ./mvnw clean install
   ./mvnw spring-boot:run
   ```

   The application will start on `http://localhost:8080` (or `http://localhost:9091` if configured).

### Docker Deployment

1. **Build the Docker image**:
   ```bash
   docker build -t employee-app .
   ```

2. **Run the container**:
   ```bash
   docker run -p 8080:8080 employee-app
   ```

   For MySQL, link a MySQL container or use Docker Compose.

## API Endpoints

### Authentication
- `POST /auth/login` - Login with username and password, returns JWT token
  - Body: `{"username": "admin", "password": "password"}`
  - Response: `{"token": "jwt_token_here"}`

### Employees (Requires Authentication)
- `GET /api/employees` - Get all employees (USER role)
- `GET /api/employees/{id}` - Get employee by ID (USER role)
- `POST /api/employees` - Create new employee (ADMIN role)
- `PUT /api/employees/{id}` - Update employee (ADMIN role)
- `DELETE /api/employees/{id}` - Delete employee (ADMIN role)

### Public Endpoints
- `GET /api/employees/public/health` - Health check endpoint

## Default Users

The application comes with pre-configured users in `src/main/resources/data.sql`:

- **Admin**: username: `admin`, password: `password`, role: `ADMIN`
- **User**: username: `user`, password: `password`, role: `USER`

**Note**: Passwords are hashed using BCrypt. The plain text "password" is provided for testing.

## Testing the API

### Using cURL

1. **Login to get JWT token**:
   ```bash
   curl -X POST http://localhost:8080/auth/login \
        -H "Content-Type: application/json" \
        -d '{"username":"admin","password":"password"}'
   ```

2. **Use the token for authenticated requests**:
   ```bash
   curl -X GET http://localhost:8080/api/employees \
        -H "Authorization: Bearer YOUR_JWT_TOKEN"
   ```

### Using PowerShell

1. **Login**:
   ```powershell
   $body = '{"username":"admin","password":"password"}'
   $response = Invoke-WebRequest -Uri "http://localhost:8080/auth/login" -Method POST -Body $body -ContentType "application/json"
   $token = ($response.Content | ConvertFrom-Json).token
   ```

2. **Get employees**:
   ```powershell
   Invoke-WebRequest -Uri "http://localhost:8080/api/employees" -Method GET -Headers @{"Authorization"="Bearer $token"}
   ```

## Security Configuration

- JWT tokens are required for protected endpoints
- Role-based access: ADMIN for write operations, USER for read operations
- CSRF protection disabled for API endpoints
- H2 console accessible at `/h2-console` (development only)

## Project Structure

```
src/
├── main/
│   ├── java/com/example/spring/employee_application/
│   │   ├── config/
│   │   │   ├── JwtAuthenticationFilter.java
│   │   │   ├── JwtUtil.java
│   │   │   └── SecurityConfig.java
│   │   ├── controller/
│   │   │   ├── AuthController.java
│   │   │   └── EmployeeController.java
│   │   ├── model/
│   │   │   ├── Employee.java
│   │   │   └── User.java
│   │   ├── repository/
│   │   │   ├── EmployeeRepository.java
│   │   │   └── UserRepository.java
│   │   └── service/
│   │       ├── CustomUserDetailsService.java
│   │       └── EmployeeSecurityService.java
│   └── resources/
│       ├── application.properties
│       └── data.sql
└── test/
    └── java/com/example/spring/employee_application/
        └── EmployeeApplicationTests.java
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License.
=======
# employee-security-application
springboot-employee-management
>>>>>>> 72c4dc7ed3a77b9927e2c78ef8d02c3554fec01e
