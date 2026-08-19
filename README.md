Invoice Engine (alfaveto)
A modern, full-stack Invoice Management and Transmission System built to integrate seamlessly with the Greek AADE myDATA electronic invoicing platform.

The application features a secure Quarkus backend implementing multi-tenancy tenant isolation, JWT-based authentication, and a reactive REST client, paired with a React frontend dashboard.

🛠️ Tech Stack
Backend
Framework: Quarkus 3.38.2 (JVM mode)

Language: Java 21

Database & Persistence: PostgreSQL 18, Hibernate ORM with Panache

Database Migrations: Flyway

Security: SmallRye JWT (JSON Web Tokens)

Integration: Quarkus REST Client (Reactive) for AADE myDATA API communication

Frontend
Framework: React (Vite)

Styling / UI: Modern component structure with React Router and Axios for API communication

🚀 Key Features
JWT Authentication & Role-Based Access: Secure login flow issuing tokens embedded with custom tenant claims (shop_id).

Multi-Tenancy Architecture: Data isolation per shop ID to support multiple merchants or stores.

AADE myDATA Integration: Automated transmission, cancellation, and retrieval of electronic invoices with built-in QR code generation.

Resilient Architecture Pattern: Designed for local caching and synchronization to bypass strict third-party rate limits (429 Too Many Requests).

⚙️ Getting Started / Local Development
Prerequisites
Java 21+ installed

Docker / Podman (for running local PostgreSQL and test containers)

Node.js & npm (for the frontend)

1. Clone the Repository & Start Infrastructure
   Ensure your local container runtime (Docker or Podman) is running, then spin up your database or let Quarkus Dev Services handle it automatically.

2. Run the Quarkus Backend
   Navigate to the backend project root and launch Quarkus in live-coding development mode:

Bash
./mvnw quarkus:dev
The backend API will start on http://localhost:8080.

Flyway will automatically run database migrations on startup.

3. Run the React Frontend
   Navigate to your frontend directory, install dependencies, and start the development server:

Bash
npm install
npm run dev
The frontend will typically run on http://localhost:5173.

📂 Project Structure
Plaintext
invoice-engine/
├── src/main/java/com/alfaveto/
│   ├── client/         # AADE myDATA REST Client interfaces
│   ├── model/          # Hibernate Panache Entities & DTOs
│   ├── resource/       # JAX-RS REST Endpoints (Auth, Invoices)
│   └── service/        # Business logic & external API orchestration
├── src/main/resources/
│   ├── db/migration/   # Flyway SQL migration scripts
│   └── application.properties # Quarkus configuration & security keys
└── pom.xml             # Maven configuration
🔐 Configuration Highlights (application.properties)
Make sure your local environment variables or property files configure the database and AADE integration correctly:

Properties
# Datasource
quarkus.datasource.db-kind=postgresql
quarkus.datasource.username=quarkus
quarkus.datasource.password=quarkus

# SmallRye JWT Config
quarkus.smallrye-jwt.enabled=true

The backend API will start on http://localhost:8080.

Quarkus Dev Services will automatically spin up a PostgreSQL container, and Flyway will execute database migrations on startup.

📂 Project Structure
Plaintext
invoice-engine/
├── src/main/java/com/alfaveto/
│   ├── client/         # AADE myDATA REST Client interfaces
│   ├── model/          # Hibernate Panache Entities & DTOs
│   ├── resource/       # JAX-RS REST Endpoints (Auth, Invoices)
│   └── service/        # Business logic & external API orchestration
├── src/main/resources/
│   ├── db/migration/   # Flyway SQL migration scripts
│   └── application.properties # Quarkus configuration & security keys
└── pom.xml             # Maven configuration

🔐 Configuration Highlights (application.properties)
Ensure your environment properties properly configure the database and security parameters:

Properties
# Datasource
quarkus.datasource.db-kind=postgresql
quarkus.datasource.username=quarkus
quarkus.datasource.password=quarkus

# SmallRye JWT Config
quarkus.smallrye-jwt.enabled=true