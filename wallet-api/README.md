# Payzo Wallet API

A minimal wallet and peer-to-peer transfer service scaffold aligned to the PML R2 Agentic Exercise.

## All you need
http://localhost:8080/swagger-ui/index.html

## Architecture

The project is organized by responsibility:

- `api` - HTTP controllers and request/response contracts
- `common` - shared validation, exceptions, and utilities
- `config` - Spring configuration and infrastructure wiring
- `core` - persistence entities and repository contracts
- `service` - wallet, transfer, and idempotency orchestration

## Stack
- Java 25
- Spring Boot 4
- Maven
- PostgreSQL
- Redis(meh)
- Docker Compose

## Local development

1. Start infrastructure:
   docker compose up -d postgres redis
2. Run the app:
   mvn spring-boot:run
3. Check health:
   curl http://localhost:8080/health

The `/auth/token` endpoint is available only in the `dev` profile for local testing. In production, set `SPRING_PROFILES_ACTIVE=prod` and provide `JWT_SECRET` as a Base64-encoded key containing at least 256 bits of random secret material. Issue user tokens through a trusted identity provider using the same verification key.

## Docker

- `docker/Dockerfile` contains a multi-stage image for the app
- `docker-compose.yml` runs the application with PostgreSQL and Redis




# TO DO
- [x] add loggers and proper error handling
- [x] add integration tests
- [ ] maybe add an immutable ledger
- [ ] handle correlation ids for tracing requests across services
- [x] create a dashboard to display request rate, latency p99, error rate, plus **domain counters** (transfers created / declined-insufficient-funds / idempotent-replays)
- [x] add authentication and authorization