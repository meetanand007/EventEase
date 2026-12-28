# EventEase deployment — free demo setup

This guide deploys the combined Angular + Spring Boot application as one Docker web service on Render and uses TiDB Cloud Starter as its MySQL-compatible database.

This is a **portfolio/demo deployment**, not a production SLA. Render's free web service sleeps after 15 minutes without traffic and can take about a minute to wake. The free instance has 512 MB RAM. TiDB Starter has a monthly free quota and may restrict new connections when that quota is exhausted.

## 1. Create the database

1. Create a free [TiDB Cloud Starter](https://tidbcloud.com/) instance.
2. Choose a nearby AWS region (Singapore is a reasonable first choice for Bengaluru).
3. Open the instance and select **Connect**. Choose a public endpoint and generate a database password.
4. Use the TiDB SQL editor or a MySQL client to create a fresh database:

```sql
CREATE DATABASE event_ops CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

5. Run `db/schema.sql` against that new `event_ops` database.
6. Run `db/sample-data.sql`, then optionally `db/bmsce-demo-data.sql`.

**Important:** `db/schema.sql` drops and recreates EventEase tables. Only run it against a new, empty database. Do not use it on a database containing records you need to keep.

## 2. Deploy the Render Blueprint

1. Sign in to [Render](https://render.com/).
2. Choose **New → Blueprint**.
3. Connect the public repository `meetanand007/EventEase` and select branch `main`.
4. Render detects the root `render.yaml`. Review the planned service: `eventease`, Docker runtime, Singapore region, Free plan.
5. When prompted for the `sync: false` environment variables, fill them in as described below. Do not commit secrets to GitHub.

### Database variables

Use the TiDB connection details from its **Connect** dialog:

- `DB_URL`: `jdbc:mysql://<HOST>:4000/event_ops?sslMode=VERIFY_IDENTITY&serverTimezone=UTC&characterEncoding=UTF-8`
- `DB_USERNAME`: the complete TiDB username, including its generated prefix
- `DB_PASSWORD`: the generated TiDB password

TiDB Cloud Starter requires TLS. The JDBC URL above enables certificate and hostname verification.

### Application login variables

Choose your own unique values:

- `PORTAL_USERNAME`: administrator username
- `PORTAL_PASSWORD`: unique password of at least 12 characters
- `PORTAL_STUDENT_USERNAME`: attendee username, different from the administrator
- `PORTAL_STUDENT_PASSWORD`: unique password of at least 12 characters

The Blueprint sets secure cookies, requires configured credentials, binds the server to the public interface, and derives the allowed browser origin from Render's own service URL. Do not reuse local demo passwords.

6. Click **Deploy Blueprint**. Render builds the Angular client and Spring Boot server from `Dockerfile.vercel`.
7. Wait for the service status to become **Live**, then open its `onrender.com` URL.

## 3. Verify the deployed app

Use the administrator credentials to sign in and verify:

- Dashboard and event/venue/speaker/session lists load.
- Creating and editing an event works.
- Registration export downloads a CSV.
- The attendee account can browse events, register, view bookings and cancel.
- Data remains after refreshing the page and after the service restarts.

Do not publish the demo link as production-ready until these checks pass.

## Free-tier behaviour and costs

- Render Free web services sleep after 15 minutes idle and take roughly one minute to wake. Free services have 750 included instance hours per workspace each month.
- TiDB Cloud Starter's free MySQL-compatible quota is 5 GiB row storage, 5 GiB columnar storage and 50 million Request Units per eligible instance per month. Usage beyond free quota can be restricted unless billing is enabled.
- Neither provider's free tier should be treated as a production uptime guarantee. Review current plan terms before adding a payment method or enabling paid usage.

## Troubleshooting

- **Database connection fails:** verify the TiDB host, port 4000, database name, full prefixed username, password, and TLS-enabled JDBC URL.
- **Schema validation fails:** ensure `db/schema.sql` was run on `event_ops` before the application starts.
- **Login fails at startup:** ensure both administrator credentials are set and the admin password has at least 12 characters. The attendee username must differ from the admin username.
- **Browser login or API requests are blocked:** check Render's service URL and confirm the Blueprint's self-referenced `PORTAL_ORIGINS` variable is present.
- **First request is slow:** this is expected after a free Render service has spun down.

For the alternative Vercel Container Runtime setup, see [VERCEL DEPLOYMENT.md](VERCEL%20DEPLOYMENT.md).
