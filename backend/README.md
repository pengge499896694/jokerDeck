# Codex Edu Backend

Spring Boot backend for the Codex learning platform.

## Endpoints

- `GET /api/health`
- `POST /api/auth/login`
- `POST /api/auth/register`
- `GET /api/public/home`
- `GET /api/users`
- `POST /api/users`
- `PUT /api/users/{id}`
- `PATCH /api/users/{id}/role`
- `PATCH /api/users/{id}/status?status=启用`
- `GET /api/roles`
- `POST /api/roles`
- `GET /api/permissions`
- `GET /api/membership/plans`
- `GET /api/membership/codes`
- `POST /api/membership/codes`
- `POST /api/membership/redeem`
- `GET /api/levels`

All endpoints return:

```json
{
  "code": 0,
  "message": "success",
  "data": {}
}
```

## Run

Use Java 17 and Maven:

```bash
mvn spring-boot:run
```

MySQL defaults:

- host: `localhost`
- port: `3306`
- database: `codexedu`
- username: `root`
- password: `root`

Override with environment variables:

```bash
MYSQL_HOST=localhost MYSQL_PORT=3306 MYSQL_DATABASE=codexedu MYSQL_USERNAME=root MYSQL_PASSWORD=your_password mvn spring-boot:run
```
