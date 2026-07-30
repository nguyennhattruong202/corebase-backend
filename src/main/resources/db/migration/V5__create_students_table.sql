CREATE TABLE students
(
    id         UUID PRIMARY KEY      DEFAULT gen_random_uuid(),
    code       VARCHAR(20)  NOT NULL UNIQUE,
    type       VARCHAR(50)  NOT NULL
        CONSTRAINT check_student_type CHECK (type IN ('TRIAL', 'OFFICIAL')),
    full_name  VARCHAR(100) NOT NULL,
    gender     VARCHAR(20)  NOT NULL
        CONSTRAINT check_student_gender CHECK (gender IN ('MALE', 'FEMALE')),
    email      VARCHAR(150) UNIQUE,
    phone      VARCHAR(20),
    birth_date DATE,
    note       TEXT,
    created_at TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP
);