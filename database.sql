CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

CREATE TABLE books (
    book_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    is_issued BOOLEAN DEFAULT FALSE
);

INSERT INTO books (title, author) VALUES 
('Clean Code', 'Robert C. Martin'),
('Effective Java', 'Joshua Bloch'),
('Head First Java', 'Kathy Sierra');
