DROP TABLE IF EXISTS tickets;
DROP TABLE IF EXISTS ticket_observadores;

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
    updated_at          TIMESTAMP    NOT NULL
);

CREATE TABLE IF NOT EXISTS ticket_observadores (
    ticket_id           INTEGER     NOT NULL,
    observador_id       INTEGER     NOT NULL
);