-- Catálogo esportivo, parte 1: esporte, competição e competidor (BRZN V8, sem os campos do provedor).

-- Esporte: lista fixa (seed). O admin só muda ordem e visibilidade (RN04).
CREATE TABLE sport (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    slug          VARCHAR(50)  NOT NULL,
    name          VARCHAR(100) NOT NULL,
    display_order INT          NOT NULL,
    visible       BOOLEAN      NOT NULL DEFAULT TRUE,
    CONSTRAINT uq_sport_slug UNIQUE (slug),
    CONSTRAINT ck_sport_slug CHECK (slug ~ '^[a-z0-9]+(-[a-z0-9]+)*$')
);

CREATE TABLE competition (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    sport_id   BIGINT       NOT NULL REFERENCES sport (id),
    slug       VARCHAR(120) NOT NULL,
    name       VARCHAR(150) NOT NULL,
    country    VARCHAR(100),
    created_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT uq_competition_slug UNIQUE (sport_id, slug),
    CONSTRAINT ck_competition_slug CHECK (slug ~ '^[a-z0-9]+(-[a-z0-9]+)*$')
);

-- Quem disputa: clube, seleção ou atleta (lutador, piloto).
CREATE TABLE competitor (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    sport_id   BIGINT       NOT NULL REFERENCES sport (id),
    slug       VARCHAR(120) NOT NULL,
    type       VARCHAR(20)  NOT NULL CHECK (type IN ('CLUB', 'NATIONAL_TEAM', 'ATHLETE')),
    name       VARCHAR(150) NOT NULL,
    short_name VARCHAR(50),
    created_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT uq_competitor_slug UNIQUE (sport_id, slug),
    CONSTRAINT ck_competitor_slug CHECK (slug ~ '^[a-z0-9]+(-[a-z0-9]+)*$')
);
