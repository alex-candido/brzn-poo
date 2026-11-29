-- Region: cidade atendida pela plataforma ("Fortaleza e região"). Um centro e um raio: um bar pertence
-- à região se está dentro do raio. Só regiões ativas aparecem no site; uma delas é a padrão.

CREATE TABLE region (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    slug        VARCHAR(60)  NOT NULL,
    name        VARCHAR(100) NOT NULL,
    state       CHAR(2)      NOT NULL,                -- UF
    center      GEOGRAPHY(POINT, 4326) NOT NULL,      -- WGS84, longitude/latitude
    radius_km   DOUBLE PRECISION NOT NULL,
    active      BOOLEAN      NOT NULL DEFAULT false,
    is_default  BOOLEAN      NOT NULL DEFAULT false,
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT uk_region_slug UNIQUE (slug),
    CONSTRAINT ck_region_state CHECK (state ~ '^[A-Z]{2}$'),
    CONSTRAINT ck_region_radius CHECK (radius_km > 0),
    CONSTRAINT ck_region_default_active CHECK (NOT is_default OR active)  -- a padrão precisa estar ativa
);

-- No máximo uma região padrão.
CREATE UNIQUE INDEX ux_region_default ON region (is_default) WHERE is_default;
CREATE INDEX ix_region_center ON region USING GIST (center);
