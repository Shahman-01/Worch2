
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE IF NOT EXISTS channels (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    name varchar(255) NOT NULL,
    description varchar(500),
    is_private boolean NOT NULL DEFAULT false,
    password varchar(255),
    age_restricted boolean NOT NULL DEFAULT false,
    owner_id uuid NOT NULL,
    created_at timestamptz NOT NULL DEFAULT now(),

    CONSTRAINT fk_channels_owner
    FOREIGN KEY (owner_id) REFERENCES users(id) ON DELETE RESTRICT,

    CONSTRAINT chk_channels_password_private
    CHECK (
    (is_private = true AND password IS NOT NULL AND length(btrim(password)) > 0)
    OR (is_private = false AND password IS NULL)
    ),

    CONSTRAINT chk_channels_name_not_blank
    CHECK (length(btrim(name)) >= 3)
    );

-- уникальность имени канала у одного владельца (case-insensitive)
CREATE UNIQUE INDEX IF NOT EXISTS ux_channels_owner_name_ci
    ON channels (owner_id, lower(name));
