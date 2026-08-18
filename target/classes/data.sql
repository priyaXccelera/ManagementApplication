-- Oracle-compatible idempotent seed examples. spring.sql.init.mode=never keeps startup safe unless explicitly enabled.
MERGE INTO APP_USERS u USING (SELECT 'admin@example.com' EMAIL FROM dual) s ON (u.EMAIL = s.EMAIL)
WHEN NOT MATCHED THEN INSERT (NAME, EMAIL, PASSWORD_HASH, ROLE, ACTIVE, CREATED_AT, UPDATED_AT) VALUES ('Admin User', 'admin@example.com', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi06kE6DSnweHZmU1dLGk8mMto/eI7i', 'ADMIN', 1, SYSTIMESTAMP, SYSTIMESTAMP);
MERGE INTO APP_USERS u USING (SELECT 'user@example.com' EMAIL FROM dual) s ON (u.EMAIL = s.EMAIL)
WHEN NOT MATCHED THEN INSERT (NAME, EMAIL, PASSWORD_HASH, ROLE, ACTIVE, CREATED_AT, UPDATED_AT) VALUES ('Demo User', 'user@example.com', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi06kE6DSnweHZmU1dLGk8mMto/eI7i', 'USER', 1, SYSTIMESTAMP, SYSTIMESTAMP);
