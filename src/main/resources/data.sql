-- Insert users
INSERT INTO users (username, password, role) VALUES ('admin', '$2a$10$bfs8v3tiCdzTO4xHmTAMyush0zCi5CfK8VyEzhWoMwBtNVRDb5lPe', 'ADMIN');
INSERT INTO users (username, password, role) VALUES ('user', '$2a$10$bfs8v3tiCdzTO4xHmTAMyush0zCi5CfK8VyEzhWoMwBtNVRDb5lPe', 'USER');

-- Insert sample employees
INSERT INTO employees (name, position, department, salary, ssn) VALUES ('John Doe', 'Developer', 'IT', '75000', '123-45-6789');
INSERT INTO employees (name, position, department, salary, ssn) VALUES ('Jane Smith', 'Manager', 'HR', '85000', '987-65-4321');
INSERT INTO employees (name, position, department, salary, ssn) VALUES ('Bob Johnson', 'Analyst', 'Finance', '65000', '456-78-9123');
INSERT INTO employees (name, position, department, salary, ssn) VALUES ('Alice Brown', 'Designer', 'IT', '70000', '321-54-9876');
INSERT INTO employees (name, position, department, salary, ssn) VALUES ('Charlie Wilson', 'Developer', 'IT', '72000', '654-32-1987');
