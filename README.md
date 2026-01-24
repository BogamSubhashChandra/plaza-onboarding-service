🛣️ Plaza Onboarding Backend (Mock Project)
📌 Overview

Plaza Onboarding Backend is a mock backend application developed to simulate plaza and FASTag onboarding workflows. The project exposes RESTful APIs for managing plaza details, lane configurations, and onboarding data, demonstrating backend development best practices.

This application is intended for learning, practice, and portfolio demonstration purposes and reflects real-world backend design used in banking and financial systems.

🛠 Tech Stack

Java 17

Quarkus Framework

RESTful APIs (JAX-RS)

Hibernate ORM with Panache

PostgreSQL

Maven

✨ Features

🛣️ Plaza onboarding management

🚦 Lane configuration handling

📋 Fetch plaza and lane details

❗ Global exception handling

🧱 Clean layered architecture

🧩 Architecture

The application follows a clean layered architecture:

Resource Layer – REST endpoints (JAX-RS)

Service Layer – Business logic

Repository Layer – Database access using Panache

Entity / DTO Layer – Data models

Exception Layer – Centralized error handling

📁 Project Structure
src/main/java/
│── resource/          # REST endpoints
│── service/           # Business logic
│── repository/        # Panache repositories
│── entity/            # JPA entities
│── dto/               # Request & response DTOs
│── exception/         # Global exception handling
│── PlazaApplication   # Application entry point

🚀 Getting Started
✅ Prerequisites

Java 17+

Maven

PostgreSQL

IDE (IntelliJ / VS Code)

🗄 Database Setup

Create PostgreSQL database:

plaza_onboarding_db


Update database credentials in:

src/main/resources/application.properties

▶ Run the Application (Dev Mode)
mvn clean compile quarkus:dev

▶ Run the Application (Prod Mode)
mvn clean package
java -jar target/quarkus-app/quarkus-run.jar

🔗 API Endpoints (Sample)
Method	Endpoint	Description
POST	/plazas	Create plaza onboarding
GET	/plazas	Fetch all plazas
GET	/plazas/{id}	Fetch plaza by ID
POST	/plazas/{id}/lanes	Configure plaza lanes
❗ Exception Handling

Centralized exception handling

Meaningful HTTP status codes

Standardized error response format

🎯 Purpose of This Project

Practice Quarkus backend development

Understand REST API design

Demonstrate database integration

Serve as a mock plaza onboarding backend

🔮 Future Enhancements

🔐 JWT-based authentication

🧪 Unit & integration testing

📊 OpenAPI / Swagger documentation

⚡ Native image support with GraalVM

👨‍💻 Author

Subhash Chandra Bogam
Java Backend Developer | Quarkus

📝 Note

This is a mock project created for learning and demonstration purposes only.
It does not represent a production-ready plaza onboarding system.
