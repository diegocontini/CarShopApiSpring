-- Create users table
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create index on username for faster queries
CREATE INDEX idx_users_username ON users(username);

-- Insert some sample data (optional)
INSERT INTO users (username, password, created_at, changed_at) VALUES 
('admin', 'admin123', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('user1', 'password123', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('testuser', 'test123', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);