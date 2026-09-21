CREATE DATABASE IF NOT EXISTS lab_management;
USE lab_management;

-- Note: In this Spring Boot application, Hibernate is configured to automatically 
-- generate these tables based on the JPA entities (spring.jpa.hibernate.ddl-auto=update).
-- This schema file is provided for reference and manual execution if needed.

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(50),
    role VARCHAR(50) NOT NULL
);

CREATE TABLE equipment (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    equipment_code VARCHAR(100) NOT NULL UNIQUE,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(100),
    lab_name VARCHAR(100),
    location VARCHAR(255),
    purchase_date DATE,
    status VARCHAR(50) NOT NULL
);

CREATE TABLE complaints (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    equipment_id BIGINT NOT NULL,
    reported_by BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    priority VARCHAR(50) NOT NULL,
    status VARCHAR(50) DEFAULT 'PENDING',
    reported_date DATE,
    resolved_date DATE,
    FOREIGN KEY (equipment_id) REFERENCES equipment(id),
    FOREIGN KEY (reported_by) REFERENCES users(id)
);

CREATE TABLE maintenance_records (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    complaint_id BIGINT NOT NULL,
    technician_id BIGINT NOT NULL,
    action_taken TEXT NOT NULL,
    maintenance_date DATE,
    cost DOUBLE,
    remarks TEXT,
    FOREIGN KEY (complaint_id) REFERENCES complaints(id),
    FOREIGN KEY (technician_id) REFERENCES users(id)
);
