-- Place: o lugar no mapa. Geografia pura, sem dono, compartilhado entre locais (BRZN V5, sem geocoding).

CREATE EXTENSION IF NOT EXISTS postgis;

CREATE TABLE place (
    id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    street       VARCHAR(200) NOT NULL,
    number       VARCHAR(20),                  -- nulo para "s/n"
    complement   VARCHAR(100),
    neighborhood VARCHAR(100),
    city         VARCHAR(100) NOT NULL,
    state        CHAR(2)      NOT NULL,        -- UF
    postal_code  CHAR(8)      NOT NULL,        -- CEP só com dígitos
    location     GEOGRAPHY(POINT, 4326) NOT NULL,  -- WGS84, longitude/latitude
    created_at   TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at   TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT ck_place_state CHECK (state ~ '^[A-Z]{2}$'),
    CONSTRAINT ck_place_postal_code CHECK (postal_code ~ '^[0-9]{8}$')
);

-- Busca por distância (RF06).
CREATE INDEX ix_place_location ON place USING GIST (location);
