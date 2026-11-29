
-- ============================================================
-- Insurance Core
-- Module: Customers
-- Script: 001_create_customer_schema.sql
-- Description: Initial physical schema for customer management
-- PostgreSQL: 17
-- ============================================================

BEGIN;

-- ============================================================
-- 1. PARTY
-- Represents a natural person or legal entity.
-- ============================================================
CREATE TABLE party (
    id UUID PRIMARY KEY DEFAULT  gen_random_uuid(),
    party_type VARCHAR(20) NOT NULL,
    email VARCHAR(150),
    phone VARCHAR(30),
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

    street VARCHAR(150),
    street_number VARCHAR(20),
    floor VARCHAR(20),
    apartment VARCHAR(20),
    postal_code VARCHAR(20),
    locality VARCHAR(100),
    province VARCHAR(100),
    country_code CHAR(2),

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_party_type
        CHECK (party_type IN ('NATURAL_PERSON', 'LEGAL_ENTITY')),

    CONSTRAINT chk_party_status
        CHECK (status IN ('ACTIVE', 'INACTIVE'))
);

-- ============================================================
-- 2. NATURAL_PERSON
-- Additional information for natural persons.
-- ============================================================

CREATE TABLE natural_person (
    party_id UUID PRIMARY KEY,

    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    birth_date DATE,

    CONSTRAINT chk_natural_person_first_name
    CHECK (LENGTH(TRIM(first_name)) > 0),

    CONSTRAINT chk_natural_person_last_name
    CHECK (LENGTH(TRIM(last_name)) > 0),

    CONSTRAINT fk_natural_person_party
        FOREIGN KEY (party_id)
        REFERENCES party (id)
        ON DELETE RESTRICT
);

-- ============================================================
-- 3. LEGAL_ENTITY
-- Additional information for legal entities.
-- ============================================================

CREATE TABLE legal_entity (
    party_id UUID PRIMARY KEY,

    legal_name VARCHAR(150) NOT NULL,
    trade_name VARCHAR(150),

    CONSTRAINT chk_legal_entity_legal_name
    CHECK (LENGTH(TRIM(legal_name)) > 0),

    CONSTRAINT fk_legal_entity_party
        FOREIGN KEY (party_id)
        REFERENCES party (id)
        ON DELETE RESTRICT
);

-- ============================================================
-- 4. PARTY_IDENTIFICATION
-- Identification documents and tax identifiers.
-- ============================================================

CREATE TABLE party_identification (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    party_id UUID NOT NULL,
    identification_type VARCHAR(30) NOT NULL,
    identification_number VARCHAR(50) NOT NULL,
    issuing_country CHAR(2) NOT NULL,

    CONSTRAINT chk_party_identification_number
    CHECK (LENGTH(TRIM(identification_number)) > 0),

    CONSTRAINT fk_party_identification_party
        FOREIGN KEY (party_id)
        REFERENCES party (id)
        ON DELETE RESTRICT,

    CONSTRAINT uq_party_identification
        UNIQUE (
            identification_type,
            identification_number,
            issuing_country
        )
);

-- ============================================================
-- 5. CUSTOMER
-- Represents the commercial customer relationship.
-- ============================================================

CREATE TABLE customer (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    party_id UUID NOT NULL UNIQUE,
    customer_status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_customer_party
        FOREIGN KEY (party_id)
        REFERENCES party (id)
        ON DELETE RESTRICT,

    CONSTRAINT chk_customer_status
        CHECK (customer_status IN ('ACTIVE', 'INACTIVE'))
);

-- ============================================================
-- INDEXES
-- ============================================================

CREATE INDEX idx_party_identification_party_id
    ON party_identification (party_id);

CREATE INDEX idx_party_identification_type
    ON party_identification (identification_type);

CREATE INDEX idx_customer_status
    ON customer (customer_status);

COMMIT;
