# HelloWorld API

A simple yet complete Spring Boot REST API project demonstrating best practices in API development, testing, and documentation.

## 📋 Project Overview

This is a Spring Boot 3.2.0 application that provides a basic REST API with the following features:
- Simple GET endpoints
- Unit testing with JUnit 5
- Swagger/OpenAPI documentation
- Development tools and hot reload
- Production-ready configuration

## 🏗️ Project Architecture

```
helloworld-app/
├── src/
│   ├── main/
│   │   ├── java/com/example/helloworld/
│   │   │   ├── HelloworldApplication.java          # Main Spring Boot application
│   │   │   ├── controllers/
│   │   │   │   └── HelloWorldController.java       # REST endpoints
│   │   │   └── config/
│   │   │       └── OpenApiConfig.java              # Swagger/OpenAPI configuration
│   │   └── resources/
│   │       └── application.properties              # Application configuration
│   ├── test/
│   │   └── java/com/example/helloworld/
│   │       └── controllers/
│   │           └── HelloWorldControllerTest.java   # Unit tests
│   └── pom.xml                                     # Maven dependencies
├── .gitignore
└── README.md
```

## 🚀 Getting Started

### Prerequisites
- **Java 17+** (OpenJDK 17.0.7 or later)
- **Maven 3.9+** (Maven Daemon 1.0.3 installed)
- **Git** (2.53.0 or later)

### Installation

1. **Clone the repository:**
```bash
git clone https://github.com/yourusername/helloworld-app.git
cd helloworld-app
```

2. **Build the project:**
```bash
mvnd clean package
```

3. **Run the application:**
```bash
mvnd spring-boot:run
```

The application will start on `http://localhost:8080`

## 📡 API Endpoints

### 1. Root Hello Endpoint
```http
GET /
```
**Response:**
```
Hello World
```

### 2. API Hello Endpoint
```http
GET /api/hello
```
**Response:**
```
Hello World API
```

## 📚 Documentation

### Swagger/OpenAPI UI
Once the application is running, access the interactive Swagger UI:
- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **OpenAPI JSON:** http://localhost:8080/v3/api-docs
- **OpenAPI YAML:** http://localhost:8080/v3/api-docs.yaml

### API Metadata
- **Title:** HelloWorld API
- **Version:** 1.0.0
- **Description:** A simple HelloWorld REST API with Swagger/OpenAPI documentation

## ✅ Testing

### Run All Tests
```bash
mvnd test
```

### Run Specific Test Class
```bash
mvnd test -Dtest=HelloWorldControllerTest
```

### Test Coverage
The project includes 3 unit tests:
1. **testHelloEndpoint** - Tests `GET /` endpoint
2. **testHelloApiEndpoint** - Tests `GET /api/hello` endpoint
3. **testBothEndpointsReturnOkStatus** - Validates both endpoints return HTTP 200

### Technology Stack
- **JUnit 5** - Testing framework
- **Spring Test** - Spring Boot testing support
- **MockMvc** - HTTP client testing

## 🔧 Maven Commands

| Command | Description |
|---------|-------------|
| `mvnd clean` | Clean build artifacts |
| `mvnd compile` | Compile source code |
| `mvnd test` | Run all tests |
| `mvnd package` | Build JAR file |
| `mvnd spring-boot:run` | Run the application |
| `mvnd clean package` | Clean and build |
| `mvnd install` | Install to local Maven repository |

## 📦 Dependencies

### Core Dependencies
- **spring-boot-starter-web** (3.2.0) - Web and REST support
- **spring-boot-starter-test** (3.2.0) - Testing support
- **spring-boot-devtools** - Hot reload and development tools
- **springdoc-openapi-starter-webmvc-ui** (2.1.0) - Swagger/OpenAPI documentation

## 🏆 Best Practices Implemented

### 1. **API Design**
- ✅ RESTful endpoints with proper HTTP methods
- ✅ Clear endpoint naming conventions
- ✅ Versioning ready (`/api/hello` pattern)
- ✅ Stateless architecture

### 2. **Documentation**
- ✅ OpenAPI/Swagger specification
- ✅ Annotated endpoints with `@Operation` and `@ApiResponse`
- ✅ Interactive Swagger UI for testing
- ✅ Comprehensive README

### 3. **Testing**
- ✅ Unit tests for all endpoints
- ✅ Test coverage with MockMvc
- ✅ Clear test naming and organization
- ✅ Isolated controller tests

### 4. **Code Organization**
- ✅ Separation of concerns (controllers, config)
- ✅ Package structure following conventions
- ✅ Configuration management
- ✅ Proper Java naming conventions

### 5. **Development Workflow**
- ✅ Maven build automation
- ✅ Hot reload with Spring DevTools
- ✅ Consistent project structure
- ✅ Git version control ready

### 6. **Configuration**
- ✅ Externalized configuration (application.properties)
- ✅ Environment-specific configs ready
- ✅ Proper logging setup
- ✅ Spring Boot profiles support

## 🔄 Deployment

### Local Development
```bash
mvnd spring-boot:run
```

### Production Build
```bash
mvnd clean package
java -jar target/helloworld-app-1.0.0.jar
```

### Docker (Optional)
Create a `Dockerfile`:
```dockerfile
FROM openjdk:17-slim
COPY target/helloworld-app-1.0.0.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Build and run:
```bash
docker build -t helloworld-app:1.0.0 .
docker run -p 8080:8080 helloworld-app:1.0.0
```

## 📝 Configuration

### Application Properties
Edit `src/main/resources/application.properties`:
```properties
spring.application.name=helloworld-app
server.port=8080
server.servlet.context-path=/
```

### Development Configuration
For development, Spring DevTools is enabled:
- Auto-restart on file changes
- LiveReload server (port 35729)
- Enhanced logging support

## 🐛 Troubleshooting

### Maven Command Not Found
Ensure Maven is in your PATH:
```bash
mvnd --version
```

### Tests Failing
Ensure Java 17+ is installed:
```bash
java -version
```

### Port 8080 Already in Use
Change the port in `application.properties`:
```properties
server.port=8081
```

## 📈 Next Steps for Enhancement

1. **Database Integration**
   - Add Spring Data JPA
   - Connect to PostgreSQL/MySQL

2. **Security**
   - Add Spring Security
   - Implement JWT authentication

3. **Validation**
   - Add request validation
   - Input sanitization

4. **Logging**
   - Configure SLF4J/Logback
   - Add structured logging

5. **Monitoring**
   - Add Spring Boot Actuator
   - Implement health checks

6. **API Versioning**
   - Implement `/api/v1/hello`
   - Support multiple API versions

## 📄 License

This project is licensed under the Apache 2.0 License - see the LICENSE file for details.

## 👤 Author

Created with best practices in Spring Boot development.

## 🔗 Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [OpenAPI Specification](https://spec.openapis.org/oas/v3.1.0)
- [SpringDoc OpenAPI](https://springdoc.org/)
- [JUnit 5 Documentation](https://junit.org/junit5/docs/current/user-guide/)

## 💡 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

**Last Updated:** February 15, 2026  
**Status:** ✅ Production Ready
