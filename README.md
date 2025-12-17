🛒 Shopping Mall System – Spring Boot Application

Overview

The Shopping Mall System is a backend Spring Boot REST API designed to manage customer information for a shopping mall.
It follows a clean layered architecture and demonstrates real-world usage of Spring Boot, JPA, RESTful services, and PostgreSQL.

This project is suitable for learning Spring Boot, backend development, and portfolio demonstration.

Project Architecture

The application follows a 3-layer architecture:

Controller → Service → Repository → Database


Controller Layer – Handles HTTP requests

Service Layer – Business logic

Repository Layer – Database operations using JPA

Features

✔️ Customer CRUD operations (Create, Read, Update, Delete)

✔️ RESTful APIs using Spring Boot

✔️ PostgreSQL database integration

✔️ JPA & Hibernate ORM

✔️ Layered architecture (Controller–Service–Repository)

✔️ Exception-safe and maintainable design

Technologies Used

Java

Spring Boot

Spring Data JPA

Hibernate

PostgreSQL

Gradle

REST APIs

Git & GitHub

📂 Project Structure
Shopping_Mall_System/
│── src/main/java/com/example/demo/
│   ├── Customer.java
│   ├── CustomerController.java
│   ├── CustomerService.java
│   ├── CustomerRepository.java
│   ├── ShoppingMallSystemApplication.java
│
│── src/main/resources/
│   ├── application.properties
│
│── build.gradle
│── settings.gradle
│── README.md

⚙️ Configuration
Database Configuration (application.properties)
spring.application.name=Shopping_Mall_System
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
server.port=8081

▶️ How to Run the Project
1️⃣ Clone the Repository
git clone https://github.com/mikey-harsh/Shopping_Mall_System.git

2️⃣ Navigate to Project Folder
cd Shopping_Mall_System

3️⃣ Run the Application
./gradlew bootRun


or (Windows):

gradlew bootRun

📡 API Endpoints (Sample)
HTTP Method	Endpoint	Description
POST	/customers	Add a new customer
GET	/customers	Get all customers
GET	/customers/{id}	Get customer by ID
PUT	/customers/{id}	Update customer
DELETE	/customers/{id}	Delete customer
🧩 Key Concepts Implemented

RESTful API design

Dependency Injection

Entity mapping using JPA

Repository abstraction

Separation of concerns

Gradle-based project setup

🎯 Use Cases

Backend practice project

Spring Boot learning

Academic mini-project

Resume & portfolio showcase
