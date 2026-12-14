-- V6__create_passengers_table.sql
-- Migration #6: create table passengers (Профиль пассажира / «двойки»)

-- Creating table 'passengers' for storing main motorcycle data
CREATE TABLE IF NOT EXISTS passengers (
    id                    BIGSERIAL PRIMARY KEY,
    user_id               BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,

    has_own_helmet        BOOLEAN DEFAULT FALSE,       -- Есть ли свой шлем
    has_own_gear          BOOLEAN DEFAULT FALSE,       -- Есть ли своя мотоэкипировка
    experience_level      VARCHAR(50) DEFAULT 'NONE',  -- NONE (новичок), BEGINNER (немного катал(а)), EXPERIENCED (опытная двойка)
    ready_for_long_trips  BOOLEAN DEFAULT FALSE,       -- Готовность к дальнякам (300+ км)
    preferred_bike_type   VARCHAR(50),                 -- Предпочитаемый класс байка (ANY, TOURING, NAKED, SPORT, ENDURO, CHOPPER)

    bio                   TEXT,                        -- Пожелания к поездкам и водителю

    created_at            TIMESTAMP WITH TIME ZONE DEFAULT now(),
    updated_at            TIMESTAMP WITH TIME ZONE DEFAULT now(),

    CONSTRAINT uk_passengers_user_id UNIQUE (user_id)  -- Один юзер = один профиль пассажира
);

CREATE INDEX idx_passengers_user_id ON passengers(user_id);
