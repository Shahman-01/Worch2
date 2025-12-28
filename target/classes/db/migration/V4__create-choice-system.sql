CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE IF NOT EXISTS choices (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    creator_id uuid NOT NULL,
    channel_id uuid NULL,
    title varchar(400) NOT NULL,
    description varchar(1500) NOT NULL,
    image_url text NULL,
    is_personal boolean NOT NULL DEFAULT FALSE,
    status varchar(8) NOT NULL DEFAULT 'ACTIVE',
    deadline timestamptz NOT NULL,
    created_at timestamptz NOT NULL DEFAULT now(),

    CONSTRAINT fk_choices_creator
    FOREIGN KEY (creator_id) REFERENCES users(id) ON DELETE RESTRICT,

    CONSTRAINT fk_choices_channel
    FOREIGN KEY (channel_id) REFERENCES channels(id) ON DELETE SET NULL,

    CONSTRAINT chk_choices_status
    CHECK (status IN ('ACTIVE', 'CLOSED', 'ARCHIVED')),

    CONSTRAINT chk_choices_title_not_blank
    CHECK (length(btrim(title)) >= 3),

    CONSTRAINT chk_choices_description_not_blank
    CHECK (length(btrim(description)) >= 1)
    );


CREATE TABLE IF NOT EXISTS choice_options (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    choice_id uuid NOT NULL,
    text varchar(30) NOT NULL,
    position int NOT NULL,

    CONSTRAINT fk_choice_options_choice
    FOREIGN KEY (choice_id) REFERENCES choices(id) ON DELETE CASCADE,

    CONSTRAINT chk_choice_options_text_not_blank
    CHECK (length(btrim(text)) >= 1),

    CONSTRAINT chk_choice_options_position_positive
    CHECK (position >= 1),


    CONSTRAINT uq_choice_options_choice_position
    UNIQUE (choice_id, position)

    );

    ALTER TABLE choice_options
    ADD CONSTRAINT uq_choice_options_id_choice UNIQUE (id, choice_id);



CREATE TABLE IF NOT EXISTS votes (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    choice_id uuid NOT NULL,
    choice_option_id uuid NOT NULL,
    user_id uuid NOT NULL,
    voted_at timestamptz NOT NULL DEFAULT now(),

    CONSTRAINT fk_votes_choice
    FOREIGN KEY (choice_id) REFERENCES choices(id) ON DELETE CASCADE,

    CONSTRAINT fk_votes_user
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,


    CONSTRAINT fk_votes_option_belongs
    FOREIGN KEY (choice_option_id, choice_id)
    REFERENCES choice_options (id, choice_id) ON DELETE CASCADE,

    CONSTRAINT uq_votes_choice_user
    UNIQUE (choice_id, user_id)
    );

