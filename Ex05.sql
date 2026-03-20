create database Ex05;
use Ex05;

CREATE TABLE Doctors (
    doctor_id VARCHAR(20) PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    specialty VARCHAR(50) NOT NULL
);