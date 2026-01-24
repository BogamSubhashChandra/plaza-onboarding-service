Plaza Onboarding Service is a Quarkus-based Java backend application optimized for GraalVM native-image deployment. It manages the end-to-end onboarding workflow for plazas and FASTag-related operations, providing ultra-fast startup times, low memory consumption, and cloud-native performance.

The service is designed for high-throughput banking and financial systems, making it ideal for Kubernetes, containerized, and serverless environments.

Tech Stack:
Java
Quarkus (Native Image)
GraalVM
RESTful APIs (JAX-RS)
PostgreSQL
Hibernate ORM with Panache
Maven

Why Native Image?
⚡ Startup in milliseconds
🧠 Significantly reduced memory footprint
☁️ Ideal for Kubernetes & Serverless
🚀 Improved scalability under load
🔐 Reduced attack surface

Key Features:
🚀 High-performance Quarkus Native APIs
🏦 Plaza & FASTag Onboarding Workflows
🛣️ Lane Configuration & Validation
🧩 Clean, Modular Architecture
📦 Optimized for Cloud-native Deployments


Architecture Overview:
Clean / Layered Architecture
Stateless REST services
Reflection-safe entity & DTO design
Centralized exception handling & logging
Build-time optimized configuration

Project Structure (High Level):
src/main/java/
│── resource/          # JAX-RS REST endpoints
│── service/           # Business logic
│── repository/        # Panache repositories
│── entity/            # JPA entities (native-safe)
│── dto/               # Request/Response DTOs
│── config/            # Native & runtime configuration
│── exception/         # Global exception handling
│── util/              # Utility classes

src/main/resources/
│── application.properties
│── META-INF/
│   └── native-image/  # Native image configuration (if required)

Running the Application:
Dev Mode
mvn clean compile quarkus:dev

JVM Mode (Standard)
mvn clean package
java -jar target/quarkus-app/quarkus-run.jar


Native Image Build:
Prerequisites:
GraalVM (Java 17+)
Native Image installed
Docker (optional)

Build Native Executable
mvn clean package -Pnative


Generated binary:
target/plaza-onboarding-service-runner
Run Native Executable:
./target/plaza-onboarding-service-runner

Native Build Using Docker (Recommended)
mvn clean package -Pnative -Dquarkus.native.container-build=true

Configuration:
Managed via application.properties

Ideal for:
Microservices
Serverless platforms
High-throughput APIs
Frontend Integration

Consumed by:
Flutter-based Plaza Onboarding Application
APIs are designed for low-latency, high-reliability communication.


Future Enhancements:
🔐 Native-compatible JWT authentication
📊 Metrics with Micrometer
☁️ GraalVM native optimizations
🧩 Event-driven integrations

Author

Subhash Chandra Bogam
Java Backend Developer | Quarkus Native | Microservices
🔗 LinkedIn: https://www.linkedin.com/in/bogam-subhash-chandra
