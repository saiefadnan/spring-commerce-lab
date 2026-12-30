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

**Lesson 8: Service layer + transactions** (Phase 2: Domain + persistence)

- [x] Step 1: the three layers (controller, service, repository) and a first `ProductService.reserveStock` (injected dependencies are `private final`)
- [x] Step 2: `@Transactional`: one unit of work, managed entities and dirty checking (no explicit `save`; the UPDATE is flushed at commit)
- [x] Step 3: rollback: an exception halfway through undoes every write (auto-flush before queries; sent is not committed; no transaction means detached entities and lost changes)
- [ ] Step 4: read-only transactions for queries ← **current**

Up next after that: **Lesson 9: DTOs + mapping** (Phase 3: API design).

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
- [x] 6. Flyway migrations
- [x] 7. JPA entities + repositories
- [ ] 8. Service layer ← **current**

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
- 2026-12-15: Lesson 6 done: Flyway V1-V3 (products table, widened name, grants); immutable migrations and the checksum guard (plus a DevTools trap with a half-written V2); startup fails fast on a bad DB password; least privilege with `orders_app` for the app and `orders` for Flyway only; `pg_isready` healthcheck with `up --wait` for cold starts; Flyway safety switches pinned in the base config. Lesson 7 next.
- 2026-12-29: Lesson 7 done: Spring Data JPA with `ddl-auto=validate` (Flyway builds, Hibernate checks); `Product` entity with private fields, getters and no setters; `ProductRepository` with `findBySku` and an idempotent dev-only seeder; SQL and bind logging in dev; `open-in-view` off; optimistic locking via `V4` and `@Version`, proven with a throwaway two-copy demo; `decreaseStock` guards (`IllegalArgumentException` for bad input, `IllegalStateException` for insufficient stock); always use the return value of `save` (merge returns a new copy). Lesson 8 next.
