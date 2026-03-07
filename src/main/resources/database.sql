CREATE DATABASE spring_jdbc;

CREATE TABLE tasks(
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    is_completed BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO tasks(name) VALUES ('Estudar Spring');
INSERT INTO tasks(name) VALUES ('Estudar VueJSa JPA');
INSERT INTO tasks(name) VALUES ('Fazer aula de Pilates');

SELECT * FROM tasks order by ID;