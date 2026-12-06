-- create_tables.sql
-- Creates the database and all tables. No foreign keys here; they are added in alter_tables.sql.
DROP DATABASE IF EXISTS academic_erp;
CREATE DATABASE academic_erp;
USE academic_erp;

CREATE TABLE departments (
    department_id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    capacity INT NOT NULL,
    PRIMARY KEY (department_id)
);

CREATE TABLE employees (
    employee_id INT NOT NULL AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50),
    email VARCHAR(100) NOT NULL,
    title VARCHAR(50),
    photograph_path VARCHAR(255),
    department INT,
    PRIMARY KEY (employee_id)
);

CREATE TABLE students (
    student_id INT NOT NULL AUTO_INCREMENT,
    roll_number VARCHAR(20) NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50),
    email VARCHAR(100) NOT NULL,
    photograph_path VARCHAR(255),
    cgpa DECIMAL(3,2),
    graduation_year INT,
    PRIMARY KEY (student_id)
);

CREATE TABLE courses (
    course_id INT NOT NULL AUTO_INCREMENT,
    course_code VARCHAR(20) NOT NULL,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    year INT,
    term VARCHAR(10),
    credits INT NOT NULL,
    capacity INT NOT NULL,
    PRIMARY KEY (course_id)
);

-- Which faculty teaches which course (many-to-many between employees and courses)
CREATE TABLE faculty_courses (
    id INT NOT NULL AUTO_INCREMENT,
    faculty INT NOT NULL,
    course_id INT NOT NULL,
    PRIMARY KEY (id)
);

-- Which student is enrolled in which course
CREATE TABLE student_courses (
    id INT NOT NULL AUTO_INCREMENT,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    PRIMARY KEY (id)
);

-- THE TABLE THIS PROJECT IS ABOUT: which student is a TA for which course
CREATE TABLE course_ta (
    id INT NOT NULL AUTO_INCREMENT,
    course_id INT NOT NULL,
    student_id INT NOT NULL,
    PRIMARY KEY (id)
);
