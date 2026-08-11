CREATE TABLE classes
(
    id         UUID PRIMARY KEY      DEFAULT gen_random_uuid(),
    name       VARCHAR(100) NOT NULL UNIQUE,
    type       VARCHAR(50)  NOT NULL
        CONSTRAINT check_class_type CHECK (type IN ('FIXED', 'TRIAL')),
    method     VARCHAR(50)  NOT NULL
        CONSTRAINT check_class_method CHECK (method IN ('ONLINE', 'OFFLINE', 'HYBRID')),
    status     VARCHAR(50)  NOT NULL DEFAULT 'ACTIVE'
        CONSTRAINT check_class_status CHECK (status IN ('ACTIVE', 'INACTIVE', 'COMPLETED', 'CANCELLED')),
    campus_id  UUID         NOT NULL REFERENCES campuses (id),
    teacher_id UUID REFERENCES teachers (id),
    started_at DATE,
    ended_at   DATE
        CONSTRAINT check_class_ended_at CHECK (ended_at IS NULL OR ended_at >= started_at),
    note       TEXT,
    created_at TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_classes_campus_id ON classes (campus_id);
CREATE INDEX idx_classes_teacher_id ON classes (teacher_id);
CREATE INDEX idx_classes_status ON classes (status);