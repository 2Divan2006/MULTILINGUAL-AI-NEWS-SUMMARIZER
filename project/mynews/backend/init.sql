-- schema.sql

-- Create database (run this separately if needed)
-- CREATE DATABASE mynews;

-- Create Users Table
CREATE TABLE IF NOT EXISTS users (
    id SERIAL PRIMARY KEY,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Interests Table
CREATE TABLE IF NOT EXISTS interests (
    id INTEGER PRIMARY KEY,
    name VARCHAR(50) UNIQUE NOT NULL
);

-- Insert Predefined Interests (only if they don't exist)
INSERT INTO interests (id, name) VALUES 
(1, 'Technology'),
(2, 'Sports'),
(3, 'Business'),
(4, 'Health')
ON CONFLICT (id) DO NOTHING;

-- Create User Interests Table
CREATE TABLE IF NOT EXISTS user_interests (
    user_id INTEGER REFERENCES users(id) ON DELETE CASCADE,
    interest_id INTEGER REFERENCES interests(id) ON DELETE CASCADE,
    PRIMARY KEY (user_id, interest_id)
);
