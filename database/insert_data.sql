-- insert_data.sql
-- Sample data. The rows are chosen so every error case can be demonstrated.
USE academic_erp;

INSERT INTO departments (department_id, name, capacity) VALUES
(1, 'Faculty', 50),
(2, 'Admin', 10),
(3, 'Accounts', 10);

INSERT INTO employees (employee_id, first_name, last_name, email, title, photograph_path, department) VALUES
(1, 'Prakhar', 'Srivatava', 'dscprakhar3010@gmail.com', 'Assistant Professor', 'photos/emp1.jpg', 1),
(2, 'Ramesh', 'Kumar', 'ramesh.kumar@example.com', 'Professor', 'photos/emp2.jpg', 1),
(3, 'Anita', 'Desai', 'anita.desai@example.com', 'Accountant', 'photos/emp3.jpg', 3);

INSERT INTO courses (course_id, course_code, name, description, year, term, credits, capacity) VALUES
(1, 'CS501', 'Software Systems', 'Design of large software systems', 2026, 'Spring', 4, 60),
(2, 'CS502', 'Machine Learning', 'Supervised and unsupervised learning', 2026, 'Spring', 4, 80),
(3, 'CS503', 'Algorithms', 'Design and analysis of algorithms', 2026, 'Spring', 4, 70),
(4, 'CS504', 'Maths for ML', 'Mathematics for Machine Learning', 2026, 'Spring', 4, 60);

-- You (employee 1) teach CS501, CS502, CS503. Ramesh (employee 2) teaches CS504.
INSERT INTO faculty_courses (id, faculty, course_id) VALUES
(1, 1, 1),
(2, 1, 2),
(3, 1, 3),
(4, 2, 4);

INSERT INTO students (student_id, roll_number, first_name, last_name, email, photograph_path, cgpa, graduation_year) VALUES
(1, 'IMT2022001', 'Aarav', 'Shah', 'aarav.shah@example.com', 'photos/s1.jpg', 8.90, 2027),
(2, 'IMT2022002', 'Diya', 'Rao', 'diya.rao@example.com', 'photos/s2.jpg', 9.10, 2027),
(3, 'MT2025003', 'Kabir', 'Nair', 'kabir.nair@example.com', 'photos/s3.jpg', 8.20, 2027),
(4, 'MT2025004', 'Meera', 'Iyer', 'meera.iyer@example.com', 'photos/s4.jpg', 7.95, 2027),
(5, 'MS2025005', 'Rohan', 'Das', 'rohan.das@example.com', 'photos/s5.jpg', 9.40, 2027),
(6, 'IMT2022006', 'Sneha', 'Pillai', 'sneha.pillai@example.com', 'photos/s6.jpg', 8.55, 2027);

-- Kabir is enrolled in CS501, Meera in CS502 (so they cannot TA those courses)
INSERT INTO student_courses (id, student_id, course_id) VALUES
(1, 3, 1),
(2, 4, 2);

-- Aarav already TAs CS501. Rohan already TAs 2 courses (the maximum).
INSERT INTO course_ta (id, course_id, student_id) VALUES
(1, 1, 1),
(2, 3, 5),
(3, 4, 5);
