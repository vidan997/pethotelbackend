-- =====================================================================
-- V1__init.sql  -  pocetna sema baze za Pet Hotel
-- Flyway ovaj fajl izvrsava JEDNOM. Posle toga ga vise ne menjas,
-- nego pravis V2__..., V3__... za svaku izmenu.
-- =====================================================================

-- ---------------------------------------------------------------------
-- SIFARNICI (retko se menjaju)
-- ---------------------------------------------------------------------

CREATE TABLE vrsta (
    id      BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    sifra   VARCHAR(20)  NOT NULL UNIQUE,
    naziv   VARCHAR(100) NOT NULL
);

CREATE TABLE usluga (
    id      BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    naziv   VARCHAR(100)  NOT NULL UNIQUE,
    cena    NUMERIC(10,2) NOT NULL CHECK (cena >= 0),
    aktivna BOOLEAN       NOT NULL DEFAULT TRUE
);

-- ---------------------------------------------------------------------
-- LJUDI
-- ---------------------------------------------------------------------

CREATE TABLE vlasnik (
    id       BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ime      VARCHAR(50)  NOT NULL,
    prezime  VARCHAR(50)  NOT NULL,
    telefon  VARCHAR(30)  NOT NULL,
    email    VARCHAR(100) UNIQUE,
    adresa   VARCHAR(200)
);

CREATE TABLE zaposleni (
    id       BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ime      VARCHAR(50)  NOT NULL,
    prezime  VARCHAR(50)  NOT NULL,
    uloga    VARCHAR(20)  NOT NULL
             CHECK (uloga IN ('NEGOVATELJ', 'VETERINAR', 'RECEPCIJA', 'ADMIN')),
    telefon  VARCHAR(30),
    email    VARCHAR(100) UNIQUE,
    aktivan  BOOLEAN      NOT NULL DEFAULT TRUE
);

-- ---------------------------------------------------------------------
-- ZIVOTINJE I SMESTAJ
-- ---------------------------------------------------------------------

CREATE TABLE zivotinja (
    id                  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    vlasnik_id          BIGINT REFERENCES vlasnik(id),      -- NULL = zivotinja iz azila
    vrsta_id            BIGINT NOT NULL REFERENCES vrsta(id),
    ime                 VARCHAR(50) NOT NULL,
    rasa                VARCHAR(50),
    pol                 VARCHAR(10) CHECK (pol IN ('MUZJAK', 'ZENKA')),
    datum_rodjenja      DATE,
    status_udomljavanja VARCHAR(25) NOT NULL DEFAULT 'NIJE_ZA_UDOMLJAVANJE'
                        CHECK (status_udomljavanja IN
                               ('NIJE_ZA_UDOMLJAVANJE', 'ZA_UDOMLJAVANJE', 'UDOMLJENA')),
    napomena            TEXT
);

CREATE TABLE smestaj (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    vrsta_id      BIGINT        NOT NULL REFERENCES vrsta(id),  -- za koju vrstu je namenjen
    oznaka        VARCHAR(20)   NOT NULL UNIQUE,                 -- npr. "K-03"
    tip           VARCHAR(10)   NOT NULL CHECK (tip IN ('SOBA', 'KAVEZ', 'BOKS')),
    cena_po_noci  NUMERIC(10,2) NOT NULL CHECK (cena_po_noci >= 0),
    aktivan       BOOLEAN       NOT NULL DEFAULT TRUE
);

CREATE TABLE boravak (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    zivotinja_id   BIGINT      NOT NULL REFERENCES zivotinja(id),
    smestaj_id     BIGINT      NOT NULL REFERENCES smestaj(id),
    datum_dolaska  DATE        NOT NULL,
    datum_odlaska  DATE        NOT NULL,
    status         VARCHAR(15) NOT NULL DEFAULT 'REZERVISAN'
                   CHECK (status IN ('REZERVISAN', 'U_TOKU', 'ZAVRSEN', 'OTKAZAN')),
    CONSTRAINT boravak_datumi_ck CHECK (datum_odlaska > datum_dolaska)
);

-- ---------------------------------------------------------------------
-- RAD ZAPOSLENIH
-- ---------------------------------------------------------------------

CREATE TABLE zaduzenje (
    id               BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    boravak_id       BIGINT      NOT NULL REFERENCES boravak(id),
    zaposleni_id     BIGINT      REFERENCES zaposleni(id),     -- NULL = jos niko nije dodeljen
    usluga_id        BIGINT      REFERENCES usluga(id),        -- NULL = nije naplativo (setnja, hranjenje)
    tip              VARCHAR(15) NOT NULL CHECK (tip IN ('SETNJA', 'HRANJENJE', 'USLUGA')),
    zakazano_vreme   TIMESTAMP   NOT NULL,
    obavljeno        BOOLEAN     NOT NULL DEFAULT FALSE,
    obavljeno_vreme  TIMESTAMP,
    napomena         TEXT,
    CONSTRAINT zaduzenje_usluga_ck CHECK (tip <> 'USLUGA' OR usluga_id IS NOT NULL)
);

-- ---------------------------------------------------------------------
-- FAKTURE
-- ---------------------------------------------------------------------

CREATE TABLE faktura (
    id               BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    vlasnik_id       BIGINT        NOT NULL REFERENCES vlasnik(id),
    broj_fakture     VARCHAR(20)   NOT NULL UNIQUE,              -- npr. "2026-000123"
    datum_izdavanja  DATE          NOT NULL DEFAULT CURRENT_DATE,
    osnovica         NUMERIC(12,2) NOT NULL DEFAULT 0,
    pdv_stopa        NUMERIC(5,2)  NOT NULL DEFAULT 20.00,
    pdv              NUMERIC(12,2) NOT NULL DEFAULT 0,
    ukupno           NUMERIC(12,2) NOT NULL DEFAULT 0,
    status_placanja  VARCHAR(15)   NOT NULL DEFAULT 'NEPLACENA'
                     CHECK (status_placanja IN ('NEPLACENA', 'PLACENA', 'STORNIRANA'))
);

CREATE TABLE stavka_fakture (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    faktura_id      BIGINT        NOT NULL REFERENCES faktura(id) ON DELETE CASCADE,
    boravak_id      BIGINT        REFERENCES boravak(id),          -- stavka za nocenja
    zaduzenje_id    BIGINT        UNIQUE REFERENCES zaduzenje(id), -- stavka za obavljenu uslugu (samo jednom!)
    opis            VARCHAR(200)  NOT NULL,
    kolicina        INTEGER       NOT NULL CHECK (kolicina > 0),
    jedinicna_cena  NUMERIC(10,2) NOT NULL CHECK (jedinicna_cena >= 0),  -- cena U TRENUTKU izdavanja
    iznos           NUMERIC(12,2) NOT NULL
);

-- ---------------------------------------------------------------------
-- INDEKSI
-- PostgreSQL NE pravi indekse za strane kljuceve sam (MySQL pravi).
-- Bez njih bi JOIN-ovi i pretrage po vlasniku/boravku bili spori.
-- ---------------------------------------------------------------------

CREATE INDEX idx_zivotinja_vlasnik    ON zivotinja(vlasnik_id);
CREATE INDEX idx_zivotinja_vrsta      ON zivotinja(vrsta_id);
CREATE INDEX idx_smestaj_vrsta        ON smestaj(vrsta_id);
CREATE INDEX idx_boravak_zivotinja    ON boravak(zivotinja_id);
CREATE INDEX idx_boravak_smestaj      ON boravak(smestaj_id, datum_dolaska, datum_odlaska);
CREATE INDEX idx_zaduzenje_boravak    ON zaduzenje(boravak_id);
CREATE INDEX idx_zaduzenje_zaposleni  ON zaduzenje(zaposleni_id, zakazano_vreme);
CREATE INDEX idx_faktura_vlasnik      ON faktura(vlasnik_id);
CREATE INDEX idx_stavka_faktura       ON stavka_fakture(faktura_id);

-- ---------------------------------------------------------------------
-- POCETNI PODACI (sifarnik vrsta)
-- ---------------------------------------------------------------------

INSERT INTO vrsta (sifra, naziv) VALUES
    ('PAS',   'Pas'),
    ('MACKA', 'Mačka'),
    ('PTICA', 'Ptica'),
    ('GLODAR','Glodar');