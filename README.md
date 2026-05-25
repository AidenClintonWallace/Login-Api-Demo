# Spring Boot Login & Signup REST API Practice

A simple practice project built to learn and understand the fundamentals of building RESTful APIs using Spring Boot.

This project focuses on creating a basic login and signup system while learning backend architecture concepts such as:

* REST APIs
* Controllers
* Services
* Repositories
* DTOs
* Entity relationships
* H2 Database integration
* HTTP requests and responses
* Basic frontend to backend communication

---

## Project Overview

The application allows users to:

* Sign up with their details
* Log in using stored credentials
* Store user information in an H2 in-memory database
* Send data from a simple HTML frontend to a Spring Boot backend

This project was created purely for learning and practice purposes to improve understanding of backend development with Java and Spring Boot.

---

## Technologies Used

### Backend

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* H2 Database
* Maven

### Frontend

* HTML
* CSS
* JavaScript (basic form handling)

---

## Features

* User signup endpoint
* User login endpoint
* RESTful API structure
* Layered architecture
* H2 database integration
* Simple frontend form submission
* Data persistence during runtime

---

## Project Structure

```text
src/main/java
│
├── controller
├── service
├── repository
├── entity
├── dto
└── config
```

---

## Main API Endpoints

### Signup

```http
POST /signup
```

### Login

```http
POST /login
```

---

## H2 Database Console

The project uses the H2 in-memory database for testing and development.

Example configuration:

```text
JDBC URL: jdbc:h2:file:./data/LoginData
Username: demo  
Password: proxy123
```

---

## Running the Project

### Clone the repository

```bash
git clone <your-repository-url>
```

### Run the application

Using Maven:

```bash
./mvnw spring-boot:run
```

or run the main application class directly from your IDE.

---

### Run the GUI inside the "login" folder

## Learning Goals

The main purpose of this project was to practice:

* Building REST APIs with Spring Boot
* Understanding backend architecture
* Connecting frontend forms to backend endpoints
* Working with databases using JPA
* Structuring Java applications properly
* Learning how authentication systems work

---

## Disclaimer

This project was built for educational and practice purposes and is not intended for production use.
