# AUT: Test Data Portal

Application Under Test for the SDET automation framework. Spring Boot 3 (Java 21) app with:
- A server-rendered UI (Thymeleaf) under `/ui/records` — exercised by Playwright tests
- A REST API under `/api/records` (JWT-protected) — exercised by REST Assured tests
- A MySQL-backed persistence layer — exercised by direct DB validation tests

## Run locally (H2, zero setup)

```bash
mvn spring-boot:run
```

Runs with the `local` profile by default (in-memory H2 in MySQL-compatibility mode — no MySQL
install required). Visit http://localhost:8080.

## Run against real MySQL

1. Create a MySQL 8.x instance (locally, Docker, or RDS).
2. Set environment variables (or edit `application-mysql.yml`):
   ```bash
   export DB_HOST=localhost
   export DB_PORT=3306
   export DB_NAME=testdataportal
   export DB_USER=root
   export DB_PASSWORD=yourpassword
   ```
3. Run:
   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=mysql
   ```

## Seeded test users

| username | password    | role   |
|----------|-------------|--------|
| admin    | Admin@123   | ADMIN  |
| tester   | Tester@123  | TESTER |

## Key endpoints

- `POST /api/auth/login` — `{ "username": "...", "password": "..." }` → returns JWT
- `GET /api/records` — list (filters: `?status=PENDING`, `?search=keyword`)
- `POST /api/records` — create (requires `Authorization: Bearer <token>`)
- `PUT /api/records/{id}` — update (requires auth)
- `DELETE /api/records/{id}` — delete (requires auth)
- `GET /ui/records` — UI list page (Playwright target)

## Verify the build

This was written and reviewed in a sandbox without access to Maven Central, so the real
compile/run check happens on your machine:

```bash
mvn clean compile
mvn spring-boot:run
```

If `mvn compile` fails, check the error message and Java version (`java -version` must show 21)
before assuming the code is wrong — paste me the error and I'll fix it.
