-- MySQL Database Setup Script for Object Detection System

-- Create Database
CREATE DATABASE IF NOT EXISTS objectdetection;
USE objectdetection;

-- Create Tables
CREATE TABLE IF NOT EXISTS detection_results (
    id INT AUTO_INCREMENT PRIMARY KEY,
    image_path VARCHAR(255) NOT NULL,
    result_path VARCHAR(255),
    objects_detected LONGTEXT,
    detection_count INT DEFAULT 0,
    confidence DECIMAL(5, 4) DEFAULT 0.0,
    status VARCHAR(50) DEFAULT 'PENDING' CHECK (status IN ('PENDING', 'COMPLETED', 'ERROR')),
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_status (status),
    INDEX idx_created_date (created_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create Users Table (optional for authentication)
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insert Sample Data
INSERT INTO detection_results (image_path, result_path, objects_detected, detection_count, confidence, status) 
VALUES 
('/uploads/sample1.jpg', '/uploads/result_sample1.jpg', 'person, car, dog', 3, 0.95, 'COMPLETED'),
('/uploads/sample2.jpg', '/uploads/result_sample2.jpg', 'person, bicycle', 2, 0.92, 'COMPLETED'),
('/uploads/sample3.jpg', '/uploads/result_sample3.jpg', 'car, truck, person', 4, 0.88, 'COMPLETED');

-- Create Indexes for Better Performance
ALTER TABLE detection_results ADD INDEX idx_confidence (confidence);

-- Display Table Structure
SHOW CREATE TABLE detection_results;
SHOW CREATE TABLE users;

-- Display Sample Data
SELECT * FROM detection_results;
