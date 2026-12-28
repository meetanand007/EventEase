# Deploy EventEase on Vercel

EventEase combines an Angular frontend and a Spring Boot REST API in one container, so the browser application and API share an HTTPS origin. A hosted MySQL-compatible database is required; a database running on your laptop cannot be reached by Vercel.

## Prepare the database

1. Provision a hosted MySQL 8 / MariaDB-compatible database and enable TLS.
2. Create a new, empty `event_ops` database.
3. Run `db/schema.sql`, then `db/sample-data.sql`. Optionally run `db/bmsce-demo-data.sql` for the fictional campus demo dataset.
4. Create a dedicated database user with permission to read/write project tables and create the portal session table.

The schema script drops and recreates project tables. Never run it against a database containing records you need to keep.

## Configure Vercel

Import the repository root and use the `Dockerfile.vercel` container configuration. Container deployment support and availability may vary by Vercel plan/region; confirm current platform support before relying on it.

Set these environment variables in Vercel (do not commit their values):

- `DB_URL`: JDBC MySQL URL with TLS enabled
- `DB_USERNAME` and `DB_PASSWORD`: dedicated database credentials
- `PORTAL_USERNAME` and `PORTAL_PASSWORD`: unique administrator credentials; password must be at least 12 characters
- `PORTAL_REQUIRE_CONFIGURED_AUTH=true`
- `PORTAL_SECURE_COOKIE=true`
- `PORTAL_ORIGINS`: exact deployed origin(s)

Redeploy after setting the variables. Verify login, attendee registration, capacity enforcement, cancellation, and database persistence on the deployed URL.

## Security scope

The demo supports a configured administrator and attendee identity. It is not a substitute for a production identity provider, per-user account management, privacy review, or security assessment before handling real student data.
