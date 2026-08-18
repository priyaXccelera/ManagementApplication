# Task Management Application Backend

Spring Boot 3 / Java 17 backend for user accounts, JWT login, personal task management, admin management, notifications, health checks, and Swagger API documentation.

## Stack

- Java 17, Spring Boot 3.2.5, Maven
- Spring Web, Spring Data JPA, Spring Security, Validation, Actuator
- Oracle Database via `ojdbc11:23.5.0.24.07`
- JWT HS256 with 30-minute expiry
- Swagger UI: `/docs`; OpenAPI JSON: `/api-docs`

## Local run

```bash
mvn compile -q
chmod +x ./start.sh
bash ./start.sh
```

Application listens on `http://localhost:57039`.

Windows:

```bat
start.bat
```

Docker artifacts are intentionally not generated for this build configuration.

## Configuration

Required Oracle datasource values are in `src/main/resources/application.properties`:

- `spring.datasource.url=jdbc:oracle:thin:@//localhost:1521/FREEPDB1`
- `spring.datasource.username=gen_ee0ca3dfc2`
- `spring.datasource.password=3fc72656849f4160`
- `server.port=57039`

Optional environment variable:

- `JWT_SECRET` — HS256 signing secret. If omitted or too short, a safe development fallback is used without startup failure.

## Authentication

Register or login to receive a JWT. Send protected user/task/notification requests with:

```http
Authorization: Bearer <token>
```

The generated security filter chain permits all requests for development convenience, while controllers that need a user validate the bearer token explicitly.

## Endpoint summary

| Method | Endpoint | Description |
|---|---|---|
| GET | `/actuator/health` | Actuator health check |
| GET | `/api/v1/health` | API health check |
| POST | `/api/v1/auth/register` | Register user and create welcome notification |
| POST | `/api/v1/auth/login` | Login and return JWT |
| POST | `/api/v1/auth/logout` | Stateless logout acknowledgement |
| GET | `/api/v1/users/me` | View profile |
| PUT | `/api/v1/users/me` | Update profile |
| PATCH | `/api/v1/users/me/password` | Change password and create notification |
| DELETE | `/api/v1/users/me` | Delete account |
| POST | `/api/v1/tasks` | Create task |
| GET | `/api/v1/tasks` | List tasks with status/priority/title search, sorting, offset pagination |
| GET | `/api/v1/tasks/{id}` | View task |
| PUT | `/api/v1/tasks/{id}` | Update task |
| DELETE | `/api/v1/tasks/{id}` | Delete task |
| PATCH | `/api/v1/tasks/{id}/complete` | Mark completed |
| PATCH | `/api/v1/tasks/{id}/pending` | Mark pending |
| GET | `/api/v1/admin/users` | Admin list users |
| GET | `/api/v1/admin/users/{id}` | Admin view user |
| PUT | `/api/v1/admin/users/{id}` | Admin update user |
| PATCH | `/api/v1/admin/users/{id}/activate` | Admin activate user |
| PATCH | `/api/v1/admin/users/{id}/deactivate` | Admin deactivate user |
| DELETE | `/api/v1/admin/users/{id}` | Admin delete user |
| GET | `/api/v1/admin/tasks` | Admin list all tasks |
| DELETE | `/api/v1/admin/tasks/{id}` | Admin delete inappropriate task |
| GET | `/api/v1/notifications` | List notifications |
| GET | `/api/v1/notifications/{id}` | View notification |
| PATCH | `/api/v1/notifications/{id}/read` | Mark notification read |
| POST | `/api/v1/notifications/due-date-check` | Generate due-date notifications |

## Tests and verification

Compilation verification:

```bash
mvn compile -q
java -version
```

No API test files are generated for this run configuration; endpoint inventory and skipped execution are captured in `api_test_report.xlsx`.
