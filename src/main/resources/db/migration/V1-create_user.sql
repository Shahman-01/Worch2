
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE IF NOT EXISTS users(
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    phone VARCHAR(16) UNIQUE NOT NULL,
    first_name VARCHAR(30) NOT NULL,
    last_name VARCHAR(150) NOT NULL,
    image_url text,
    birthday date NOT NULL,
    language VARCHAR(10) NOT NULL,
    created_at timestamptz NOT NULL DEFAULT now(),


    CONSTRAINT chk_users_phone_e164
    CHECK (phone ~ '^\+[1-9][0-9]{7,14}$'),

    CONSTRAINT chk_users_language_allowed
    CHECK (language IN ('en','ru','de','fr','es','en-US','en-GB','ru-RU')),

    CONSTRAINT chk_users_first_name_not_blank
    CHECK (length(btrim(first_name)) > 0),

    CONSTRAINT chk_users_last_name_not_blank
    CHECK (length(btrim(last_name)) > 0),

    CONSTRAINT chk_users_birthday_valid
    CHECK (birthday BETWEEN DATE '1900-01-01' AND CURRENT_DATE)

    );



