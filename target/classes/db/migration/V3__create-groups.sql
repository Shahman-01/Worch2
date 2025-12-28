
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE IF NOT EXISTS groups (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    name varchar(255) NOT NULL,
    owner_id uuid NOT NULL,
    parent_id uuid NULL,
    created_at timestamptz NOT NULL DEFAULT now(),

    CONSTRAINT fk_groups_owner
    FOREIGN KEY (owner_id) REFERENCES users(id) ON DELETE RESTRICT,

    CONSTRAINT fk_groups_parent
    FOREIGN KEY (parent_id) REFERENCES groups(id) ON DELETE SET NULL,

    CONSTRAINT chk_groups_parent_not_self
    CHECK (parent_id IS NULL OR parent_id <> id),

    CONSTRAINT chk_groups_name_not_blank
    CHECK (length(btrim(name)) >= 3)
    );

CREATE UNIQUE INDEX IF NOT EXISTS ux_groups_owner_name_ci
    ON groups (owner_id, lower(name));

CREATE INDEX IF NOT EXISTS ix_groups_parent_id
    ON groups (parent_id);




CREATE TABLE IF NOT EXISTS group_users (
                                           id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    group_id uuid NOT NULL,
    user_id uuid NOT NULL,

    CONSTRAINT uq_group_users_group_user UNIQUE (group_id, user_id),

    CONSTRAINT fk_group_users_group
    FOREIGN KEY (group_id) REFERENCES groups(id) ON DELETE CASCADE,

    CONSTRAINT fk_group_users_user
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
    );

CREATE INDEX IF NOT EXISTS ix_group_users_user_id ON group_users (user_id);
CREATE INDEX IF NOT EXISTS ix_group_users_group_id ON group_users (group_id);
