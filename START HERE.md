# EventEase — quick start

The project has three parts: MySQL stores records, Spring Boot exposes the REST API, and Angular provides the browser interface. Starting Angular alone does not start the database or API.

## 1. Prepare MySQL

Install and start MySQL 8 or MariaDB 11. For a **new development database**, run these scripts in MySQL Workbench or the MySQL CLI:

1. `db/init.sql` — creates the `event_ops` database.
2. `db/schema.sql` — creates the application tables.
3. `db/sample-data.sql` — inserts fictional demo records.

Optionally run `db/bmsce-demo-data.sql` for additional fictional campus examples.

**Warning:** `schema.sql` drops and recreates the project's tables. Use it only on a disposable development database. Do not run it against a database containing records you need.

Create a local database user with a unique password and configure `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` for the backend. The SQL initializer intentionally does not create a user with a committed default password.

## 2. Start the API

Install Java 11+ and Maven. From the `backend/` folder:

```bash
mvn spring-boot:run
```

The API listens on `http://localhost:8080/api`. Keep this terminal open.

## 3. Start the Angular portal

Install Node.js 20+ and npm. From the `frontend/` folder:

```bash
npm install
npm start
```

Open [http://localhost:4200](http://localhost:4200). Keep the frontend terminal open.

On Windows, `START BACKEND.bat` and `START PORTAL.bat` provide shortcuts for these steps.

## 4. Sign in

The local demo credentials are configured by the backend's development defaults. They are for local-only testing and must never be exposed on a public network. For hosted deployments, set unique `PORTAL_USERNAME` and `PORTAL_PASSWORD` values (12+ characters), set `PORTAL_REQUIRE_CONFIGURED_AUTH=true`, enable secure cookies, and restrict allowed origins.

## Demo checklist

1. Open the management dashboard.
2. Review Events, Venues, Speakers, Sessions, and Registrations.
3. Sign in as an attendee and browse published events.
4. Open an event timetable, register, review the booking, and test cancellation.
5. Explain the flow: Angular UI → Spring Boot API → MySQL database.

All sample names, events, and contact details are fictional.
