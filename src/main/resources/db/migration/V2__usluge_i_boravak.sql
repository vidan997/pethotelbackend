ALTER TABLE usluga
    ADD COLUMN kategorija VARCHAR(20) NOT NULL
        CHECK (kategorija IN ('NEGA', 'AKTIVNOST', 'ZDRAVLJE', 'ISHRANA', 'TRANSPORT'));

INSERT INTO usluga (naziv, kategorija, cena) VALUES
    ('Kupanje',                        'NEGA',      1500.00),
    ('Šišanje',                        'NEGA',      2500.00),
    ('Četkanje i raščešljavanje',      'NEGA',       800.00),
    ('Sečenje noktiju',                'NEGA',       500.00),
    ('Čišćenje ušiju',                 'NEGA',       500.00),
    ('Dodatna šetnja',                 'AKTIVNOST',  600.00),
    ('Igra i socijalizacija',          'AKTIVNOST',  700.00),
    ('Trening osnovne poslušnosti',    'AKTIVNOST', 1500.00),
    ('Veterinarski pregled',           'ZDRAVLJE',  2500.00),
    ('Vakcinacija',                    'ZDRAVLJE',  2000.00),
    ('Zaštita od buva i krpelja',      'ZDRAVLJE',  1200.00),
    ('Davanje terapije',               'ZDRAVLJE',   300.00),
    ('Posebna ishrana',                'ISHRANA',    400.00),
    ('Prevoz do veterinara',           'TRANSPORT', 1500.00),
    ('Prevoz od/do vlasnika',          'TRANSPORT', 2000.00);

ALTER TABLE boravak ALTER COLUMN datum_odlaska DROP NOT NULL;

CREATE EXTENSION IF NOT EXISTS btree_gist;

ALTER TABLE boravak
    ADD CONSTRAINT boravak_bez_preklapanja
    EXCLUDE USING gist (
        smestaj_id WITH =,
        daterange(datum_dolaska, datum_odlaska, '[)') WITH &&
    )
    WHERE (status <> 'OTKAZAN');
