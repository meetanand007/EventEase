# ER Diagram — EventEase

```mermaid
erDiagram
    VENUE ||--o{ SESSION : hosts
    SPEAKER ||--o{ SESSION : assigned
    EVENT ||--o{ SESSION : contains
    EVENT ||--o{ REGISTRATION : has
    VENUE { bigint venue_id PK varchar venue_code UK varchar venue_name int capacity }
    EVENT { bigint event_id PK varchar event_code UK varchar event_name date start_date date end_date int event_capacity }
    SPEAKER { bigint speaker_id PK varchar speaker_name varchar email UK varchar organisation }
    SESSION { bigint session_id PK bigint event_id FK bigint venue_id FK bigint speaker_id FK datetime start_date_time datetime end_date_time int session_capacity }
    REGISTRATION { bigint registration_id PK bigint event_id FK varchar attendee_name varchar attendee_email varchar registration_status }
```

## Relationships
- **EVENT 1 — many SESSION**: each session belongs to one event.
- **VENUE 1 — many SESSION**: a venue hosts sessions at different times.
- **SPEAKER 1 — many SESSION**: speakers may be assigned to multiple sessions.
- **EVENT 1 — many REGISTRATION**: attendees register for an event.

Foreign keys use `ON DELETE RESTRICT` to prevent orphaned records. Unique constraints protect event/venue identifiers and speaker email; checks enforce positive capacities and valid date/time ordering.
