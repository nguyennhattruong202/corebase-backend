CREATE TABLE teachers
(
    id         UUID PRIMARY KEY      DEFAULT gen_random_uuid(),
    full_name  VARCHAR(100) NOT NULL,
    gender     VARCHAR(20)  NOT NULL
        CONSTRAINT check_teacher_gender CHECK (gender IN ('MALE', 'FEMALE')),
    email      VARCHAR(150) NOT NULL UNIQUE,
    phone      VARCHAR(20),
    note       TEXT,
    created_at TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP
);