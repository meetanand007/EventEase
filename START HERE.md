# EventEase — quick start

EventEase has three main parts: MySQL stores the records, Spring Boot serves them through a REST API, and Angular provides the browser interface. Starting the Angular page alone does not start the database or API.

## 1. Prepare the database

1. Start a local MySQL Server instance.
2. Create a dedicated database and application user.
3. Apply the SQL files in the `db/` directory to a new, empty development database.
4. Review each SQL script before running it. In particular, schema initialization scripts may drop and recreate tables; never run them against data you need to keep.

## 2. Start the backend

Install Java 11 or later and Maven. Configure the datasource and application credentials through environment variables or an untracked local configuration file. From the `backend` directory, run:

```bash
mvn spring-boot:run
```

The API is expected at `http://localhost:8080/api`.

## 3. Start the frontend

Install Node.js and npm. From the `frontend` directory, run:

```bash
npm install
npm start
```

Open `http://localhost:4200`.

## Demo checklist

- Confirm the database is running and contains the expected tables.
- Start the Spring Boot API and check that it connects to the database.
- Start Angular and sign in using credentials configured for your local environment.
- Review the dashboard, events, venues, speakers, sessions, and registrations.
- Test create/update/cancel flows and verify that the data persists.

Do not publish demo passwords or reuse local credentials in a hosted environment. Use unique credentials, HTTPS, and a managed identity provider before handling real attendee data.
