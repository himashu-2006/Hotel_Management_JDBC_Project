USE hotelmanagementsystem;

-- Create tables
CREATE TABLE login (
    name VARCHAR(25),
    username VARCHAR(25) NOT NULL,
    password VARCHAR(25) NOT NULL,
    PRIMARY KEY (username)
);

CREATE TABLE employee (
    name VARCHAR(25) NOT NULL,
    age INT,
    gender VARCHAR(15),
    job VARCHAR(30),
    salary INT,
    phone VARCHAR(15),
    email VARCHAR(40),
    aadhar VARCHAR(20) UNIQUE
);

CREATE TABLE room (
    roomnumber VARCHAR(10) PRIMARY KEY,
    availablity VARCHAR(20) NOT NULL,
    cleaning_status VARCHAR(20) NOT NULL,
    price INT NOT NULL,
    bed_type VARCHAR(20) NOT NULL
);

CREATE TABLE driver (
    name VARCHAR(20),
    age INT,
    gender VARCHAR(15),
    company VARCHAR(20),
    brand VARCHAR(30),
    availability VARCHAR(20),
    location VARCHAR(20)
);

CREATE TABLE customer (
    document VARCHAR(20),
    number VARCHAR(30) UNIQUE,
    name VARCHAR(30),
    gender VARCHAR(15),
    country VARCHAR(20),
    room VARCHAR(30),
    checkintime VARCHAR(80),
    deposite INT
);

CREATE TABLE department (
    department VARCHAR(30),
    budget VARCHAR(30)
);

-- Insert initial data
INSERT INTO login VALUES('admin','admin', '12345');

INSERT INTO department VALUES('Front Office', '500000');
INSERT INTO department VALUES('Housekeeping', '40000');
INSERT INTO department VALUES('Food and Beverage', '23000');
INSERT INTO department VALUES('Kitchen and Food Production', '540000');
INSERT INTO department VALUES('Security', '320000');

INSERT INTO room VALUES('101', 'Available', 'Cleaned', '5000', 'Single Bed');
INSERT INTO room VALUES('102', 'Available', 'Cleaned', '8000', 'Double Bed');
INSERT INTO room VALUES('103', 'Available', 'Dirty', '5000', 'Single Bed');
INSERT INTO room VALUES('104', 'Available', 'Cleaned', '8000', 'Double Bed');
INSERT INTO room VALUES('105', 'Available', 'Cleaned', '8000', 'Double Bed');
INSERT INTO room VALUES('106', 'Available', 'Cleaned', '8000', 'Double Bed');
INSERT INTO room VALUES('107', 'Available', 'Cleaned', '8000', 'Double Bed');
INSERT INTO room VALUES('108', 'Available', 'Cleaned', '5000', 'Single Bed');
INSERT INTO room VALUES('109', 'Available', 'Dirty', '5000', 'Single Bed');
INSERT INTO room VALUES('110', 'Available', 'Cleaned', '8000', 'Double Bed');

INSERT INTO driver VALUES('John Doe', '35', 'Male', 'Toyota', 'Camry', 'Available', 'City Center');
INSERT INTO driver VALUES('Jane Smith', '42', 'Female', 'Honda', 'Accord', 'Available', 'Airport');
INSERT INTO driver VALUES('Mike Johnson', '29', 'Male', 'Ford', 'Mustang', 'Busy', 'Downtown');




CREATE DATABASE IF NOT EXISTS hotelmanagementsystem;
USE hotelmanagementsystem;

CREATE TABLE IF NOT EXISTS login (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

INSERT INTO login (name, username, password) VALUES ('Admin', 'admin@example.com', '12345');
