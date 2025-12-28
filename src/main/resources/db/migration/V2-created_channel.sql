CREATE TABLE IF NOT EXISTS channel(
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    is_private boolean NOT NULL DEFAULT false,
    password_hash VARCHAR(255),
    age_restricted boolean NOT NULL DEFAULT false,
    owner_id uuid NOT NULL,
    created_at timestamptz NOT NULL DEFAULT now(),

    CONSTRAINT fk_channel_owner
    FOREIGN KEY (owner_id) REFERENCES users(id) ON DELETE RESTRICT,

    CONSTRAINT chk_channel_password_private
    CHECK ((is_private = true  AND password_hash IS NOT NULL AND length(btrim(password_hash)) > 0)
    OR (is_private = false AND password_hash IS NULL)),

    CONSTRAINT chk_name_channel_not_blank
    CHECK(length(btrim(name)) >= 3)

    );


CREATE UNIQUE INDEX IF NOT EXISTS ux_channel_owner_name_ci ON channel (owner_id, lower(name));