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

**Lesson 12: Pagination + OpenAPI** (Phase 3: API design)

- [x] Step 1: `GET /api/v1/products` returning a page (`Pageable`, `Page`) mapped to DTOs and wrapped in a generic `web/PageResponse<T>` record (no raw `Page` in JSON)
- [x] Step 2: default sort by `sku` (`@PageableDefault` silently sets size 10 unless given), `max-page-size=100`, sort allow-list with `InvalidSortException` (400; stops leaking hidden fields through ordering), and `sku` as a tie-breaker in the service
- [ ] Step 3: filtering (name contains, price range) ← **current**
- [ ] Step 4: springdoc OpenAPI with Swagger UI in dev only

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
- [x] 8. Service layer

### Phase 3: API design
A clean, predictable HTTP API that never leaks internals.

- [x] 9. DTOs + mapping
- [x] 10. Validation
- [x] 11. Error handling (ProblemDetail)
- [ ] 12. Pagination + OpenAPI ← **current**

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
- 2026-12-30: Lesson 8 done: `ProductService` between controllers and repositories (injected dependencies `private final`); `@Transactional` with managed entities, snapshots and dirty checking (no explicit `save`, UPDATE flushed at commit); `reserveAll` with all-or-nothing rollback, auto-flush before queries, and sent-is-not-committed; detached entities lose changes without a transaction; `readOnly = true` for queries, and the silent no-write bug when it lands on a write method (it slipped into a commit and was fixed). Lesson 9 next.
- 2026-12-31: Lesson 9 done: `ProductResponse` output DTO with a `from(Product)` mapper (no id, version or raw stock); `GET /api/v1/products/{sku}`; error responses hide the stack trace and message (`spring.web.error.*`); `CreateProductRequest` input DTO and `POST /api/v1/products` returning 201 with a `Location` header; mass assignment verified blocked in the DB (`id`, `version`, `createdAt` ignored); duplicate sku throws `IllegalStateException` (500 for now, 409 in Lesson 11); breaking versus non-breaking API changes and `/api/v2`; the service returns entities and the controller maps them; lazy loading and `LazyInitializationException` with open-in-view off previewed. Lesson 10 next.
- 2027-01-02: Lesson 10 done: Bean Validation on `CreateProductRequest` with `@Valid` in the controller; `@NotBlank` for text, `@NotNull` for numbers (other constraints skip null), `@Size` matching the column lengths, `@Positive`/`@PositiveOrZero`, `@Pattern` with a custom message for the sku format; every failed field is reported at once (`MethodArgumentNotValidException`, seen via `ExceptionHandlerExceptionResolver` DEBUG in dev); three layers (DTO, domain, DB constraints) and why `@Version` cannot stop duplicate INSERTs; Jackson 3 rejects a missing primitive by default (`FAIL_ON_NULL_FOR_PRIMITIVES`), so required numbers use wrapper types plus `@NotNull` to get a named field error. Lesson 11 next.
- 2027-01-02: Lesson 11 done: `web/GlobalExceptionHandler` (`@RestControllerAdvice` extending `ResponseEntityExceptionHandler`, so Boot's built-in ProblemDetail handler backs off); own exceptions only (`ProductNotFoundException` 404, `DuplicateSkuException` 409), never generic `IllegalArgumentException`/`IllegalStateException`; `DataIntegrityViolationException` 409 with a fixed message and the real cause in a WARN log; `handleMethodArgumentNotValid` override adds an `errors` list of `FieldViolation(field, message)` without rejected values; catch-all `Exception` handler returns a generic 500 and logs the stack trace at ERROR. Rule: send `ex.getMessage()` only for exceptions whose message we wrote. A short faster-pace experiment was reverted at the user's request. Lesson 12 next.
