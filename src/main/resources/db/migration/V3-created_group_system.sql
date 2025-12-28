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

    -- запрет "группа сама себе родитель"
    CONSTRAINT chk_groups_parent_not_self
    CHECK (parent_id IS NULL OR parent_id <> id)
    );

-- индексы
CREATE INDEX IF NOT EXISTS ix_groups_owner_id ON groups(owner_id);
CREATE INDEX IF NOT EXISTS ix_groups_parent_id ON groups(parent_id);

-- опционально: уникальность имени группы у одного владельца (case-insensitive)
CREATE UNIQUE INDEX IF NOT EXISTS ux_groups_owner_name_ci ON groups(owner_id, lower(name));
