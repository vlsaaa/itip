-- Выполните в DBeaver/psql после лаб. 4, если переходите к лаб. 5–6 на той же БД:
ALTER TABLE users ADD COLUMN IF NOT EXISTS password varchar(255);
ALTER TABLE users ADD COLUMN IF NOT EXISTS role varchar(255);
UPDATE users SET password = '{noop}', role = 'ROLE_USER' WHERE password IS NULL;
ALTER TABLE users ALTER COLUMN password SET NOT NULL;
ALTER TABLE users ALTER COLUMN role SET NOT NULL;
