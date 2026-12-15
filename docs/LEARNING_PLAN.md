# Spring Commerce Lab: Learning Plan

Goal: learn Spring Boot by building one secure, production-grade order/e-commerce API, from an empty project to production, in 8 phases and 33 lessons.

- Code: `orders/` (Maven, Spring Boot 4.2.0, Java 21, package `com.example.orders`)
- GitHub repo: `spring-commerce-lab`
- Working style: you write and run the code; Claude explains, sets tasks and reviews.

## Visual guides

| Page | What it shows |
|---|---|
| [Roadmap tree](https://claude.ai/artifact/QgXtHd1y5n3JuoXcRD9UX4) | All 8 phases and 33 lessons, with details and progress |
| [Project map](https://claude.ai/artifact/F3wGiKbEHWYc98s7TkZ5kT) | What each file in `orders/` does, the startup sequence, and how beans get wired |

## Current lesson

**Lesson 6: Flyway migrations** (Phase 2: Domain + persistence)

- [x] Step 1: add Flyway and the first migration (`V1__create_products.sql`), and see `flyway_schema_history` (a failed DDL migration rolls back fully on Postgres)
- [x] Step 2: migrations are immutable: see the checksum error, then change the schema with a new `V2` file (lesson learned: DevTools applied a half-written V2, so `db/migration/**` is now excluded from restarts)
- [x] Step 3: fail fast: a bad DB password now stops startup (Flyway connects before Tomcat starts accepting requests)
- [ ] Step 4: least privilege: a limited runtime user for the app, the owner user only for migrations ← **current**
    - [x] 4a: `orders_app` role created by `docker/postgres/init/01-create-app-user.sh` on first DB start
    - [x] 4b: `V3__grant_app_role.sql`: row-level rights (no DDL), default privileges for future tables, no access to `flyway_schema_history`
    - [x] 4c: Spring uses `orders_app` for the app and `orders` only for Flyway (`org.springframework.boot.ignore` label, `.env` imported in dev only)
    - [ ] 4d: cold start: wait for Postgres to be ready (the ignore label also turns off Boot's readiness wait)
- [ ] Step 5: production safety settings (`clean-disabled`, `validate-on-migrate`, out-of-order rules)

Carried over from Lesson 5:
- Known gap: the `POSTGRES_USER` the image creates (`orders`) is a superuser. Lesson 6 adds a separate, limited app user for runtime and keeps the powerful one for migrations only.
- Fail-fast gap: closed in Step 3. Flyway connects at startup, so a bad DB password now stops startup.

Up next after that: **Lesson 7: JPA entities + repositories.**

## Full plan

### Phase 1: Foundations
Understand what Spring Boot does for you before adding more libraries.

- [x] 1. Bootstrap + first endpoint
- [x] 2. Profiles + typed config
- [x] 3. Logging + Actuator
- [x] 4. Inside auto-configuration

### Phase 2: Domain + persistence
Store products, users and orders in PostgreSQL with the schema under version control.

- [x] 5. PostgreSQL in Docker
- [ ] 6. Flyway migrations ← **current**
- [ ] 7. JPA entities + repositories
- [ ] 8. Service layer

### Phase 3: API design
A clean, predictable HTTP API that never leaks internals.

- [ ] 9. DTOs + mapping
- [ ] 10. Validation
- [ ] 11. Error handling (ProblemDetail)
- [ ] 12. Pagination + OpenAPI

### Phase 4: Security
Only the right people can do the right things.

- [ ] 13. Security filter chain
- [ ] 14. Users + passwords
- [ ] 15. JWT login
- [ ] 16. Authorization (roles, ownership, IDOR)
- [ ] 17. Hardening (CORS, headers, rate limiting, audit log)

### Phase 5: Correctness under load
Orders stay correct when many requests arrive at once or get retried.

- [ ] 18. Transactions deep dive
- [ ] 19. Concurrency on stock
- [ ] 20. Idempotency keys
- [ ] 21. Order state machine

### Phase 6: Testing
Confidence to change code without fear.

- [ ] 22. Unit tests
- [ ] 23. Slice tests
- [ ] 24. Testcontainers
- [ ] 25. Security + race tests

### Phase 7: Production readiness
Run it, watch it and fix it in production.

- [ ] 26. Observability
- [ ] 27. Config + secrets (also: split DB roles into 3: an admin superuser, a non-superuser `orders_owner` for Flyway, and `orders_app`)
- [ ] 28. Container + runtime
- [ ] 29. CI pipeline

### Phase 8: Async + resilience
Talk to other systems without losing data or going down with them.

- [ ] 30. Domain events
- [ ] 31. Outbox pattern
- [ ] 32. Payment integration
- [ ] 33. Caching + capstone

## Log

- 2026-12-10: Plan agreed. Project generated and pushed. Visual project map created.
- 2026-12-12: Fixed the JDK (JRE 21 only, javac was 17) and the port conflict (DVWA on 8080). Roadmap tree created.
- 2026-12-12: Lesson 1 done: ping endpoint with injected Clock, secrets in .gitignore, check questions answered. Lesson 2 started.
- 2026-12-12: Lesson 2 done: validated `OrderProperties` (int, String, Duration), dev/prod profiles, env var override, `/api/orders/limits` with a response DTO. Lesson 3 started.
- 2026-12-13: Lesson 3 done: SLF4J logging and levels per profile, DevTools, safe logging rules, Actuator exposure, build info, management server on 127.0.0.1:8081 for every profile. Lesson 4 started.
- 2026-12-13: Lesson 4 done: conditions report, ProblemDetail via property, the override ladder (property, customizer, replace), feature flag with `@ConditionalOnBooleanProperty`, singleton scope and shared-state risks. Phase 1 complete.
- 2026-12-13: Lesson 5 done: purged the old native PostgreSQL 16; Postgres 18 in Docker Compose on 127.0.0.1:5432 with a named volume; credentials in a gitignored `.env` with fail-fast `${VAR:?}` and a committed `.env.example`; JDBC driver and HikariCP (lazy pool); Spring Boot Docker Compose support; DB health details in dev and a 503 when the DB is down. Lesson 6 next.
