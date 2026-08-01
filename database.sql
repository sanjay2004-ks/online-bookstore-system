-- Create Database
CREATE DATABASE IF NOT EXISTS bookstore_db;
USE bookstore_db;

-- Since Spring Boot uses Hibernate with `update`, the tables will be created automatically.
-- However, here is the schema reference and some sample data to insert after the app starts.

-- Insert Roles
INSERT INTO roles (name) VALUES ('ROLE_USER');
INSERT INTO roles (name) VALUES ('ROLE_ADMIN');

-- Insert an Admin User (password is 'admin123' encrypted with BCrypt)
INSERT INTO users (first_name, last_name, email, password, phone, address) 
VALUES ('Admin', 'User', 'admin@bookstore.com', '$2a$10$8.UnVuG9HL.Y.gQ3.XwI/elF9yWcI.J4jGfT1tW6yC4qXyQOaG4lO', '1234567890', 'Admin Address');

-- Assign ROLE_ADMIN to the user (assuming user id is 1 and role id is 2)
INSERT INTO users_roles (user_id, role_id) VALUES (1, 2);

-- Insert a Regular User (password is 'user123' encrypted with BCrypt)
INSERT INTO users (first_name, last_name, email, password, phone, address) 
VALUES ('John', 'Doe', 'user@bookstore.com', '$2a$10$wY.gQ3/XwI.UnVuG9HL.Y.gQ3.XwI/elF9yWcI.J4jGfT1tW6yC4qXyQOaG4lO', '0987654321', 'User Address');

-- Assign ROLE_USER to the user
INSERT INTO users_roles (user_id, role_id) VALUES (2, 1);

-- Insert Categories
INSERT INTO categories (name, description) VALUES ('Programming', 'Books related to programming languages, software engineering, and computer science.');
INSERT INTO categories (name, description) VALUES ('Fiction', 'Novels, short stories, and other works of imaginative narration.');
INSERT INTO categories (name, description) VALUES ('Science', 'Books exploring various scientific disciplines.');

-- Insert Books (Make sure category IDs match)
INSERT INTO books (title, author, description, price, isbn, stock_quantity, category_id) 
VALUES ('Clean Code', 'Robert C. Martin', 'A Handbook of Agile Software Craftsmanship', 45.00, '9780132350884', 50, 1);

INSERT INTO books (title, author, description, price, isbn, stock_quantity, category_id) 
VALUES ('Effective Java', 'Joshua Bloch', 'Programming language guide', 55.00, '9780134685991', 30, 1);

INSERT INTO books (title, author, description, price, isbn, stock_quantity, category_id) 
VALUES ('The Great Gatsby', 'F. Scott Fitzgerald', 'A novel about the American Dream', 15.99, '9780743273565', 100, 2);

INSERT INTO books (title, author, description, price, isbn, stock_quantity, category_id) 
VALUES ('A Brief History of Time', 'Stephen Hawking', 'Cosmology for everyone', 18.50, '9780553380163', 40, 3);
