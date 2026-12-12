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

**Lesson 1: Bootstrap + first endpoint** (Phase 1: Foundations), in progress, started 2026-12-10.

Tasks:

- [x] Generate the project on start.spring.io (Maven, Java 21, Boot 4.2.0; Web, Validation, Actuator)
- [x] `git init`, first commit, push to GitHub
- [x] Install JDK 21 (`openjdk-21-jdk`) and set it as the default `javac`
- [x] Free port 8080 (stop the `lab-dvwa` container)
- [x] Write `config/TimeConfig.java` and `ping/PingController.java`
- [x] Fix `TimeConfig.clock()`: a `@Bean` method must not be `private`
- [x] Run the app (started 2026-12-12)
- [ ] `curl localhost:8080/api/ping` and `curl localhost:8080/actuator/health`
- [x] Answer the 3 questions (taught 2026-12-12, all answered correctly):
  1. Why inject `Clock` instead of calling `Instant.now()` directly?
  2. Why is constructor injection better than `@Autowired` on a field?
  3. Why does `/actuator/health` work with no code?
- [x] Add the secrets rules to `.gitignore`
- [ ] Commit and push

Up next: **Lesson 2: Profiles + typed config.**

## Full plan

### Phase 1: Foundations
Understand what Spring Boot does for you before adding more libraries.

- [ ] 1. Bootstrap + first endpoint ← **current**
- [ ] 2. Profiles + typed config
- [ ] 3. Logging + Actuator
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
