CREATE DATABASE IF NOT EXISTS authflow;

USE authflow;

CREATE TABLE IF NOT EXISTS usuarios (
    id VARCHAR(36) PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    tipo VARCHAR(20) NOT NULL
);

INSERT INTO usuarios (id, nome, senha, tipo)
SELECT UUID(), 'admin', '12345', 'ADMIN'
WHERE NOT EXISTS (
    SELECT 1 FROM usuarios WHERE nome = 'admin'
);

INSERT INTO usuarios (id, nome, senha, tipo)
SELECT UUID(), 'user', '12345', 'USUARIO'
WHERE NOT EXISTS (
    SELECT 1 FROM usuarios WHERE nome = 'user'
);