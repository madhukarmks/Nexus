# NexusHR

NexusHR is an AI-enabled enterprise HR and workforce intelligence platform built with Java 21, Spring Boot 3.3, React 19, PostgreSQL, Redis, Docker, Kubernetes, and AWS-ready deployment assets.

## Highlights

- Secure employee lifecycle workflows from onboarding to offboarding
- Attendance, leave, payroll, and performance management
- Workforce AI for attrition risk, engagement scoring, and skill-gap analysis
- JWT + refresh token authentication with role-based access control
- PostgreSQL + Flyway, Redis caching, WebSocket alerts, audit readiness
- Docker, Helm, Kubernetes, Prometheus, Grafana, and GitHub Actions CI/CD

## Repository Layout

```text
.
|-- backend
|   |-- pom.xml
|   |-- nexushr-common
|   |-- nexushr-domain
|   `-- nexushr-app
|-- frontend
|-- docs
|-- infra
|   |-- docker
|   |-- helm
|   `-- k8s
`-- monitoring
```

## Quick Start

### Prerequisites

- Java 21
- Maven 3.9+
- Node.js 22+
- Docker Desktop
- PostgreSQL 16+
- Redis 7+

### Local Development

```bash
docker compose up -d postgres redis
cd backend && mvn clean verify
cd ../frontend && npm install && npm run dev
```

### Services

- Frontend: `http://localhost:5173`
- Backend API: `http://localhost:8080/api/v1`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Prometheus: `http://localhost:9090`
- Grafana: `http://localhost:3000`

## Documentation

- [Architecture](docs/architecture.md)
- [REST API](docs/api-endpoints.md)
- [Kubernetes Deployment](infra/k8s/README.md)

## Security Notes

- Argon2 password hashing
- JWT access and refresh tokens
- CORS allow-list support
- Validation on request DTOs
- Rate limiting hooks via Bucket4j
- Audit-ready entity timestamps and lifecycle events

## Production Notes

This repository provides a production-oriented scaffold with representative implementations for major modules, deployment assets, and observability configuration. Before a live rollout, you should wire real secrets management, SSO/IdP integration, biometric vendors, tax rules by jurisdiction, and model governance policies.

