-- Database Schema for Online Guest Reservation System
-- Run: mysql -u root -p hotel_reservation < schema.sql

DROP DATABASE IF EXISTS hotel_reservation;
CREATE DATABASE hotel_reservation;
USE hotel_reservation;

CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    role ENUM('admin', 'user') DEFAULT 'user',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE rooms (
    room_id INT AUTO_INCREMENT PRIMARY KEY,
    room_type ENUM('Single', 'Double', 'Deluxe') NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    status ENUM('available', 'booked', 'maintenance') DEFAULT 'available'
);

CREATE TABLE reservations (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    room_id INT,
    check_in DATE NOT NULL,
    check_out DATE NOT NULL,
    total_price DECIMAL(10,2),
    status ENUM('pending', 'confirmed', 'cancelled') DEFAULT 'pending',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (room_id) REFERENCES rooms(room_id)
);

-- Sample Data
INSERT INTO users (name, email, password, phone, role) VALUES
('Admin User', 'admin@example.com', 'admin', '1234567890', 'admin'),
('Test User', 'user@example.com', '123', '0987654321', 'user');

INSERT INTO rooms (room_type, price, status) VALUES
('Single', 50.00, 'available'),
('Double', 80.00, 'available'),
('Deluxe', 120.00, 'available'),
('Single', 50.00, 'available'),
('Double', 80.00, 'available');

-- View sample data
SELECT * FROM users;
SELECT * FROM rooms;

