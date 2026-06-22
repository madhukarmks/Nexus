# NexusHR Architecture

## Backend Architecture

NexusHR uses a Maven multi-module backend:

- `nexushr-common`: shared response contracts, exception handling, and base entities
- `nexushr-domain`: core domain entities, repositories, security, service layer, and business logic
- `nexushr-app`: Spring Boot entrypoint, REST controllers, configuration, WebSocket endpoints, and integration wiring

### Architectural Principles

- Domain-oriented package structure
- Stateless API layer with JWT auth
- Database-first consistency with Flyway migrations
- Redis-backed caching and session-adjacent workloads
- Event-ready service boundaries for future async expansion
- AI services abstracted behind application services for model portability

### Core Backend Packages

```text
com.nexushr
|-- common
|-- domain
|   |-- ai
|   |-- attendance
|   |-- auth
|   |-- dashboard
|   |-- employee
|   |-- notification
|   |-- payroll
|   `-- performance
`-- app
    |-- config
    |-- controller
    `-- websocket
```

## Frontend Architecture

- React 19 + TypeScript + Vite
- Tailwind CSS with design tokens
- TanStack Query for server-state management
- Route-level dashboards for Admin, Manager, and Employee roles
- Reusable UI primitives inspired by shadcn/ui composition

## Data Flow

1. User authenticates and receives JWT access/refresh tokens.
2. Frontend stores session state and calls secured APIs.
3. Services coordinate JPA repositories, Redis caching, and AI providers.
4. Real-time notifications are pushed through WebSocket channels.
5. Dashboards aggregate analytics through dedicated read endpoints.

## AI Workforce Intelligence

- Attrition prediction uses workforce signals such as attendance drift, performance trend, and engagement score.
- Skill-gap analysis compares employee capability tags against role requirements.
- Workforce planning recommendations are produced via a provider-agnostic AI orchestration service.

## Non-Functional Design

- Stateless pods for horizontal scaling
- Actuator + Prometheus metrics
- Sentry-ready error reporting
- Kubernetes HPA configuration
- Secure secret injection through environment variables or external secret stores

