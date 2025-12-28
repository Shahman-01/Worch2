CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE IF NOT EXISTS expert_applications (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id uuid NOT NULL UNIQUE,
    motivation varchar(700) NOT NULL,
    status varchar(11) NOT NULL DEFAULT 'NEW',
    submitted_at timestamptz NOT NULL DEFAULT now(),

    CONSTRAINT fk_expert_application_user
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE RESTRICT,

    CONSTRAINT chk_expert_applications_motivation_not_blank
    CHECK (length(btrim(motivation)) >= 1),

    CONSTRAINT chk_expert_applications_status
    CHECK (status IN ('NEW','APPROVED','REJECTED','IN_PROGRESS'))
    );

CREATE TABLE IF NOT EXISTS expert_profiles (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id uuid NOT NULL UNIQUE,
    is_incognito boolean NOT NULL DEFAULT false,
    price int NOT NULL,
    rating numeric(2,1) NOT NULL DEFAULT 0.0,

    CONSTRAINT fk_expert_profiles_user
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE RESTRICT,

    CONSTRAINT chk_expert_profiles_price
    CHECK (price >= 1),

    CONSTRAINT chk_expert_profiles_rating
    CHECK (rating BETWEEN 0.0 AND 5.0)
    );

CREATE INDEX IF NOT EXISTS ix_expert_applications_status
    ON expert_applications(status);
