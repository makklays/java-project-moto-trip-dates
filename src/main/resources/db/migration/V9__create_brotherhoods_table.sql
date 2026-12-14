-- V9__create_brotherhoods_table.sql
-- Migration #9: create table for motorcycle brotherhoods (clubs)

-- Creating table 'brotherhoods' for storing club metadata
CREATE TABLE IF NOT EXISTS brotherhoods
(
    id            BIGSERIAL PRIMARY KEY,
    creator_id    BIGINT NOT NULL REFERENCES users(id), -- Основатель / Президент клуба

    title         VARCHAR(150) NOT NULL,
    description   TEXT,
    avatar        VARCHAR(255),
    banner        VARCHAR(255),

    -- Тип приватности: PUBLIC (открытый), PRIVATE (по заявкам), SECRET (скрытый)
    privacy_type  VARCHAR(50) NOT NULL DEFAULT 'PUBLIC',

    created_at    TIMESTAMP WITH TIME ZONE DEFAULT now(),
    updated_at    TIMESTAMP WITH TIME ZONE DEFAULT now(),

    CONSTRAINT uk_brotherhoods_title UNIQUE (title)
);

-- Index for searching clubs by title
CREATE INDEX idx_brotherhoods_title ON brotherhoods(title);

