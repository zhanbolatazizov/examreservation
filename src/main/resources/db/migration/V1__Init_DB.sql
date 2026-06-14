CREATE TABLE students (
    id BIGSERIAL PRIMARY KEY,
    iin VARCHAR(12) NOT NULL UNIQUE,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    phone VARCHAR(255) NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE,
    updated_at TIMESTAMP WITHOUT TIME ZONE
);

CREATE TABLE exam_reservations (
    id BIGSERIAL PRIMARY KEY,
    student_id BIGINT NOT NULL,
    exam_type VARCHAR(255) NOT NULL,
    exam_date_time TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    status VARCHAR(255) NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE,
    updated_at TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT fk_reservation_student FOREIGN KEY (student_id) REFERENCES students (id) ON DELETE CASCADE
);

CREATE INDEX idx_reservation_student_status ON exam_reservations(student_id, status)