CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE IF NOT EXISTS stacks (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    title varchar(255) NOT NULL,
    description varchar(1500) NOT NULL,
    creator_id uuid NOT NULL,
    is_quiz boolean NOT NULL DEFAULT false,
    published boolean NOT NULL DEFAULT false,
    created_at timestamptz NOT NULL DEFAULT now(),

    CONSTRAINT fk_stacks_creator
    FOREIGN KEY (creator_id) REFERENCES users(id) ON DELETE RESTRICT,

    CONSTRAINT chk_stacks_title_not_blank
    CHECK (length(btrim(title)) >= 3),

    CONSTRAINT chk_stacks_description_not_blank
    CHECK (length(btrim(description)) >= 1)
    );

CREATE TABLE IF NOT EXISTS stack_items (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    stack_id uuid NOT NULL,
    choice_id uuid NOT NULL,
    position int NOT NULL,

    CONSTRAINT fk_stack_items_stack
    FOREIGN KEY (stack_id) REFERENCES stacks(id) ON DELETE CASCADE,

    CONSTRAINT fk_stack_items_choice
    FOREIGN KEY (choice_id) REFERENCES choices(id) ON DELETE RESTRICT,

    CONSTRAINT chk_stack_items_position_positive
    CHECK (position >= 1),

    CONSTRAINT uq_stack_items_stack_position
    UNIQUE (stack_id, position),

    -- (опционально, но часто нужно) запретить один и тот же choice дважды в одном стеке
    CONSTRAINT uq_stack_items_stack_choice
    UNIQUE (stack_id, choice_id)
    );


