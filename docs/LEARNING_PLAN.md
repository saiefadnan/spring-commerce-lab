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

**Lesson 3: Logging + Actuator** (Phase 1: Foundations), in progress, started 2026-12-12.

Tasks (one small step at a time):

- [x] Step 1: add an SLF4J logger to `OrderLimitsController`
- [x] Step 2: log levels, and changing them per package and per profile
- [x] Side step: DevTools auto-restart
- [x] Step 3: parameterized logging, and never logging secrets
- [x] Step 4: Actuator endpoints: what exists vs what is exposed
- [x] Step 5: the `info` endpoint with build info
- [x] Step 6: a separate management port (prod only; known gap: dev and default still serve Actuator on 8080, revisit in Lesson 17)
- [ ] Check questions, then commit and push

Up next: **Lesson 4: Inside auto-configuration.**

## Full plan

### Phase 1: Foundations
Understand what Spring Boot does for you before adding more libraries.

- [x] 1. Bootstrap + first endpoint
- [x] 2. Profiles + typed config
- [ ] 3. Logging + Actuator ← **current**
- [ ] 4. Inside auto-configuration

### Phase 2: Domain + persistence
Store products, users and orders in PostgreSQL with the schema under version control.

- [ ] 5. PostgreSQL in Docker
- [ ] 6. Flyway migrations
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
- [ ] 27. Config + secrets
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
