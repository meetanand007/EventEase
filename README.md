# EventEase — Campus Event Operations Portal

EventEase is a full-stack campus event management application for coordinating venues, events, speakers, sessions, and attendee registrations. It is built with an Angular frontend, a Spring Boot REST API, and MySQL/MariaDB persistence.

> **Repository migration status:** This repository is being populated from the original EventEase project archive. The application source, database scripts, tests, and supporting documentation will be added in subsequent commits.

## What it does

- Manage venues, events, speakers, sessions, and attendee registrations.
- Schedule sessions while validating venue and speaker time conflicts.
- Enforce event date ranges and registration capacity rules.
- Let attendees view events, register, cancel, and rebook.
- Provide an administration dashboard and filtered registration exports.
- Expose REST APIs for the frontend and external API testing.

## Technology

| Layer | Technologies |
| --- | --- |
| Frontend | Angular 18, TypeScript, Angular Router, Reactive Forms, HttpClient, Bootstrap 5 |
| Backend | Java, Spring Boot 2.7, Spring Data JPA, Bean Validation |
| Database | MySQL 8 / MariaDB 11 |
| Testing & tooling | Maven, npm, Angular CLI, Postman |

## Planned repository layout

```text
EventEase/
├── backend/       # Spring Boot API and business logic
├── frontend/      # Angular application
├── db/            # Database initialization, schema, and sample data
├── docs/          # Architecture, ER diagram, setup and evidence
├── postman/       # API collection
├── scripts/       # API verification scripts
└── README.md
```

## Core workflows

1. Create venues and speakers.
2. Create an event with its date range and capacity policy.
3. Schedule sessions for an event, venue, and speaker.
4. Register attendees and enforce capacity.
5. Cancel or rebook registrations.
6. Review event activity and registration data from the dashboard.

## Business rules

- A venue cannot host overlapping sessions.
- A speaker cannot be assigned to overlapping sessions.
- Sessions must fall within the parent event's date range.
- Event date changes are rejected if they invalidate existing sessions.
- Active registrations cannot exceed the event capacity.
- Cancelled registrations no longer count toward active capacity.
- Deletion of referenced venues, speakers, or events is guarded.

## Local development

The complete setup instructions will be maintained in the project documentation and the backend/frontend subdirectories as those files are migrated.

At a high level, development requires:
- Java 11 or later and Maven
- Node.js and npm
- MySQL 8 or MariaDB 11

Configure database connection details and application credentials through environment variables or local, untracked configuration. Do not commit real credentials, production secrets, or shared demo passwords.

## API overview

The Spring Boot service exposes REST resources for:
- `/api/venues`
- `/api/events`
- `/api/speakers`
- `/api/sessions`
- `/api/registrations`
- `/api/dashboard/summary`

Additional endpoints support active-registration counts and registration cancellation.

## Security notes

- Use unique credentials for hosted environments.
- Require configured authentication outside local development.
- Serve hosted deployments over HTTPS and restrict allowed origins.
- Keep passwords, API keys, database credentials, and other secrets out of version control.

## Project status

The original project archive includes the Angular client, Spring Boot backend, SQL scripts, Postman collection, API test script, ER-diagram documentation, and supporting deliverables. These are being transferred into this repository in reviewable steps; deployment readiness will be assessed only after the source has been added and build/test checks have been run.
