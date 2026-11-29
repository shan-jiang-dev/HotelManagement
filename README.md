# Hotel Management System

A RESTful backend application built with Java and Spring Boot to manage hotel information and retrieve hotel ratings through microservice communication.

The application provides CRUD operations for hotel records, persists data in MySQL using Spring Data JPA, and communicates with an independent Rating microservice using Spring RestClient.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot 4.2.0 | Backend application framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Data access and repository abstraction |
| Hibernate | ORM and entity persistence |
| MySQL | Relational database |
| Spring RestClient | Inter-service HTTP communication |
| Maven | Dependency management and build automation |
| Lombok | Boilerplate code reduction |
| Postman | REST API testing |
| Spring Security | Authentication and API security |

## Features
## 1. Hotel Management(CRUD Operations)
- **Create Hotels:** Add new hotel records to the database.
- **Retrieve Hotels:** Retrieve all hotel records or find a specific hotel by ID.
- **Update Hotels:** Modify existing hotel information.
- **Delete Hotels:** Remove hotel records by ID.
- **Database Persistence:** Store and manage hotel data using MySQL and Spring Data JPA.

## 2. Microservice Communication

The HotelManagement service communicates with an independent Rating service to retrieve hotel ratings.

- Uses Spring RestClient to send HTTP GET requests to the Rating service.
- Retrieves hotel ratings based on the hotel ID.
- Uses ResponseEntity<Float> to handle the HTTP response.
- Separates hotel management and rating responsibilities into independent services.


| Microservice | Port | Responsibility |
|---|---|---|
| HotelManagement | 8080 | Manages hotel records and retrieves hotel ratings |
| RatingService | 8084 | Manages and provides hotel rating information |


## Inter-Service Communication Flow
1. The client sends an HTTP request to HotelManagement.
2. HotelManagement retrieves the corresponding hotel information from its database.
3. The Service Layer uses RestClient to send an HTTP GET request to the Rating service.
4. Rating retrieves the hotel's actual rating from its database.
5. Rating returns the rating as a Float in the HTTP response body.
6. HotelManagement receives the response and uses the returned rating.

## Security

- HTTP Basic Authentication using Spring Security.
- Username and password authentication.
- Authentication required to access protected REST endpoints.

## Authentication

Spring Security is used to protect the REST APIs through HTTP Basic Authentication.

The default Spring Security configuration generates a username and password when the application starts.

Default username: user

Password: Generated automatically and displayed in the application startup console.

## Getting Started

### Prerequisites

- Java JDK 21
- Maven
- MySQL

### 1. Clone the Repository

```bash
git clone https://github.com/shan-jiang-dev/HotelManagement.git
cd HotelManagement
```

### 2. Create the Database

```sql
CREATE DATABASE hotelmanagement;
```

### 3. Configure Database Connection

Update `src/main/resources/application.yml` with your MySQL credentials

### 4. Start the Rating Service

Make sure the independent Rating service is running on port 8084 before testing inter-service communication.

### 5. Run the Application

```bash
mvn spring-boot:run
```

The application will start at:

`http://localhost:8080`

	
## API Testing

The REST endpoints were tested using Postman.

| HTTP Method | Operation |
|---|---|
| GET | Retrieve all hotels |
| GET | Retrieve a hotel by ID |
| POST | Create a new hotel |
| PUT | Update an existing hotel |
| DELETE | Delete a hotel |


**Author:** [Shan Jiang](https://github.com/shan-jiang-dev)
	


