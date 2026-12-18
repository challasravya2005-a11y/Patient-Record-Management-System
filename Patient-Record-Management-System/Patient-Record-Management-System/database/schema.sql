CREATE DATABASE IF NOT EXISTS patient_management;

USE patient_management;

CREATE TABLE IF NOT EXISTS patients (
    patient_id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    gender VARCHAR(20),
    disease VARCHAR(100)
);

-- Optional sample records for testing
INSERT INTO patients (patient_id, name, age, gender, disease)
VALUES
    (101, 'Ravi', 25, 'Male', 'Fever'),
    (102, 'Priya', 22, 'Female', 'Cold')
ON DUPLICATE KEY UPDATE
    name = VALUES(name);
