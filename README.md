# Employee Management Security (sample)

This is a Spring Boot 2.7.12 project with JWT-based authentication and default test users.

## Quick start

1. Set your MySQL root password in `src/main/resources/application.yml` (replace `your_mysql_password_here`).
2. Create database `employee_db` or it will be created automatically because `createDatabaseIfNotExist=true`.
3. Build:
   ```
   mvn clean package -DskipTests
   ```
4. Run:
   ```
   java -jar target/employee-management-security-1.0.0.jar
   ```
5. Default test users (created automatically on startup):
   - `admin` / `admin123` (ROLE_ADMIN)
   - `user` / `user123` (ROLE_USER)

## Endpoints
- `POST /auth/login` -> `{ "username":"admin", "password":"admin123" }` returns `{ "token": "..." }`
- `POST /auth/register` -> create user
- `GET /employees` (requires Authorization: Bearer <token>)
