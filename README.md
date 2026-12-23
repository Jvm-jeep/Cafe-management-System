# Bean & Bloom — Cafe Management System

A full-stack cafe ordering and management learning project with an Angular storefront and a Spring Boot REST API backed by MySQL.

## Project layout

- `Cafe-Management-system-main/frontend` — Angular 15 application.
- `Cafe-Management-system-main/api` — Spring Boot 2.7 API and JDBC services.

## Requirements

- Node.js 18 and npm
- Java 17 and Maven 3.8+
- MySQL 8+

## Configure the database

Create a local MySQL database and configure the environment variables from `api/.env.example` in your shell or IDE run configuration:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `CORS_ORIGINS` (defaults to `http://localhost:4200`)
- `DDL_AUTO` (defaults to `validate`)

The repository does not yet include a verified schema migration. The existing JDBC services expect the legacy CUSTOMER, PRODUCT, CATEGORY, CART and ITEM table/column contract. Use a disposable local database until that schema has been recovered and reviewed.

## Start the API

```bash
cd Cafe-Management-system-main/api
mvn spring-boot:run
```

The API listens on port 8080.

## Start the frontend

In another terminal:

```bash
cd Cafe-Management-system-main/frontend
npm install
npm start
```

Open `http://localhost:4200`.

For production, replace the API URL in `frontend/src/environments/environment.prod.ts` with the deployed HTTPS API origin and set `CORS_ORIGINS` to the exact frontend origin.

## Security and known limitations

- Database credentials are read from environment variables; never commit real credentials.
- CORS is restricted to the configured frontend origin rather than allowing every website.
- Login credentials are sent in a POST body rather than a URL path, but the legacy database still stores passwords in plaintext. Do not use real customer passwords or deploy this application publicly until password hashing, authentication/session management, authorization, and a schema migration are implemented.
- Some legacy CRUD operations and data exposure paths still require a full SQL-injection and privacy review before production use.
- Product, cart and customer workflows are demo functionality and have not been verified against a recovered production database.

## Automated checks

GitHub Actions builds the Angular frontend and runs the Spring Boot test suite. The API context test mocks database-backed services, so it verifies Spring wiring without claiming a live MySQL integration test.
