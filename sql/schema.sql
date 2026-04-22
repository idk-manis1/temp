CREATE DATABASE IF NOT EXISTS taskdb;
USE taskdb;

CREATE TABLE IF NOT EXISTS tasks (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    title       VARCHAR(255)    NOT NULL,
    description TEXT,
    status      VARCHAR(20)     NOT NULL DEFAULT 'Pending',
    priority    VARCHAR(20)     NOT NULL DEFAULT 'Medium',
    created_at  TIMESTAMP       DEFAULT CURRENT_TIMESTAMP,
    due_date    DATE
);

CREATE INDEX idx_status   ON tasks (status);
CREATE INDEX idx_priority ON tasks (priority);

INSERT INTO tasks (title, description, status, priority, due_date) VALUES
('Setup Project',    'Initialize Git repo and folder structure',  'Completed', 'High',   '2026-04-01'),
('Write README',     'Document how to run the project',           'Pending',   'Medium', '2026-04-30'),
('Add Unit Tests',   'Write JUnit tests for service layer',       'Pending',   'Low',    NULL),
('Deploy to Docker', 'Build and push Docker image to Docker Hub', 'Pending',   'High',   '2026-05-10');
