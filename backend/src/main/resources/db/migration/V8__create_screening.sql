-- Catálogo de exibição: os eventos que cada local vai transmitir. O centro do produto (DER, Parte A).
-- Dado da organização: o local adiciona e retira eventos (RF22). Tabela filha: sem id público,
-- endereçada pelo local (public_id) e pelo evento (code) (D16).
CREATE TABLE screening (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    venue_id   BIGINT      NOT NULL REFERENCES venue (id),
    event_id   BIGINT      NOT NULL REFERENCES event (id),
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    -- o local adiciona cada evento uma vez
    CONSTRAINT uq_screening UNIQUE (venue_id, event_id)
);

-- "Locais que vão passar este evento" (RF05).
CREATE INDEX ix_screening_event ON screening (event_id);
