-- Catálogo esportivo, parte 2: evento e canais (BRZN V10, sem os campos do provedor e sem a curadoria).

-- O jogo, a luta ou a corrida.
CREATE TABLE event (
    id                 BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    competition_id     BIGINT       NOT NULL REFERENCES competition (id),
    code               CHAR(8)      NOT NULL,       -- URL pública /events/{code}/{slug} (D16)
    slug               VARCHAR(160) NOT NULL,       -- decorativo, não único
    home_competitor_id BIGINT       REFERENCES competitor (id),
    away_competitor_id BIGINT       REFERENCES competitor (id),
    title              VARCHAR(200),                -- eventos sem mandante/visitante (UFC 320, GP)
    season             VARCHAR(20),
    round              VARCHAR(100),
    starts_at          TIMESTAMPTZ  NOT NULL,
    status             VARCHAR(20)  NOT NULL DEFAULT 'SCHEDULED',
    created_at         TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at         TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT uq_event_code UNIQUE (code),
    -- Base32 Crockford: sem I, L, O e U, para não confundir na leitura
    CONSTRAINT ck_event_code CHECK (code ~ '^[0-9A-HJKMNP-TV-Z]{8}$'),
    CONSTRAINT ck_event_slug CHECK (slug ~ '^[a-z0-9]+(-[a-z0-9]+)*$'),
    CONSTRAINT ck_event_status CHECK (status IN ('SCHEDULED', 'LIVE', 'FINISHED', 'POSTPONED', 'CANCELLED')),
    -- ou tem título, ou tem mandante e visitante
    CONSTRAINT ck_event_identity CHECK (
        title IS NOT NULL OR (home_competitor_id IS NOT NULL AND away_competitor_id IS NOT NULL)),
    CONSTRAINT ck_event_competitors CHECK (home_competitor_id IS DISTINCT FROM away_competitor_id
        OR home_competitor_id IS NULL)
);

-- Agenda por período (RF02).
CREATE INDEX ix_event_starts_at ON event (starts_at);
CREATE INDEX ix_event_competition_starts_at ON event (competition_id, starts_at);

-- Canais de TV e streaming (D4).
CREATE TABLE channel (
    id   BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    slug VARCHAR(50)  NOT NULL,
    name VARCHAR(100) NOT NULL,
    type VARCHAR(20)  NOT NULL CHECK (type IN ('OPEN_TV', 'PAY_TV', 'STREAMING', 'PPV')),
    CONSTRAINT uq_channel_slug UNIQUE (slug),
    CONSTRAINT ck_channel_slug CHECK (slug ~ '^[a-z0-9]+(-[a-z0-9]+)*$')
);

-- Onde o evento passa (RF03, RF34).
CREATE TABLE event_broadcast (
    event_id   BIGINT NOT NULL REFERENCES event (id),
    channel_id BIGINT NOT NULL REFERENCES channel (id),
    PRIMARY KEY (event_id, channel_id)
);
