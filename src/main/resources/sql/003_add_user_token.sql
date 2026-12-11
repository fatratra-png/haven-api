-- SHA-256 (hex) of the user's API token; the raw token is only returned once at creation.
ALTER TABLE users ADD COLUMN IF NOT EXISTS token_hash CHAR(64) UNIQUE;
