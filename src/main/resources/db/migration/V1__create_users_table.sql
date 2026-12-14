-- V1__create_users_table.sql
-- Migration #1: create table users

-- Creating table 'users' for storing main user data
CREATE TABLE IF NOT EXISTS users
(
    id            BIGSERIAL PRIMARY KEY,
    username      VARCHAR(255),
    email         VARCHAR(200) NOT NULL,
    base_role     VARCHAR(50) NOT NULL DEFAULT 'USER',
    mobile        VARCHAR(20),

    country_code  VARCHAR(10),               -- ISO 3166-1 alpha-2 country code (UA, PL, DE, ES...)
    city          VARCHAR(100),              -- Город (Київ, Львів, Харків, Одеса...)
    app_language  VARCHAR(10) DEFAULT 'en',  -- Язык интерфейса и push-уведомлений
    languages     TEXT[] DEFAULT '{}',       -- Языки общения: {'uk', 'en', 'es', 'pl'}

    -- Data for dates
    nickname      VARCHAR(100) NOT NULL,
    gender        VARCHAR(20),               -- MALE, FEMALE

    height_cm     INTEGER,                   -- Рост в см (необязательно, например 178)
    weight_kg     INTEGER,                   -- Вес в кг (необязательно, например 72)
    show_weight   BOOLEAN DEFAULT FALSE,     -- Показывать ли вес в профиле (по умолчанию нет)

    avatar_url    VARCHAR(255),              -- from S3
    birth_date    DATE,                      -- 14.08.2026
    bio           TEXT,                      -- О себе

    -- Ключевое поле для дейтинга и разделения ролей:
    moto_role          VARCHAR(50) NOT NULL DEFAULT 'DRIVER',   -- DRIVER, PASSENGER, BOTH
    dating_status      VARCHAR(50) NOT NULL DEFAULT 'LOOKING_FOR_LOVE', -- LOOKING_FOR_PASSENGER, LOOKING_FOR_RIDER, LOOKING_FOR_COMPANY, TAKEN, NOT_LOOKING

    looking_for_gender VARCHAR(20) DEFAULT 'ANY',  -- пол собеседника, которого ищет пользователь (MALE, FEMALE, ANY)
    min_age_pref       INTEGER DEFAULT 18,         -- минимальный желаемый возраст собеседника
    max_age_pref       INTEGER DEFAULT 65,         -- максимальный желаемый возраст собеседника
    search_radius_km   INTEGER DEFAULT 50,         -- радиус поиска людей поблизости (в километрах)
    last_active_at     TIMESTAMP WITH TIME ZONE,   -- дата и время последней активности пользователя в приложении

    password           VARCHAR(255),

    created_at  TIMESTAMP WITH TIME ZONE DEFAULT now(),
    updated_at  TIMESTAMP WITH TIME ZONE DEFAULT now(),

    CONSTRAINT uk_users_email UNIQUE (email),
    CONSTRAINT uk_users_username UNIQUE (username)
);

-- Adding index for fast searching by email
CREATE INDEX idx_users_email ON users(email);
-- Adding index for fast searching by mobile
CREATE INDEX idx_users_mobile ON users(mobile);
-- Индекс для быстрого поиска по стране и городу
CREATE INDEX idx_users_country_city ON users(country_code, city);
CREATE INDEX idx_users_dating_feed ON users(dating_status, last_active_at DESC);

