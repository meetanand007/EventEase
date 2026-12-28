# EventEase BMSCE portal guide

## Local demo

1. Start MySQL Server.
2. Run `db/init.sql`, `db/schema.sql`, then `db/bmsce-demo-data.sql` in a new development database.
3. Start the backend from `backend/` with `mvn spring-boot:run`.
4. Start Angular from `frontend/` with `npm install` and `npm start`.
5. Open `http://localhost:4200`.

The attendee workspace supports published-event discovery, timetables, registration history, and cancellation. The management workspace supports operational administration. Demo records are fictional and do not represent verified BMSCE schedules or real student data.

## Authentication

Local demo defaults are intended only for local development. Override them with `PORTAL_USERNAME`, `PORTAL_PASSWORD`, `PORTAL_STUDENT_USERNAME`, and `PORTAL_STUDENT_PASSWORD`. For deployment, require configured credentials, use HTTPS secure cookies, restrict `PORTAL_ORIGINS`, and never expose demo passwords on a public network.
