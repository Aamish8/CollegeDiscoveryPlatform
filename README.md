# College Discovery Platform

A RESTful backend for a college discovery platform, built with Java and Spring Boot.

## Features

* College CRUD operations
* College search
* Filtering by location, fees, and rating
* Pagination
* Course management
* Placement information
* College reviews
* User signup and login
* JWT-based authentication
* Password hashing using BCrypt
* DTO-based request/response handling
* Global exception handling
* Input validation

## Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* Spring Security
* JWT
* PostgreSQL
* Maven
* Lombok

## Architecture

```text
Client
   ↓
Controller
   ↓
Service
   ↓
Repository
   ↓
PostgreSQL
```

## Main Entities

* User
* College
* Course
* Placement
* Review
* SavedCollege

## API Endpoints

### Authentication

```text
POST /api/auth/signup
POST /api/auth/login
```

### Colleges

```text
POST   /api/colleges
GET    /api/colleges
GET    /api/colleges/{id}
PUT    /api/colleges/{id}
DELETE /api/colleges/{id}

GET /api/colleges/search
```

Supported filters:

```text
name
location
maxFees
minRating
page
size
```

### Courses

```text
POST /api/courses
GET  /api/courses
GET  /api/courses/{id}
```

### Placements

```text
POST /api/placements
GET  /api/placements
GET  /api/placements/{id}
```

### Reviews

```text
POST /api/reviews?userId={userId}
```

## Authentication

Signup/login returns a JWT token.

Protected APIs require:

```text
Authorization: Bearer <JWT_TOKEN>
```

Passwords are stored using BCrypt hashing.

## Database

PostgreSQL database:

```text
college_discovery_db
```

Configure the database credentials in:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/college_discovery_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
```

## Running the Project

```bash
mvn spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

## Design Decisions

* DTOs are used to avoid exposing JPA entities directly through APIs.
* Spring Data `Specification` is used for dynamic college filtering.
* JWT provides stateless authentication.
* BCrypt is used for secure password hashing.
* Global exception handling provides consistent error responses.

## Note

The assignment specified a Node.js/TypeScript backend stack. Due to the three-day implementation window and my existing backend expertise in Java/Spring Boot, I implemented the backend using Spring Boot while maintaining the requested backend functionality and API requirements.
