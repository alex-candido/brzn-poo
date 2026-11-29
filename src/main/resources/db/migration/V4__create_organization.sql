-- Organização: o cliente da plataforma (tenant), dona dos locais (DER, Parte A; D13).
-- Nada é apagado (D15): organizações são arquivadas, por isso as FKs não usam ON DELETE CASCADE.

CREATE TABLE organization (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    public_id   UUID         NOT NULL,          -- exposto na API (D16)
    slug        VARCHAR(120) NOT NULL,          -- URL pública, estável
    name        VARCHAR(150) NOT NULL,
    archived_at TIMESTAMPTZ,
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT uq_organization_public_id UNIQUE (public_id),
    CONSTRAINT uq_organization_slug UNIQUE (slug),
    CONSTRAINT ck_organization_slug CHECK (slug ~ '^[a-z0-9]+(-[a-z0-9]+)*$')
);
