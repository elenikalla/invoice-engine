# Invoice Engine (alfaveto)

A robust backend **Invoice Management and Transmission System** built with Quarkus, designed to integrate seamlessly with the Greek AADE myDATA electronic invoicing platform.

The application implements secure multi-tenancy tenant isolation, JWT-based authentication, reactive REST client communication, and database migrations via Flyway.

---

## 🛠️ Tech Stack

* **Framework:** Quarkus 3.38.2 (JVM mode)
* **Language:** Java 21
* **Database & Persistence:** PostgreSQL, Hibernate ORM with Panache
* **Database Migrations:** Flyway
* **Security:** SmallRye JWT (JSON Web Tokens)
* **Integration:** Quarkus REST Client (Reactive) for AADE myDATA API communication

---

## 🚀 Key Features

* **JWT Authentication & Role-Based Access:** Secure login endpoints issuing tokens embedded with custom tenant claims (`shop_id`).
* **Multi-Tenancy Architecture:** Data isolation per shop ID to support multiple merchants or stores.
* **AADE myDATA Integration:** Endpoints and reactive rest clients for transmitting, cancelling, retrieving electronic invoices, and fetching QR codes.
* **Resilient Architecture Pattern:** Designed for local caching and synchronization to handle third-party rate limits (`429 Too Many Requests`).

---

## ⚙️ Getting Started / Local Development

### **Prerequisites**
* Java 21+ installed
* Maven (or use the included `./mvnw wrapper`)
* Docker / Podman (required for Quarkus Dev Services / PostgreSQL container management)

### **1. Run the Backend**
Navigate to the project root directory and launch Quarkus in live-coding development mode:

```bash
./mvnw quarkus:dev

