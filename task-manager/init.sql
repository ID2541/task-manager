DROP DATABASE IF EXISTS taskmanager_db;
CREATE DATABASE taskmanager_db;
USE taskmanager_db;

-- Tabella utenti
CREATE TABLE IF NOT EXISTS users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  role VARCHAR(20) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabella liste di task
CREATE TABLE IF NOT EXISTS task_lists (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  description VARCHAR(500),
  is_public BOOLEAN NOT NULL DEFAULT FALSE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  owner_id BIGINT NOT NULL,
  CONSTRAINT fk_tasklist_user FOREIGN KEY (owner_id) REFERENCES users(id)
);

-- Tabella task
CREATE TABLE IF NOT EXISTS tasks (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(255) NOT NULL,
  description VARCHAR(1000),
  due_date DATE,
  status ENUM('TODO', 'IN_PROGRESS', 'DONE') NOT NULL,
  completed BOOLEAN DEFAULT FALSE,
  task_list_id BIGINT,
  CONSTRAINT fk_task_tasklist FOREIGN KEY (task_list_id) REFERENCES task_lists(id)
);

-- Inserimento utenti
INSERT INTO users (username, password, email, role) VALUES
('admin', '$2a$10$mvOklqYryP2lKHTla28tWenjnZMot4fzkUxgliAeSE99JS5fhC09y', 'admin@example.com', 'ADMIN'),
('user', '$2a$10$mvOklqYryP2lKHTla28tWenjnZMot4fzkUxgliAeSE99JS5fhC09y', 'user@example.com', 'USER');

-- Inserimento tasklist per ciascun utente
INSERT INTO task_lists (name, description, owner_id) VALUES
('Lista Admin', 'Lista di admin', 1),
('Lista User', 'Lista di user', 2);

-- Inserimento task per ogni tasklist
INSERT INTO tasks (title, description, due_date, status, completed, task_list_id) VALUES
('Task Admin', 'Nota per la lista admin', CURDATE() + INTERVAL 7 DAY, 'TODO', FALSE, 1),
('Task User', 'Nota per la lista user', CURDATE() + INTERVAL 7 DAY, 'TODO', FALSE, 2);
