-- Venue: o local onde se assiste aos jogos. Pertence a uma organização e fica num Place (DER, Parte A).
-- Nada é apagado (D15): locais são arquivados, por isso as FKs não usam ON DELETE CASCADE.

CREATE TABLE venue (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    public_id       UUID         NOT NULL,          -- exposto na API (D16)
    organization_id BIGINT       NOT NULL REFERENCES organization (id),
    place_id        BIGINT       NOT NULL REFERENCES place (id),
    slug            VARCHAR(120) NOT NULL,          -- URL pública /venues/{slug}, estável
    name            VARCHAR(150) NOT NULL,
    type            VARCHAR(20)  NOT NULL,
    description     TEXT,
    phone           VARCHAR(30),
    instagram       VARCHAR(60),
    opening_hours   JSONB        NOT NULL DEFAULT '[]',  -- atributo (value object), não tabela
    status          VARCHAR(20)  NOT NULL DEFAULT 'DRAFT',
    archived_at     TIMESTAMPTZ,
    created_at      TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT uq_venue_public_id UNIQUE (public_id),
    CONSTRAINT uq_venue_slug UNIQUE (slug),
    CONSTRAINT ck_venue_slug CHECK (slug ~ '^[a-z0-9]+(-[a-z0-9]+)*$'),
    CONSTRAINT ck_venue_type CHECK (type IN ('BAR', 'PUB', 'SPORTS_BAR', 'RESTAURANT', 'BREWERY', 'GYM', 'OTHER')),
    CONSTRAINT ck_venue_status CHECK (status IN ('DRAFT', 'PENDING', 'APPROVED', 'SUSPENDED')),
    CONSTRAINT ck_venue_opening_hours CHECK (jsonb_typeof(opening_hours) = 'array')
);

-- Locais de uma organização.
CREATE INDEX ix_venue_organization ON venue (organization_id);
-- Só APPROVED aparece ao público (RN20).
CREATE INDEX ix_venue_status ON venue (status);
-- Vários locais podem estar no mesmo lugar (Place N:1).
CREATE INDEX ix_venue_place ON venue (place_id);

-- Comodidades: taxonomia fixa (seed). O local escolhe, não cria (RN27).
CREATE TABLE amenity (
    id   BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    slug VARCHAR(50)  NOT NULL,
    name VARCHAR(100) NOT NULL,
    CONSTRAINT uq_amenity_slug UNIQUE (slug),
    CONSTRAINT ck_amenity_slug CHECK (slug ~ '^[a-z0-9]+(_[a-z0-9]+)*$')
);

CREATE TABLE venue_amenity (
    venue_id   BIGINT NOT NULL REFERENCES venue (id),
    amenity_id BIGINT NOT NULL REFERENCES amenity (id),
    PRIMARY KEY (venue_id, amenity_id)
);

-- Filtro por comodidade (RF07): "locais com telão".
CREATE INDEX ix_venue_amenity_amenity ON venue_amenity (amenity_id);
