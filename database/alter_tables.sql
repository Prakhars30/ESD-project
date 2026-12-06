-- alter_tables.sql
-- Adds unique keys, checks and foreign keys after all tables exist.
USE academic_erp;

ALTER TABLE employees
    ADD CONSTRAINT uq_employees_email UNIQUE (email),
    ADD CONSTRAINT fk_employees_department FOREIGN KEY (department)
        REFERENCES departments (department_id) ON DELETE SET NULL ON UPDATE CASCADE;

ALTER TABLE students
    ADD CONSTRAINT uq_students_roll_number UNIQUE (roll_number),
    ADD CONSTRAINT uq_students_email UNIQUE (email);

ALTER TABLE courses
    ADD CONSTRAINT uq_courses_code UNIQUE (course_code),
    ADD CONSTRAINT chk_courses_credits CHECK (credits > 0),
    ADD CONSTRAINT chk_courses_capacity CHECK (capacity > 0);

ALTER TABLE faculty_courses
    ADD CONSTRAINT fk_fc_faculty FOREIGN KEY (faculty)
        REFERENCES employees (employee_id) ON DELETE CASCADE ON UPDATE CASCADE,
    ADD CONSTRAINT fk_fc_course FOREIGN KEY (course_id)
        REFERENCES courses (course_id) ON DELETE CASCADE ON UPDATE CASCADE,
    ADD CONSTRAINT uq_fc_faculty_course UNIQUE (faculty, course_id);

ALTER TABLE student_courses
    ADD CONSTRAINT fk_sc_student FOREIGN KEY (student_id)
        REFERENCES students (student_id) ON DELETE CASCADE ON UPDATE CASCADE,
    ADD CONSTRAINT fk_sc_course FOREIGN KEY (course_id)
        REFERENCES courses (course_id) ON DELETE CASCADE ON UPDATE CASCADE,
    ADD CONSTRAINT uq_sc_student_course UNIQUE (student_id, course_id);

-- A student can be TA of a course only once (the database's last line of defence)
ALTER TABLE course_ta
    ADD CONSTRAINT fk_cta_course FOREIGN KEY (course_id)
        REFERENCES courses (course_id) ON DELETE CASCADE ON UPDATE CASCADE,
    ADD CONSTRAINT fk_cta_student FOREIGN KEY (student_id)
        REFERENCES students (student_id) ON DELETE CASCADE ON UPDATE CASCADE,
    ADD CONSTRAINT uq_cta_course_student UNIQUE (course_id, student_id);
