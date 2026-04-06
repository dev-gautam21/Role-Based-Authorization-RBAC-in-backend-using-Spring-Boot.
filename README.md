# SecureAuth Core Service

## Description
A comprehensive backend authentication microservice designed to implement secure role-based access handling via Spring Security. It features its own embedded database context to simulate secure user credentials retrieval and token-less session verification.

## Core Setup
- **Framework:** Spring Boot 3
- **Language:** Java 17
- **Database:** Internal JDBC H2 node
- **Security:** Spring Security filters

## Endpoints

- `/api/public/**` : Accessible to all traffic
- `/api/user/**` : Requires standard operator authentication
- `/api/admin/**` : Restricted strictly to Sysadmin level

## Startup

```bash
mvn spring-boot:run
```

- Local testing DB config:
  - URL: `jdbc:h2:mem:securedb`
  - User: `dbadmin`
  - Pass: `dbpass`

## Default Accounts:
- `operator01` (User level) / pass: `user123`
- `sysadmin` (Admin level) / pass: `admin123`
- `guest_account` (User level) / pass: `user123`
