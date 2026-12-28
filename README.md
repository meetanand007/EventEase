# EventEase — Campus Event Operations Portal

[![EventEase CI](https://github.com/meetanand007/EventEase/actions/workflows/ci.yml/badge.svg)](https://github.com/meetanand007/EventEase/actions/workflows/ci.yml)

EventEase is a full-stack campus event management system with an Angular 18 client, Spring Boot REST API, and MySQL-compatible persistence. It provides separate management and attendee workspaces for publishing campus events, coordinating schedules, and handling registrations.

**Live website:** [https://eventease-o4eo.onrender.com](https://eventease-o4eo.onrender.com) · **Hosting:** Render (Docker) · **Database:** TiDB Cloud.

The latest Render deployment completed successfully and the application starts on the hosted service. CI also passes the frontend build, backend tests, and Docker image build. Full production login, event registration, and booking journeys have not yet been verified end to end; the live app is still undergoing functional QA.

## Product capabilities

### Management workspace
- Dashboard summaries for events, venues, speakers, sessions, and registrations.
- Create, search, update, and manage venues, events, speakers, sessions, and attendee registrations.
- Export filtered registration data as CSV.
- Enforce scheduling and capacity rules at the service layer.

### Attendee workspace
- Sign in to an attendee workspace.
- Browse published upcoming events and today's event feed.
- View event timetables with venue and speaker details.
- Register for an event, review personal bookings, cancel, and rebook.
- Prevent duplicate active bookings and enforce event capacity.

## Business rules

- A venue cannot host overlapping sessions.
- A speaker cannot be assigned to overlapping sessions.
- A session must fall within its parent event's date range.
- Active registrations cannot exceed event capacity; cancelled bookings do not count.
- Referenced venues, speakers, and events cannot be deleted while dependent records exist.
- Attendee registrations are scoped to the signed-in attendee identity.

## Technology

| Layer | Technologies |
| --- | --- |
| Frontend | Angular 18, TypeScript, Angular Router, Reactive Forms, Bootstrap 5 |
| Backend | Java 11+, Spring Boot 2.7, Spring Data JPA, Bean Validation |
| Database | MySQL 8 / MariaDB 11 |
| Testing & tooling | JUnit 5, Mockito, Maven, npm, Angular CLI, Postman |
| Deployment | Multi-stage Docker build, Render, TiDB Cloud |

## Repository structure

```text
EventEase/
├── backend/                 # Spring Boot API, domain model, services and tests
├── frontend/                # Angular application
├── db/                      # Database initialization, schema and demo data
├── docs/                    # Architecture and ER diagram documentation
├── postman/                 # API collection
├── scripts/                 # API test and helper scripts
├── Dockerfile.vercel        # Container build used by the Render Blueprint
├── VERCEL DEPLOYMENT.md     # Hosted deployment guide
├── BMSCE PORTAL GUIDE.md    # Campus demo guide
└── README.md
```

## Local development

Requirements: Java 11 or later, Maven, Node.js 20+, npm, and MySQL 8 or MariaDB 11.

### 1. Create the database

On a new development database, run these scripts in order:

1. `db/init.sql`
2. `db/schema.sql`
3. `db/sample-data.sql`

The schema script drops and recreates the project's tables. **Do not run it against a database containing records you need to keep.**

Provision a local database user and configure credentials with environment variables or an untracked local properties file. The backend expects the database to exist before startup.

### 2. Start the backend

From `backend/`:

```bash
mvn spring-boot:run
```

The API listens on port 8080 by default.

### 3. Start the frontend

From `frontend/`:

```bash
npm install
npm start
```

Open [http://localhost:4200](http://localhost:4200). Keep both servers running while using the application.

For a more detailed walkthrough, see [START HERE.md](START%20HERE.md).

## Authentication and configuration

The local demo configuration is for development only. Configure unique credentials before exposing the application to a network.

| Variable | Purpose |
| --- | --- |
| `DB_URL` | JDBC URL for the MySQL-compatible database |
| `DB_USERNAME`, `DB_PASSWORD` | Database credentials |
| `PORTAL_USERNAME`, `PORTAL_PASSWORD` | Administrator credentials |
| `PORTAL_REQUIRE_CONFIGURED_AUTH` | Require non-default configured credentials |
| `PORTAL_STUDENT_USERNAME`, `PORTAL_STUDENT_PASSWORD` | Optional attendee demo identity |
| `PORTAL_STUDENT_NAME`, `PORTAL_STUDENT_EMAIL` | Attendee display profile |
| `PORTAL_SECURE_COOKIE` | Enable secure session cookies behind HTTPS |
| `PORTAL_ORIGINS` | Comma-separated allowed browser origins |

The backend uses HttpOnly session cookies, server-side session records, role-aware API access, and request-header checks for state-changing requests. This is a student/demo application; use a managed identity provider and conduct a security/privacy review before handling real student records.

## API overview

- `/api/auth` — sign-in, current session, and sign-out
- `/api/dashboard/summary` — dashboard metrics
- `/api/events`, `/api/venues`, `/api/speakers`, `/api/sessions` — management resources
- `/api/registrations` — registration management and CSV export
- `/api/attendee` — attendee profile, events, timetable, and personal registrations
- `/api/event-feed/today` and `/api/event-feed/upcoming` — date-based event feeds

## Tests and deployment

- Backend regression tests: `mvn -f backend/pom.xml test`
- Frontend production build: `cd frontend && npm install && npm run build`
- GitHub Actions workflow: `.github/workflows/ci.yml`
- Free Render + TiDB deployment: [DEPLOYMENT.md](DEPLOYMENT.md)
- Alternative Vercel Container Runtime setup: [VERCEL DEPLOYMENT.md](VERCEL%20DEPLOYMENT.md)

The Render deployment is live and the CI workflow validates frontend/backend builds and the Docker image. Public availability and the full authenticated user journeys are separate checks: live authentication, event creation, attendee registration, cancellation, and rebooking still require end-to-end verification.

## Project status

The repository now contains the Angular management and attendee screens, Spring Boot API layers, persistence model, scheduling and registration services, SQL schema and fictional demo datasets, Postman collection, backend regression tests, a Java Swing today-events companion, Windows startup helpers, ER diagram, and deployment documentation. Supplemental UI screenshots and presentation/report deliverables from the original archive are intentionally not included in this source repository. The Render deployment is configured with a hosted database; live sign-in and attendee booking verification remain outstanding.


## Live smoke checks

The `EventEase live smoke tests` workflow checks the deployed Render service on a six-hour schedule and can also be run manually from GitHub Actions. It verifies the homepage and SPA routes, confirms unauthenticated API access is rejected, checks that invalid credentials are rejected, and verifies that state-changing requests without the portal request header are blocked. These checks do not replace authenticated end-to-end booking tests with real test accounts.

## Related project

- [Opesora — Student Finance Companion](https://github.com/meetanand007/opesora) · [Live website](https://opesora.vercel.app)
