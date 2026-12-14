-- V5__create_motorcycles_table.sql
-- Migration #5: create table motorcycles

-- Creating table 'motorcycles' for storing main motorcycle data
CREATE TABLE motorcycles (
    id                  BIGSERIAL PRIMARY KEY,

    -- Связь идет к rider_profiles (а через него к users)
    rider_id            BIGINT NOT NULL REFERENCES riders(id) ON DELETE CASCADE,

    brand               VARCHAR(100) NOT NULL,      -- Honda, Yamaha, BMW
    model               VARCHAR(100) NOT NULL,      -- MT-07, CB650R, R1250GS
    bike_type           VARCHAR(50),                -- SPORT, ENDURO, CHOPPER
    engine_capacity     INT,                        -- Объем в кубах (например, 600)
    manufacture_year    INT,

    passenger_seat      VARCHAR(50),                -- Место для двойки: COMFORTABLE, STANDARD, SPORT_HARD, SINGLE_SEAT
    is_primary          BOOLEAN DEFAULT FALSE,      -- Главный байк для отображения в анкете знакомств
    photo_url           VARCHAR(255),               -- Фото мотоцикла в S3
    description         TEXT,                       -- Описание, тюнинг, наличие кофров

    -- Продажа мотоцикла
    is_for_sale         BOOLEAN DEFAULT FALSE,      -- Выставлен ли мотоцикл на продажу
    price               NUMERIC(12, 2),             -- Цена продажи
    currency            VARCHAR(10) DEFAULT 'USD',  -- Валюта: USD, EUR, UAH, PLN

    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

