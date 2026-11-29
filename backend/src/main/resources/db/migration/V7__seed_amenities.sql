-- Comodidades: dados de referência, valem em todos os ambientes.
-- A lista vem dos filtros do FANZO, adaptada ao Brasil. Novas comodidades entram por nova migration.
INSERT INTO amenity (slug, name) VALUES
    ('big_screen',       'Telão'),
    ('multiple_screens', 'Várias TVs'),
    ('game_sound',       'Som do jogo'),
    ('outdoor_area',     'Área externa'),
    ('food',             'Serve comida'),
    ('pet_friendly',     'Pet friendly'),
    ('wifi',             'Wi-Fi'),
    ('air_conditioning', 'Ar-condicionado'),
    ('accessible',       'Acessível'),
    ('parking',          'Estacionamento');
