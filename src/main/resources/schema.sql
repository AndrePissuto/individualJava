PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS artista (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL,
    ano_inicio INTEGER NOT NULL CHECK (ano_inicio >= 0),
    tipo TEXT NOT NULL CHECK (tipo IN ('SOLO', 'BANDA')),
    instrumento_principal TEXT,
    gravadora TEXT,
    numero_integrantes INTEGER,
    estilo_musical TEXT,
    CHECK ((tipo = 'SOLO' AND instrumento_principal IS NOT NULL AND gravadora IS NOT NULL AND numero_integrantes IS NULL AND estilo_musical IS NULL)
        OR (tipo = 'BANDA' AND instrumento_principal IS NULL AND gravadora IS NULL AND numero_integrantes IS NOT NULL AND numero_integrantes > 0 AND estilo_musical IS NOT NULL))
);

CREATE TABLE IF NOT EXISTS album (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    titulo TEXT NOT NULL,
    ano_lancamento INTEGER NOT NULL CHECK (ano_lancamento >= 0),
    artista_id INTEGER NOT NULL REFERENCES artista(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS musica (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    titulo TEXT NOT NULL,
    duracao_segundos INTEGER NOT NULL CHECK (duracao_segundos > 0),
    faixa INTEGER NOT NULL CHECK (faixa > 0),
    genero TEXT NOT NULL,
    album_id INTEGER NOT NULL REFERENCES album(id) ON DELETE CASCADE
);
