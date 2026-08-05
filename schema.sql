-- Book Management System - Database Schema
CREATE DATABASE IF NOT EXISTS book_management_db;
USE book_management_db;

CREATE TABLE IF NOT EXISTS books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    author VARCHAR(100) NOT NULL,
    genre VARCHAR(50),
    quantity INT DEFAULT 0,
    price DECIMAL(10,2) DEFAULT 0.00
);

-- Sample data (optional)
INSERT INTO books (title, author, genre, quantity, price) VALUES
('The Alchemist', 'Paulo Coelho', 'Fiction', 12, 350.00),
('Clean Code', 'Robert C. Martin', 'Technology', 8, 799.00),
('Atomic Habits', 'James Clear', 'Self-Help', 15, 499.00);
