CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    handle VARCHAR(255) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP
);

CREATE TABLE IF NOT EXISTS roles (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(255) UNIQUE NOT NULL
);

CREATE TABLE IF NOT EXISTS users_roles (
    user_id INT NOT NULL,
    role_id INT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (role_id) REFERENCES roles(id)
);

CREATE TABLE IF NOT EXISTS profiles (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(255),
    company VARCHAR(255),
    type VARCHAR(255),
    FOREIGN KEY (id) REFERENCES users(id)
);
-- TIL: today I learned
CREATE TABLE IF NOT EXISTS tickets (
    id                  INTEGER      NOT NULL PRIMARY KEY AUTOINCREMENT,
    responsavel_id      INTEGER          NULL,
    criador_id          INTEGER          NULL,
    destinatario_id     INTEGER          NULL,
    objeto              VARCHAR(255) NOT NULL,
    acao                VARCHAR(255) NOT NULL,
    detalhes            VARCHAR(255) NOT NULL,
    localizacao         VARCHAR(255) NOT NULL,
    situacao            VARCHAR(50)  NOT NULL,
    created_at          TIMESTAMP    NOT NULL,
    updated_at          TIMESTAMP    NOT NULL,
    FOREIGN KEY (responsavel_id)  REFERENCES users(id),
    FOREIGN KEY (criador_id)      REFERENCES users(id),
    FOREIGN KEY (destinatario_id) REFERENCES users(id)
);