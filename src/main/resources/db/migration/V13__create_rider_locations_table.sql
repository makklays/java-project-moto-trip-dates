-- V13__create_rider_locations_table.sql
-- Migration #13: create table for rider locations

CREATE EXTENSION IF NOT EXISTS postgis;

-- Последние известные координаты пользователей на карте
CREATE TABLE IF NOT EXISTS rider_locations
(
    user_id     BIGINT PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,

    -- Географическая точка (Долгота, Широта) в формате SRID 4326 (стандарт GPS)
    coordinates GEOMETRY(Point, 4326) NOT NULL,

    -- Направление движения в градусах (от 0 до 360), чтобы на карте React байк смотрел в нужную сторону
    bearing     REAL,

    is_visible  BOOLEAN NOT NULL DEFAULT TRUE, -- режим «Невидимка» или только для друзей/матчей

    updated_at  TIMESTAMP WITH TIME ZONE DEFAULT now()
);

-- Пространственный индекс (GIST) для ультра-быстрого поиска людей в радиусе N км
CREATE INDEX idx_rider_locations_geo ON rider_locations USING GIST(coordinates);
-- Индекс для фильтрации только активных райдеров (например, за последние 30 минут)
CREATE INDEX idx_rider_locations_updated ON rider_locations(updated_at DESC);

