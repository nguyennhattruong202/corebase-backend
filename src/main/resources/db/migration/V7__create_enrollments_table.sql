CREATE TABLE enrollments
(
    id          UUID PRIMARY KEY     DEFAULT gen_random_uuid(),
    class_id    UUID        NOT NULL REFERENCES classes (id),
    student_id  UUID        NOT NULL REFERENCES students (id),
    status      VARCHAR(50) NOT NULL DEFAULT 'ACTIVE'
        CONSTRAINT check_enrollment_status CHECK (status IN ('ACTIVE', 'DROPPED', 'COMPLETED')),
    enrolled_at DATE        NOT NULL,
    note        TEXT,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_class_student UNIQUE (class_id, student_id)
);

CREATE INDEX idx_enrollments_class_id ON enrollments (class_id);
CREATE INDEX idx_enrollments_student_id ON enrollments (student_id);