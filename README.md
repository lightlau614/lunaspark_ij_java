# lunaspark_ij_java

A clean, production-ready **Spring Boot + MongoDB** project showcasing modern Java architecture patterns for job applications.

## ✨ Features

- **DDD (Domain-Driven Design)** architecture
- **Spring Boot 3.x** with MongoDB
- **Generic Repository** pattern with soft delete support
- **Service + ServiceImpl** pattern for clean separation
- **Lombok** for boilerplate reduction
- **Validation** with Jakarta Bean Validation
- **OpenAPI (Swagger)** documentation
- **GraphQL** support
- **SLF4J** logging
- **Clean DTO/Entity separation**

## 📁 Project Structure
src/main/java/org/lunaspark_ij_java/
├── domain/
│ ├── common/repository/ # GenericRepository<T>
│ └── user/ # User domain (controller, dto, entity, service)
└── infrastructure/ # Cross-cutting concerns
├── auth/security/ # JWT, OAuth2
├── config/ # Spring configuration
└── exception/ # Global exception handling

## 🛠️ Tech Stack
Backend: Spring Boot 3.x, MongoDB, Spring Data MongoDB
Validation: Jakarta Validation API, Hibernate Validator
API Docs: OpenAPI 3 (Swagger)
GraphQL: graphql-java
Utils: Lombok, SLF4J


## 🚀 Quick Start

1. **Clone & Install**
```bash
git clone <your-repo-url>
cd lunaspark_ij_java
mvn clean install
```

2. Environment Setup
```bash
# Copy example config
cp src/main/resources/config/application-example.yml src/main/resources/config/application.yml

# MongoDB (Docker)
docker run -d -p 27017:27017 --name mongodb mongo:latest
```

3. Run Application
```bash
mvn spring-boot:run
# or
java -jar target/lunaspark_ij_java-*.jar
```

4. API Endpoints
```bash
Swagger UI: http://localhost:8080/swagger-ui.html
GraphQL:   http://localhost:8080/graphql
```

### 📖 API Documentation
Swagger: http://localhost:8080/swagger-ui.html

OpenAPI JSON: http://localhost:8080/v3/api-docs

### 🧪 Testing
```bash
# Unit Tests
mvn test

# Integration Tests
mvn test -P integration-test

# Coverage
mvn test jacoco:report
```

### 🔧 Development
Code Quality
```bash
# Checkstyle
mvn checkstyle:check

# SpotBugs
mvn spotbugs:check
```

### 🌐 Environment Variables
```text
spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/lunaspark_db
  profiles:
    active: dev

logging:
  level:
    org.lunaspark_ij_java: DEBUG
```

### 🎯 Domain Examples
User Management
```text
POST /users        # Create user
GET  /users        # List users
GET  /users/{id}   # Get user
PUT  /users/{id}   # Update user
DELETE /users/{id} # Delete user (soft/hard)
```

### 📊 Build & Deploy
```bash
# Build JAR
mvn clean package -DskipTests

# Docker Build
mvn spring-boot:build-image
```

### 🔍 Code Architecture
```text
Controller → Service → Repository → MongoDB
    ↓         ↓          ↓
  DTO     → Entity    ← GenericRepository
```

### Key Patterns Implemented:

Repository Pattern

Service Layer Pattern

DTO Pattern

Dependency Injection

Constructor Injection (@RequiredArgsConstructor)

### 🤝 Contributing
Fork the project

Create feature branch (git checkout -b feature/AmazingFeature)

Commit changes (git commit -m 'Add some AmazingFeature')

Push to branch (git push origin feature/AmazingFeature)

Open Pull Request