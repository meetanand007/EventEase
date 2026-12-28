-- Example only: replace CHANGE_ME with a unique local development password.
-- Run as a MySQL administrator after db/init.sql.
CREATE USER IF NOT EXISTS 'eventuser'@'localhost' IDENTIFIED BY 'CHANGE_ME';
GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, ALTER, INDEX, REFERENCES
  ON event_ops.* TO 'eventuser'@'localhost';
FLUSH PRIVILEGES;

-- Set DB_USERNAME=eventuser and DB_PASSWORD to the same password in your shell.
-- Do not use this example password or a shared demo password in production.
