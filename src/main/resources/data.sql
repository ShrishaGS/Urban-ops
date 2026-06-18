Insert demo user (username: admin, password: admin123 — but must be bcrypt hash)
-- You can generate a bcrypt hash using https://bcrypt-generator.com or online tool
INSERT INTO users (username, password, role)
VALUES ('admin', '$2a$10$S1xLJk3bmjEIoZYhWyySPO6ENbRG1D5CG1G0bN7liDkCv1M8S4iC6', 'ROLE_USER');

-- Insert demo traffic records
INSERT INTO traffic_data (location, description, congestion_level, timestamp)
VALUES
('Main Street', 'Heavy traffic near mall', 80, NOW()),
('Airport Road', 'Smooth traffic', 20, NOW());