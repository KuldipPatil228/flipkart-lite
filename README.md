# Flipkart Lite (E-Commerce System Design Project)

A production-oriented E-Commerce backend built step-by-step to learn **System Design, Microservices, Horizontal Scaling, Caching, Search, Kafka, ELK Observability, and CI/CD**.

Currently at **Phase 1 (Basic Structure / Modular Monolith + Docker Infra)** — single app instance with clean domain boundaries ready to split into independent microservices in Phase 2.

---

## Tech Stack
- **Backend:** Java 17, Spring Boot 3.2.5, Spring Data JPA, Spring Security (planned), Springdoc OpenAPI 2.3.0
- **Database & Cache:** PostgreSQL 16, Redis 7
- **Build & Packaging:** Maven Multi-Module Mono-Repo, Multi-Stage Docker
- **CI/CD:** GitHub Actions

---

## Project Structure

```text
flipkart-lite/
├── pom.xml                         # Parent POM (centralized versions & dependencyManagement)
├── docker-compose.yml              # Full Phase 1 stack (Postgres + Redis + flipkart-app)
├── docker-compose-dev.yml          # Infra-only (Postgres + Redis) for local IDE run
├── .github/workflows/ci.yml        # GitHub Actions build & test pipeline
├── docs/
│   └── Flipkart-Lite-Requirements.txt
├── common-library/                 # Shared DTOs, Exceptions, GlobalExceptionHandler, TraceIdFilter
└── flipkart-app/                   # Phase 1 Modular Monolith (user, product, inventory, cart, order)
```

---

## How to Run (5-Minute Quickstart)

### Option A: Run Infra in Docker + App Locally (Dev Profile)
1. Start PostgreSQL & Redis:
   ```bash
   docker compose -f docker-compose-dev.yml up -d
   ```
2. Run the Spring Boot app with `dev` profile:
   ```bash
   ./mvnw spring-boot:run -pl flipkart-app -Dspring-boot.run.profiles=dev
   ```
   *(On Windows PowerShell use `.\mvnw.cmd`)*

### Option B: Run Everything in Docker (Prod Profile)
```bash
docker compose up --build -d
```

---

## API Documentation (Swagger UI)
- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **Health Check:** `http://localhost:8080/api/health`
- **Actuator Health:** `http://localhost:8080/actuator/health`

---

## Environment Profiles
- `dev` (`application-dev.yml`): Connects to `localhost` (Postgres `5432`, Redis `6379`), SQL logging enabled.
- `prod` (`application-prod.yml`): Connects to Docker service names (`postgres`, `redis`), uses `${ENV_VAR}` secrets.
